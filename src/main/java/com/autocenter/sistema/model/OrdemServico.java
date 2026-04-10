package com.autocenter.sistema.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Entity
@Table(name = "OrdensServico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeCliente;
    private String telefoneCliente;
    private String placaVeiculo;
    private String modeloVeiculo;
    private String mecanico;
    private String corVeiculo;
    private String garantia;

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    private String dataAbertura;
    private String status;

    private Double totalPecas;
    private Double totalMaoDeObra;
    private Double totalPneus;
    private Double valorTotal;

    @ManyToMany
    private List<Peca> pecasUtilizadas;

    @OneToMany(cascade = CascadeType.ALL)
    private List<ItemServico> servicosAvulsos;

    // ========================================================
    // MÁGICA PARA A DATA SEMPRE FICAR CORRETA
    // ========================================================

    // Esse método roda automaticamente antes de salvar no banco pela primeira vez
    @PrePersist
    public void prePersist() {
        this.dataAbertura = formatarDataHoje();
    }

    // Esse método roda toda vez que você atualizar a ordem (dar baixa, etc)
    // Se quiser que a data de abertura NÃO mude depois de criada, apague o @PreUpdate
    @PreUpdate
    public void preUpdate() {
        this.dataAbertura = formatarDataHoje();
    }

    private String formatarDataHoje() {
        // Força o fuso horário de Brasília (evita o erro das 21h que pula o dia)
        LocalDate hoje = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
        return hoje.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    // ========================================================
    // GETTERS E SETTERS (MANTIDOS)
    // ========================================================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public String getTelefoneCliente() { return telefoneCliente; }
    public void setTelefoneCliente(String telefoneCliente) { this.telefoneCliente = telefoneCliente; }

    public String getPlacaVeiculo() { return placaVeiculo; }
    public void setPlacaVeiculo(String placaVeiculo) { this.placaVeiculo = placaVeiculo; }

    public String getModeloVeiculo() { return modeloVeiculo; }
    public void setModeloVeiculo(String modeloVeiculo) { this.modeloVeiculo = modeloVeiculo; }

    public String getMecanico() { return mecanico; }
    public void setMecanico(String mecanico) { this.mecanico = mecanico; }

    public String getCorVeiculo() { return corVeiculo; }
    public void setCorVeiculo(String corVeiculo) { this.corVeiculo = corVeiculo; }

    public String getGarantia() { return garantia; }
    public void setGarantia(String garantia) { this.garantia = garantia; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(String dataAbertura) { this.dataAbertura = dataAbertura; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getTotalPecas() { return totalPecas; }
    public void setTotalPecas(Double totalPecas) { this.totalPecas = totalPecas; }

    public Double getTotalMaoDeObra() { return totalMaoDeObra; }
    public void setTotalMaoDeObra(Double totalMaoDeObra) { this.totalMaoDeObra = totalMaoDeObra; }

    public Double getTotalPneus() { return totalPneus; }
    public void setTotalPneus(Double totalPneus) { this.totalPneus = totalPneus; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public List<Peca> getPecasUtilizadas() { return pecasUtilizadas; }
    public void setPecasUtilizadas(List<Peca> pecasUtilizadas) { this.pecasUtilizadas = pecasUtilizadas; }

    public List<ItemServico> getServicosAvulsos() { return servicosAvulsos; }
    public void setServicosAvulsos(List<ItemServico> servicosAvulsos) { this.servicosAvulsos = servicosAvulsos; }
}