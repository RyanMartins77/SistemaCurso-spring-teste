package com.example.sistema_curso_pring.DTO;

import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CursoDTO {
    private Integer id;

    @NotNull
    private String nome;

    @NotNull
    private Integer cargaHoraria;

    @NotNull
    private BigDecimal valor;
}
