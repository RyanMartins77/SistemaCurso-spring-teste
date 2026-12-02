package com.example.sistema_curso_pring.Model;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.LifecycleState;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "alunos")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@EqualsAndHashCode()
public class AlunoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String nome;
    @Column(unique = true)
    private String email;
    @Column(nullable = false, unique = true)
    private String cpf;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pfa_id")
    private PerfilAcademico perfilAcademico;
    @OneToMany(mappedBy = "alunoEntity")
    private List<Matricula> matriculaList;


}
