package com.example.sistema_curso_pring.Service;

import com.example.sistema_curso_pring.DTO.CursoDTO;
import com.example.sistema_curso_pring.DTO.CursoProjection;
import com.example.sistema_curso_pring.Model.Curso;
import com.example.sistema_curso_pring.Repository.CursoRepository;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CursoService {
  private final CursoRepository cursoRepository;

  public CursoDTO criarCurso(CursoDTO cursoDTO){
      Curso curso = Curso.builder().nome(cursoDTO.getNome())
              .cargaHoraria(cursoDTO.getCargaHoraria())
              .valor(cursoDTO.getValor())
              .build();
       cursoRepository.save(curso);

       return CursoDTO.builder().nome(curso.getNome())
               .cargaHoraria(curso.getCargaHoraria())
               .valor(curso.getValor()).build();
  }
  public Page<CursoProjection> listrCurso(Pageable pageable){
      return cursoRepository.findAllProjectedBy(pageable);
  }
  @Transactional
  public void removerCurso(Integer id) throws NotFoundException, BadRequestException {
      Curso curso = cursoRepository.findById(id).orElseThrow(() -> new NotFoundException("curso nao encontrado"));
       if (!curso.getMatriculaList().isEmpty()){
           throw new BadRequestException("esse ja tem uma matricula");
       }
       cursoRepository.delete(curso);
  }
  public CursoDTO atualizar(Integer id, CursoDTO cursoDTO) throws NotFoundException {
       Curso curso = cursoRepository.findById(id).orElseThrow(() -> new NotFoundException("nao encontrado"));
       curso.setNome(cursoDTO.getNome());
       curso.setValor(cursoDTO.getValor());
       curso.setCargaHoraria(cursoDTO.getCargaHoraria());

      Curso save = cursoRepository.save(curso);
      return CursoDTO.builder().id(save.getId()).nome(save.getNome()).cargaHoraria(save.getCargaHoraria()).valor(save.getValor()).build();

  }

}
