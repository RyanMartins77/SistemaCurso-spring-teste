package com.example.sistema_curso_pring.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perfilAcademico")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PerfilAcademico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String instituicaoAnterior;
    @Column(nullable = false)
    private String nivelEscolaridade;
    private Integer anoConclusao;
    @OneToOne(mappedBy = "perfilAcademico")
    private AlunoEntity alunoEntity;
}
