package com.example.sistema_curso_pring.DTO;

import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class  PerfilAcademicoDTO {
    @NotNull
    private Integer id;
    private String instituicaoAnterior;
    private String nivelEscolaridade;
    private Integer anoConclusao;

}
