package com.autocenter.sistema.controller;

import com.autocenter.sistema.model.ItemServico;
import com.autocenter.sistema.model.OrdemServico;
import com.autocenter.sistema.model.Peca;
import com.autocenter.sistema.repository.OrdemServicoRepository;
import com.autocenter.sistema.repository.PecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/os")
@CrossOrigin(origins = "*")
public class OrdemServicoController {

    @Autowired private OrdemServicoRepository repository;
    @Autowired private PecaRepository pecaRepository;

    @GetMapping
    public List<OrdemServico> listarTodas() { return repository.findAll(); }

    @GetMapping("/veiculo/{placa}")
    public OrdemServico buscarVeiculoPorPlaca(@PathVariable String placa) {
        return repository.findFirstByPlacaVeiculoOrderByDataAberturaDesc(placa).orElse(null);
    }

    @PostMapping
    public OrdemServico abrirOS(@RequestBody OrdemServico novaOS) {
        if (novaOS.getStatus() == null || novaOS.getStatus().isEmpty()) { novaOS.setStatus("ABERTA"); }

        // Abate as peças do estoque na hora da criação
        if (novaOS.getPecasUtilizadas() != null) {
            for (Peca pecaDaOS : novaOS.getPecasUtilizadas()) {
                Peca pecaNoBanco = pecaRepository.findById(pecaDaOS.getId()).orElse(null);
                if (pecaNoBanco != null && pecaNoBanco.getEstoqueAtual() > 0) {
                    pecaNoBanco.setEstoqueAtual(pecaNoBanco.getEstoqueAtual() - 1);
                    pecaRepository.save(pecaNoBanco);
                }
            }
        }
        return repository.save(novaOS);
    }

    @PutMapping("/{id}/dados")
    public OrdemServico atualizarDadosOS(@PathVariable Long id, @RequestBody OrdemServico dadosNovos) {
        return repository.findById(id).map(osAntiga -> {
            osAntiga.setNomeCliente(dadosNovos.getNomeCliente());
            osAntiga.setTelefoneCliente(dadosNovos.getTelefoneCliente());
            osAntiga.setMecanico(dadosNovos.getMecanico());
            osAntiga.setObservacoes(dadosNovos.getObservacoes());
            osAntiga.setPlacaVeiculo(dadosNovos.getPlacaVeiculo());
            osAntiga.setModeloVeiculo(dadosNovos.getModeloVeiculo());
            return repository.save(osAntiga);
        }).orElse(null);
    }

    @PutMapping("/{id}/pagar")
    public OrdemServico pagarOS(@PathVariable Long id) {
        OrdemServico os = repository.findById(id).orElse(null);
        if (os != null) {
            // Apenas finaliza e gera o contrato. Os totais já estão corretos no banco!
            os.setStatus("PAGA");
            repository.save(os);
            gerarBackupNoHD(os);
            return os;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void cancelarOS(@PathVariable Long id) {
        repository.findById(id).ifPresent(os -> {
            if (os.getPecasUtilizadas() != null) {
                for (Peca pecaDaOS : os.getPecasUtilizadas()) {
                    pecaRepository.findById(pecaDaOS.getId()).ifPresent(pecaNoBanco -> {
                        pecaNoBanco.setEstoqueAtual(pecaNoBanco.getEstoqueAtual() + 1);
                        pecaRepository.save(pecaNoBanco);
                    });
                }
            }
            repository.delete(os);
        });
    }

    private void gerarBackupNoHD(OrdemServico os) {
        String pastaUsuario = System.getProperty("user.home");
        File diretorio = new File(pastaUsuario + File.separator + "AutoCenter_Backups_Oficiais");
        if (!diretorio.exists()) { diretorio.mkdirs(); }

        String dataAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
        String placaFormatada = os.getPlacaVeiculo() != null ? os.getPlacaVeiculo().replaceAll("[^A-Z0-9]", "") : "SEM_PLACA";
        String nomeArquivo = "OS_" + os.getId() + "_Placa_" + placaFormatada + "_" + dataAtual + ".txt";
        File arquivoFinal = new File(diretorio, nomeArquivo);

        try (FileWriter writer = new FileWriter(arquivoFinal)) {
            writer.write("========================================================\n");
            writer.write("          AUTO CENTER JAPÃO - CÓPIA DE SEGURANÇA        \n");
            writer.write("========================================================\n\n");
            writer.write("NÚMERO DA O.S.: #" + os.getId() + "\n");
            writer.write("DATA DE BAIXA: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n");
            writer.write("STATUS: PAGO E FINALIZADO ✅\n\n");
            writer.write("--- DADOS DO CLIENTE ---\n");
            writer.write("NOME: " + os.getNomeCliente() + "\n");
            writer.write("WHATSAPP: " + (os.getTelefoneCliente() != null ? os.getTelefoneCliente() : "N/A") + "\n\n");
            writer.write("--- DADOS DO VEÍCULO ---\n");
            writer.write("MODELO: " + os.getModeloVeiculo() + "\n");
            writer.write("PLACA: " + os.getPlacaVeiculo() + "\n");
            writer.write("MECÂNICO: " + os.getMecanico() + "\n");
            writer.write("--- SERVIÇOS E PEÇAS ---\n");
            if (os.getServicosAvulsos() != null) {
                for (ItemServico item : os.getServicosAvulsos()) { writer.write("- " + item.getDescricao() + " | R$ " + item.getValor() + "\n"); }
            }
            writer.write("--------------------------------------------------------\n");
            writer.write("VALOR TOTAL: R$ " + os.getValorTotal() + "\n========================================================\n");
        } catch (IOException e) { System.err.println("Erro ao salvar o arquivo: " + e.getMessage()); }
    }
}