package com.tads.pacoteTurismo.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import com.tads.pacoteTurismo.dto.PassagemAereaInputDto;
import com.tads.pacoteTurismo.service.PassagemAereaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.tads.pacoteTurismo.dto.PassagemAereaOutputDto;

@RestController
@RequestMapping("/api/passagemaerea")
public class PassagemAereaController {

    @Autowired
    private PassagemAereaService passagemAereaService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PassagemAereaOutputDto>> list() {
        return ResponseEntity.ok(passagemAereaService.list());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PassagemAereaOutputDto> create(@RequestBody PassagemAereaInputDto passagemAereaInputDto) {

        PassagemAereaOutputDto novaPassagem = passagemAereaService.create(passagemAereaInputDto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novaPassagem.getId())
                .toUri();

        return ResponseEntity.created(uri).body(novaPassagem);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PassagemAereaOutputDto> getById(@PathVariable Long id) {
        Optional<PassagemAereaOutputDto> possivelPassagem = passagemAereaService.getById(id);

        if (possivelPassagem.isPresent()) {
            return ResponseEntity.ok(possivelPassagem.get());
        } else {
            return ResponseEntity.notFound().build();

        }
    }
}