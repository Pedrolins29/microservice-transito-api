package com.transito_api.controller;

import com.transito_api.domain.exception.NegocioException;
import com.transito_api.domain.model.Proprietario;
import com.transito_api.domain.repository.ProprietarioRepository;
import com.transito_api.domain.service.RegistroProprietarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {

    private final ProprietarioRepository proprietarioRepository;
    private final RegistroProprietarioService registroProprietarioService;

    public ProprietarioController(ProprietarioRepository proprietarioRepository, RegistroProprietarioService registroProprietarioService) {
        this.proprietarioRepository = proprietarioRepository;
        this.registroProprietarioService = registroProprietarioService;
    }

    @GetMapping
    public List<Proprietario> listar() {
        return proprietarioRepository.findAll();

    }

    @GetMapping("{proprietariosId}")
    public ResponseEntity<Proprietario> buscarPorId(@PathVariable Long proprietarioId) {
        return proprietarioRepository.findById(proprietarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Proprietario adicionar(@RequestBody Proprietario proprietario){
       return proprietarioRepository.save(proprietario);
    }

    @PutMapping("{proprietarioId}")
    public ResponseEntity<Proprietario> atualizar(@PathVariable Long  proprietarioId,
            @RequestBody Proprietario proprietario){
        if (!proprietarioRepository.existsById(proprietarioId)){
            return ResponseEntity.notFound().build();
        }
        proprietario.setId(proprietarioId);
        Proprietario proprietarioAtualizado = proprietarioRepository.save(proprietario);

        return  ResponseEntity.ok(proprietarioAtualizado);
    }

    @DeleteMapping("/{proprietarioId}")
    public ResponseEntity<Void> deletar(@PathVariable Long proprietarioId){
        if (!proprietarioRepository.existsById(proprietarioId)){
            return ResponseEntity.notFound().build();
        }
        proprietarioRepository.deleteById(proprietarioId);
        return ResponseEntity.noContent().build();
    }

}



