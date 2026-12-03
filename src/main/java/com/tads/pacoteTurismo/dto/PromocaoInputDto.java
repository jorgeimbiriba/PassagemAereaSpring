package com.tads.pacoteTurismo.dto;

import com.tads.pacoteTurismo.model.Promocao;
public class PromocaoInputDto {
    private String cidade;
    private double preco;

    public PromocaoInputDto(){}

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

    public Promocao build(){
        Promocao promocao = new Promocao();
        promocao.setCidade(getCidade());
        promocao.setPreco(getPreco());
        return promocao;
    }
}
