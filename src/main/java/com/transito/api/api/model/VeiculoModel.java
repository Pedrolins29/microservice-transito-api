package com.transito.api.api.model;

import com.transito.api.domain.entity.Autuacao;
import com.transito.api.domain.entity.StatusVeiculo;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class VeiculoModel {

    private Long id;
    private String nomeProprietario;
    private String marca;
    private String modelo;
    private String placa;
    private StatusVeiculo status;
    private OffsetDateTime dataCadastro;
    private OffsetDateTime dataApreensao;

    @OneToMany(mappedBy = "veiculo")
    private List<Autuacao> autuacoes = new ArrayList<>();
    private Object OffsetDateTime;

    public Autuacao adicionarAutuacao( Autuacao autuacao){
        autuacao.hashCode(OffsetDateTime.now());
        autuacao.setVeiculo(this);
        getAutuacoes().add(autuacao);
        return autuacao;
    }

}
