package com.tads.pacoteTurismo.model;

import jakarta.persistence.*;

@Entity
public class Promocao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public String cidade;

    public double preco;

    public double precoComDesconto;

    public Promocao(){}

    public Promocao(Long id, String cidade, double preco, double precoComDesconto) {
        this.id = id;
        this.cidade = cidade;
        this.preco = preco;
        this.precoComDesconto = precoComDesconto;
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

    @Override
    public String toString() {
        return "Promocao{" +
                "id=" + id +
                ", cidade='" + cidade + '\'' +
                ", preco=" + preco +
                ", precoComDesconto=" + precoComDesconto +
                '}';
    }
}
