package com.autocenter.sistema.repository;

import com.autocenter.sistema.model.Mecanico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MecanicoRepository extends JpaRepository<Mecanico, Long> {

    // Essa mágica do Spring vai buscar APENAS os mecânicos que ainda trabalham na loja
    List<Mecanico> findByAtivoTrue();
}