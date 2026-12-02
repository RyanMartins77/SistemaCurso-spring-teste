package com.example.sistema_curso_pring.DTO;

import com.example.sistema_curso_pring.Model.Matricula;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlunoDTO {
    private Integer id;
    @NotNull
    private String nome;
    @NotNull
    private String email;
    @NotNull
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String cpf;
    private Integer perfilAcademicoId;
}
