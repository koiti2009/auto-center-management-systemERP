package com.autocenter.sistema.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class ItemPecaExterna {

    private String nome;
    private String fornecedor;

    // É esta variável que o Java está tentando ler!
    private Double preco;

    private Integer quantidade;

    public ItemPecaExterna() {}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFornecedor() { return fornecedor; }
    public void setFornecedor(String fornecedor) { this.fornecedor = fornecedor; }

    // Aqui está o método que ele não estava achando:
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}