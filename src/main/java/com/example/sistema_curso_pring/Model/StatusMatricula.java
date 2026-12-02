package com.example.sistema_curso_pring.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Table
public enum StatusMatricula {
    ATIVA , CONCLUIDA
}