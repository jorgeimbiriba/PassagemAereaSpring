package com.tads.pacoteTurismo.controller;


import com.tads.pacoteTurismo.dto.PromocaoInputDto;
import com.tads.pacoteTurismo.dto.PromocaoOutputDto;
import com.tads.pacoteTurismo.service.PromocaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/promocoes")
public class PromocaoController {

    @Autowired
    private PromocaoService promocaoService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PromocaoOutputDto>> list() {
        return ResponseEntity.ok(promocaoService.list());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PromocaoOutputDto> create(@RequestBody PromocaoInputDto promocaoInputDto) {

        PromocaoOutputDto novaPromocao = promocaoService.create(promocaoInputDto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novaPromocao.getId())
                .toUri();

        return ResponseEntity.created(uri).body(novaPromocao);
    }

    @GetMapping(value = "/desconto", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Double> desconto(@RequestParam String cidade,
                                           @RequestParam double preco) {
        return ResponseEntity.ok(promocaoService.calcularDesconto(cidade, preco));
    }

}
