package com.tads.pacoteTurismo.service;

import com.tads.pacoteTurismo.dto.PromocaoInputDto;
import com.tads.pacoteTurismo.dto.PromocaoOutputDto;
import com.tads.pacoteTurismo.model.Promocao;
import com.tads.pacoteTurismo.repository.PromocaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PromocaoService {

    @Autowired
    private PromocaoRepository promocaoRepository;

    public List<PromocaoOutputDto> list() {
        List<Promocao> promocoes = promocaoRepository.findAll();
        List<PromocaoOutputDto> dtos = new ArrayList<>();

        for (Promocao promocao : promocoes) {
            dtos.add(new PromocaoOutputDto(promocao));
        }

        return dtos;
    }

    public double calcularDesconto(String cidade, double preco) {
        double percentual = 0.0;

        if (cidade != null) {
            percentual = switch (cidade.toUpperCase()) {
                case "BEL" -> 0.10;
                case "BVB" -> 0.15;
                case "MCP" -> 0.12;
                case "PMW" -> 0.08;
                case "PVH" -> 0.20;
                default -> 0.0;
            };
        }

        double valor = preco - (preco * percentual);
        return Math.round(valor * 100.0) / 100.0;
    }

    public PromocaoOutputDto create(PromocaoInputDto inputDto) {
        Promocao promocao = inputDto.build();
        promocao.setPrecoComDesconto(calcularDesconto(promocao.getCidade(), promocao.getPreco()));
        Promocao salva = promocaoRepository.save(promocao);
        return new PromocaoOutputDto(salva);
    }
}