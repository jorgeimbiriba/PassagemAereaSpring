package com.tads.pacoteTurismo.dto;

import com.tads.pacoteTurismo.model.Promocao;

public class PromocaoOutputDto {
    private Long id;
    private String cidade;
    private double preco;
    private double precoComDesconto;

    public PromocaoOutputDto(Promocao promocao){
       setCidade(promocao.getCidade());
       setPreco(promocao.getPreco());
       setPrecoComDesconto(promocao.getPrecoComDesconto());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPrecoComDesconto() {
        return precoComDesconto;
    }

    public void setPrecoComDesconto(double precoComDesconto) {
        this.precoComDesconto = precoComDesconto;
    }
}
