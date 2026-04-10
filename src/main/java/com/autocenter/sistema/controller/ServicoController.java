package com.autocenter.sistema.controller;

import com.autocenter.sistema.model.Servico;
import com.autocenter.sistema.repository.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
@CrossOrigin(origins = "*")
public class ServicoController {

    @Autowired
    private ServicoRepository repository;

    // Rota GET: Lista todos os serviços cadastrados
    @GetMapping
    public List<Servico> listarServicos() {
        return repository.findAll();
    }

    // Rota POST: Cadastra um novo serviço
    @PostMapping
    public Servico cadastrarServico(@RequestBody Servico servico) {
        return repository.save(servico);
    }

    // Rota PUT: Atualiza um serviço existente
    @PutMapping("/{id}")
    public Servico atualizarServico(@PathVariable Long id, @RequestBody Servico servicoAtualizado) {
        servicoAtualizado.setId(id);
        return repository.save(servicoAtualizado);
    }

    // Rota DELETE: Apaga um serviço do catálogo
    @DeleteMapping("/{id}")
    public void deletarServico(@PathVariable Long id) {
        repository.deleteById(id);
    }
}