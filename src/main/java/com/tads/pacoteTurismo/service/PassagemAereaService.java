package com.tads.pacoteTurismo.service;

import com.tads.pacoteTurismo.dto.PassagemAereaInputDto;
import com.tads.pacoteTurismo.dto.PassagemAereaOutputDto;
import com.tads.pacoteTurismo.model.PassagemAerea;
import com.tads.pacoteTurismo.repository.PassagemAereaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PassagemAereaService {

    @Autowired
    private PassagemAereaRepository passagemAereaRepository;

    public  List<PassagemAereaOutputDto> list(){
        List<PassagemAerea> passagens = passagemAereaRepository.findAll();
        List<PassagemAereaOutputDto> dtos = new ArrayList<>();

        for (PassagemAerea passagemAerea : passagens){
            dtos.add(new PassagemAereaOutputDto(passagemAerea));
        }

        return dtos;
    }

    public PassagemAereaOutputDto create(PassagemAereaInputDto inputDto) {
        PassagemAerea passagemAerea = inputDto.build();
        PassagemAerea salva = passagemAereaRepository.save(passagemAerea);
        return new PassagemAereaOutputDto(salva);
    }

    public Optional<PassagemAereaOutputDto> getById(Long id) {
        return passagemAereaRepository.findById(id).map(PassagemAereaOutputDto::new);
    }

    public PassagemAereaOutputDto create(PassagemAereaInputDto inputDto) {
        PassagemAerea passagemAerea = inputDto.build();
        int pontosCalculados = (int)(passagemAerea.getPreco() * 0.02);
        passagemAerea.setPontos(pontosCalculados);
        PassagemAerea salva = passagemAereaRepository.save(passagemAerea);
        return new PassagemAereaOutputDto(salva);
    }


}