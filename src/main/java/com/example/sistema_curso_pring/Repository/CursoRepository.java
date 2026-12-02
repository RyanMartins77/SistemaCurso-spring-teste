package com.example.sistema_curso_pring.Repository;

import com.example.sistema_curso_pring.DTO.CursoProjection;
import com.example.sistema_curso_pring.Model.AlunoEntity;
import com.example.sistema_curso_pring.Model.Curso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {


    Page<CursoProjection> findAllProjectedBy(Pageable pageable);
}
