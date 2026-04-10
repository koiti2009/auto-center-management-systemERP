package com.autocenter.sistema.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Servicos")
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String descricao;

    @Column(name = "tempo_estimado_minutos")
    private Integer tempoEstimadoMinutos;

    @Column(name = "valor_mao_de_obra")
    private Double valorMaoDeObra;

    // Construtor vazio exigido pelo banco de dados
    public Servico() {}

    // Getters para o Java ler os dados
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public Integer getTempoEstimadoMinutos() { return tempoEstimadoMinutos; }
    public Double getValorMaoDeObra() { return valorMaoDeObra; }

    // Setters para o Java modificar os dados
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setTempoEstimadoMinutos(Integer tempoEstimadoMinutos) { this.tempoEstimadoMinutos = tempoEstimadoMinutos; }
    public void setValorMaoDeObra(Double valorMaoDeObra) { this.valorMaoDeObra = valorMaoDeObra; }
}