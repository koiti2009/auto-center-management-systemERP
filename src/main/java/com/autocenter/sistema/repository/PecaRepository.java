package com.autocenter.sistema.repository;

import com.autocenter.sistema.model.Peca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PecaRepository extends JpaRepository<Peca, Long> {
}