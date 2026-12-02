package com.example.sistema_curso_pring.Repository;

import com.example.sistema_curso_pring.DTO.PerfilAcademicoProjection;
import com.example.sistema_curso_pring.Model.PerfilAcademico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilAcademicoRepository extends JpaRepository<PerfilAcademico, Integer> {
    Page<PerfilAcademicoProjection> findAllProjectedBy(Pageable pageable);
}
