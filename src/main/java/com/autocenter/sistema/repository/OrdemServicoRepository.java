package com.autocenter.sistema.repository;

import com.autocenter.sistema.model.OrdemServico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {

    // Este você já tinha para buscar a última OS pela placa
    Optional<OrdemServico> findFirstByPlacaVeiculoOrderByDataAberturaDesc(String placa);

    // ESSA É A LINHA QUE ESTAVA FALTANDO!
    // Ela ensina o Spring a buscar todas as ordens que tenham um status específico (ex: "PAGA")
    List<OrdemServico> findByStatus(String status);
}