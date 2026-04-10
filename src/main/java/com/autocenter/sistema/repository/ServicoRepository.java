package com.autocenter.sistema.repository;

import com.autocenter.sistema.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoRepository extends JpaRepository<Servico, Long> {
    // O Spring Boot já sabe fazer o CRUD sozinho aqui dentro!
}