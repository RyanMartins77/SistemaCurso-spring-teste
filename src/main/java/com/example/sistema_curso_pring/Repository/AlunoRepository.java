package com.example.sistema_curso_pring.Repository;

import com.example.sistema_curso_pring.DTO.AlunoDTO;
import com.example.sistema_curso_pring.DTO.AlunoProjection;
import com.example.sistema_curso_pring.Model.AlunoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<AlunoEntity,Integer> {

    boolean existsByPerfilAcademicoId(Integer perfilAcademicoId);


    Page<AlunoProjection> findAllProjectedBy(Pageable pageable);
}
