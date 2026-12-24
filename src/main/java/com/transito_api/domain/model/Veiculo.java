package com.transito_api.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.processing.Pattern;

import java.time.LocalDateTime;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Veiculo {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    // falta importar a dependencia do validation

//  @Valid
    @NotNull
    @ManyToOne
 //   @JoinColumn(name = "proprietario_id")
    private Proprietario proprietario;


  //@NotBlank
    private String marca;

    //@NotBlank
    private String modelo;

    //@NotBlank
   // @Pattern(regex = "[A-Z]{3}[0-9A-Z][0-9]{2}")
    private String placa;

   // deixar a aplicação como somente leitura
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Enumerated(EnumType.STRING)
    private StatusVeiculo status;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime dataCadastro;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime dataApreensao;
}
