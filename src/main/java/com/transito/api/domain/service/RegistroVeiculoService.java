package com.transito.api.domain.service;


import com.transito.api.domain.exception.NegocioException;
import com.transito.api.domain.entity.Proprietario;
import com.transito.api.domain.entity.StatusVeiculo;
import com.transito.api.domain.entity.Veiculo;
import com.transito.api.domain.repository.ProprietarioRepository;
import com.transito.api.domain.repository.VeiculoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@AllArgsConstructor
@Service
public class RegistroVeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final ProprietarioRepository proprietarioRepository;

    @Transactional
    public Veiculo cadastrarVeciculo(Veiculo novoVeiculo){
        if (novoVeiculo.getId() != null){
            throw  new NegocioException("Veículo a ser cadastrado não deve possuir um código..");
        }

        boolean placaEmUso = veiculoRepository.findByPLaca(novoVeiculo.getPlaca())
                        .filter(veiculo -> !veiculo.equals(novoVeiculo))
                        .isPresent();

        if (placaEmUso){
            throw new NegocioException("Já existe um veículo cadastrado com essa placa");
        }
        Proprietario proprietario = proprietarioRepository.findById(novoVeiculo.getProprietario()
                        .getId())
                .orElseThrow(()->new NegocioException(("Proprietario não encontrado")));

        novoVeiculo.setProprietario(proprietario);
        novoVeiculo.setStatus(StatusVeiculo.REGULAR);
        novoVeiculo.setDataCadastro(LocalDateTime.now());

        return  veiculoRepository.save(novoVeiculo);

    }
}
