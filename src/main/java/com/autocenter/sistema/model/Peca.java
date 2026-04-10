package com.autocenter.sistema.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Pecas")
public class Peca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoSku;
    private String nome;
    private String marca;
    private String aplicacao;
    private String categoria;

    // A NOVA VARIÁVEL DE LOCALIZAÇÃO NO CARRO!
    private String posicao;

    private Integer estoqueAtual;
    private Integer estoqueMinimo;
    private Double preco;

    public Peca() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoSku() { return codigoSku; }
    public void setCodigoSku(String codigoSku) { this.codigoSku = codigoSku; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getAplicacao() { return aplicacao; }
    public void setAplicacao(String aplicacao) { this.aplicacao = aplicacao; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    // GET E SET DA POSIÇÃO
    public String getPosicao() { return posicao; }
    public void setPosicao(String posicao) { this.posicao = posicao; }

    public Integer getEstoqueAtual() { return estoqueAtual; }
    public void setEstoqueAtual(Integer estoqueAtual) { this.estoqueAtual = estoqueAtual; }
    public Integer getEstoqueMinimo() { return estoqueMinimo; }
    public void setEstoqueMinimo(Integer estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
}