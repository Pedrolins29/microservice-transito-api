package com.transito_api.controller;

import com.transito_api.domain.exception.NegocioException;
import com.transito_api.domain.model.Veiculo;
import com.transito_api.domain.repository.VeiculoRepository;
import com.transito_api.domain.service.RegistroVeiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    public VeiculoController(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    private VeiculoRepository veiculoRepository;

    public VeiculoController(RegistroVeiculoService registroVeiculoService) {
        this.registroVeiculoService = registroVeiculoService;
    }

    private RegistroVeiculoService registroVeiculoService;

    @GetMapping
    public List<Veiculo> listar(){
        return veiculoRepository.findAll();

    }
    @GetMapping("/{veiculoId}")
    public ResponseEntity buscarPorId(@PathVariable Long veiculoId){
        return veiculoRepository.findById(veiculoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Veiculo cadastrar(@RequestBody Veiculo veiculo){
        return registroVeiculoService.cadastrarVeciculo(veiculo);

    }


}
