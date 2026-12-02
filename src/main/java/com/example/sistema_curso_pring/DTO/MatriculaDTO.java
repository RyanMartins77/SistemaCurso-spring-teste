package com.example.sistema_curso_pring.DTO;

import com.example.sistema_curso_pring.Model.StatusMatricula;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatriculaDTO {
    private Integer id;
    @NotNull
    private LocalDate dataMatricula;
    @NotNull
    private StatusMatricula status;
    private BigDecimal notaFinal;
    @NotNull
    private Integer alunoId;
    @NotNull
    private Integer cursoId;

}
