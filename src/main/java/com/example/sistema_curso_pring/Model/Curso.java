package com.example.sistema_curso_pring.Model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "cursos")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private Integer cargaHoraria;
    @Column(nullable = false)
    private BigDecimal valor;
    @OneToMany(mappedBy = "curso")
    List<Matricula> matriculaList;
}
