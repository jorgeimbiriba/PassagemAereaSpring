package com.tads.pacoteTurismo.model;

import jakarta.persistence.*;

@Entity
public class PassagemAerea {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    public String origem;

    public String destino;

    public double preco;

    public String categoria;

    public PassagemAerea(){}

    public PassagemAerea(String origem, String destino, double preco, String categoria) {
        this.origem = origem;
        this.destino = destino;
        this.preco = preco;
        this.categoria = categoria;
    }

    public Long getId(){return id;}

    public void setId(Long id){this.id = id;}

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Origem= " + origem +
                "\nDestino= " + destino +
                "\nPreco= " + String.format("%.2f", preco) +
                "\nCategoria=" + categoria;

    }
}
