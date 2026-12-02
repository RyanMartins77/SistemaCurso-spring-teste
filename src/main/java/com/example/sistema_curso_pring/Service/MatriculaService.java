package com.example.sistema_curso_pring.Service;

import com.example.sistema_curso_pring.DTO.MatriculaDTO;
import com.example.sistema_curso_pring.DTO.MatriculaProjection;
import com.example.sistema_curso_pring.Model.AlunoEntity;
import com.example.sistema_curso_pring.Model.Curso;
import com.example.sistema_curso_pring.Model.Matricula;
import com.example.sistema_curso_pring.Repository.AlunoRepository;
import com.example.sistema_curso_pring.Repository.CursoRepository;
import com.example.sistema_curso_pring.Repository.MatriculaRepository;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaService {
    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;


    public MatriculaDTO criarMatricula(MatriculaDTO matriculaDTO) throws NotFoundException, BadRequestException {
        AlunoEntity alunoEntity = alunoRepository.findById(matriculaDTO.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno nao encontrado"));
        Curso cursoId = cursoRepository.findById(matriculaDTO.getCursoId())
                .orElseThrow(() -> new NotFoundException("curso nao encontrado"));
        if (matriculaRepository.existsByAlunoEntity_IdAndCurso_Id(alunoEntity.getId(),cursoId.getId()))
            throw new BadRequestException("aluno ja matriculado nesse curso");

        Matricula m1 = Matricula.builder()
                .dataMatricula(matriculaDTO.getDataMatricula())
                .notaFinal(matriculaDTO.getNotaFinal())
                .status(matriculaDTO.getStatus())
                .alunoEntity(alunoEntity)
                .curso(cursoId)
                .build();
        matriculaRepository.save(m1);

        return MatriculaDTO.builder().id(m1.getId()).dataMatricula(m1.getDataMatricula()).status(m1.getStatus())
                .notaFinal(m1.getNotaFinal()).build();
    }
    public Page<MatriculaProjection> listarMatriculas(Pageable pageable){
        return matriculaRepository.findAllProjectedBy(pageable);
    }
    public void removerMatricula(Integer id){
        matriculaRepository.deleteById(id);
    }
    public MatriculaDTO atualizar(Integer id , MatriculaDTO matriculaDTO) throws NotFoundException {
        Matricula matricula = matriculaRepository.findById(matriculaDTO.getId())
                .orElseThrow(() -> new NotFoundException("matricula nao encontrada"));
        matricula.setDataMatricula(matricula.getDataMatricula());
        matricula.setNotaFinal(matriculaDTO.getNotaFinal());
        matricula.setStatus(matricula.getStatus());
        return MatriculaDTO.builder().id(matricula.getId()).dataMatricula(matricula.getDataMatricula()).status(matricula.getStatus())
                .notaFinal(matricula.getNotaFinal()).build();
    }

}
