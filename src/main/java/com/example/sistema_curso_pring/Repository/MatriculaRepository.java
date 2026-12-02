package com.example.sistema_curso_pring.Repository;

import com.example.sistema_curso_pring.DTO.MatriculaProjection;
import com.example.sistema_curso_pring.Model.Matricula;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Integer> {

    boolean existsByAlunoEntity_IdAndCurso_Id(
            Integer alunoId, Integer cursoId);   // select from where matricula alunoId =? and cursoId = ?

    Page<MatriculaProjection> findAllProjectedBy(Pageable pageable);
}
