package com.autocenter.sistema.controller;

import com.autocenter.sistema.model.Peca;
import com.autocenter.sistema.repository.PecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pecas")
@CrossOrigin(origins = "*")
public class PecaController {

    @Autowired
    private PecaRepository repository;

    @GetMapping
    public List<Peca> listarTodas() {
        return repository.findAll();
    }

    @PostMapping
    public Peca salvar(@RequestBody Peca peca) {
        return repository.save(peca);
    }

    @PutMapping("/{id}")
    public Peca atualizar(@PathVariable Long id, @RequestBody Peca pecaAtualizada) {
        return repository.findById(id).map(peca -> {
            peca.setNome(pecaAtualizada.getNome());
            peca.setCodigoSku(pecaAtualizada.getCodigoSku());
            peca.setCategoria(pecaAtualizada.getCategoria());
            peca.setMarca(pecaAtualizada.getMarca());
            peca.setAplicacao(pecaAtualizada.getAplicacao());

            // Ensina o Java a atualizar a posição na hora de editar!
            peca.setPosicao(pecaAtualizada.getPosicao());

            peca.setEstoqueAtual(pecaAtualizada.getEstoqueAtual());
            peca.setEstoqueMinimo(pecaAtualizada.getEstoqueMinimo());
            peca.setPreco(pecaAtualizada.getPreco());
            return repository.save(peca);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}