package com.transito.api.domain.service;

import com.transito.api.domain.exception.NegocioException;
import com.transito.api.domain.entity.Proprietario;
import com.transito.api.domain.repository.ProprietarioRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RegistroProprietarioService {

    private final ProprietarioRepository proprietarioRepository;

    @Transactional
    public Proprietario salvar(Proprietario proprietario){
        boolean emailEmUso = proprietarioRepository.findByEmail(proprietario.getEmail())
                .filter(p-> !p.equals(proprietario))
                .isPresent();

        if (emailEmUso){
            throw new NegocioException("Email ja existe...");
        }

        return proprietarioRepository.save(proprietario);
    }
    @Transactional
    public void excluir(Long proprietarioId){ proprietarioRepository.deleteById(proprietarioId);}
}
