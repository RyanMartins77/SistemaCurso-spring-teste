package com.example.sistema_curso_pring.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface MatriculaProjection {
    Integer getId();

    LocalDate getDataMatricula();

    BigDecimal getNotaFinal();

    AlunoProjection getAlunoEntity();

    CursoProjection getCurso();

}
