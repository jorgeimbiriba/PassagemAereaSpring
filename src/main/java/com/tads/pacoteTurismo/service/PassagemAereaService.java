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
        //alteração valor passagem por categoria - eduarda
        if(passagemAerea.getCategoria().equals("economica")){
            passagemAerea.setPreco(passagemAerea.getPreco());
        }else if(passagemAerea.getCategoria().equals("normal")){
            passagemAerea.setPreco(passagemAerea.getPreco() + (passagemAerea.getPreco() * 0.20));
        } else if(passagemAerea.getCategoria().equals("executiva")) {
            passagemAerea.setPreco(passagemAerea.getPreco() + (passagemAerea.getPreco() * 0.50));
        }

        PassagemAerea salva = passagemAereaRepository.save(passagemAerea);
        return new PassagemAereaOutputDto(salva);
    }

    public Optional<PassagemAereaOutputDto> getById(Long id) {
        return passagemAereaRepository.findById(id).map(PassagemAereaOutputDto::new);
    }
}