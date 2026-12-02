package com.example.sistema_curso_pring.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "matricula")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private LocalDate dataMatricula;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMatricula status;
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private BigDecimal notaFinal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private AlunoEntity alunoEntity;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private Curso curso;
}
