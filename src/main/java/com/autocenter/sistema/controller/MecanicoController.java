package com.autocenter.sistema.controller;

import com.autocenter.sistema.model.Mecanico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.autocenter.sistema.repository.MecanicoRepository;

import java.util.List;

@RestController
@RequestMapping("/mecanicos")
@CrossOrigin(origins = "*")
public class MecanicoController {

    @Autowired
    private MecanicoRepository repository;

    // Traz TODOS os mecânicos (ativos e demitidos) para a tela de Gestão de Equipe
    @GetMapping
    public List<Mecanico> listarTodos() {
        return repository.findAll();
    }

    // Traz SÓ os ativos para aparecerem na caixinha da tela de "Nova O.S."
    @GetMapping("/ativos")
    public List<Mecanico> listarAtivos() {
        return repository.findByAtivoTrue();
    }

    // Contrata um novo mecânico
    @PostMapping
    public Mecanico adicionar(@RequestBody Mecanico mecanico) {
        if (mecanico.getNome() != null) {
            mecanico.setNome(mecanico.getNome().toUpperCase());
        }
        mecanico.setAtivo(true);
        return repository.save(mecanico);
    }

    // Botão de Demitir/Recontratar: Inverte o status do mecânico
    @PutMapping("/{id}/status")
    public Mecanico alterarStatus(@PathVariable Long id) {
        return repository.findById(id).map(mecanico -> {
            // Se tá true, vira false. Se tá false, vira true.
            mecanico.setAtivo(!mecanico.isAtivo());
            return repository.save(mecanico);
        }).orElse(null);
    }
    // Botão de Faxina (Hard Delete): Apaga definitivamente do banco
    @DeleteMapping("/{id}")
    public void excluirDefinitivamente(@PathVariable Long id) {
        repository.deleteById(id);
    }
}