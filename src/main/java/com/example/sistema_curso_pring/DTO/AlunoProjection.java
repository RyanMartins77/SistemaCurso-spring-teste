package com.example.sistema_curso_pring.DTO;

public interface AlunoProjection {
    Integer getId();

    String getNome();

    String getEmail();

    String getCpf();

    PerfilAcademicoProjection getPerfilAcademico();
}
