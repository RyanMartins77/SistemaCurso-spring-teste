package com.example.sistema_curso_pring.Service;

import com.example.sistema_curso_pring.DTO.PerfilAcademicoDTO;
import com.example.sistema_curso_pring.DTO.PerfilAcademicoProjection;
import com.example.sistema_curso_pring.Model.PerfilAcademico;
import com.example.sistema_curso_pring.Repository.AlunoRepository;
import com.example.sistema_curso_pring.Repository.PerfilAcademicoRepository;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PerfilAcademicoService {
    private final PerfilAcademicoRepository perfilAcademicoRepository;
     private final AlunoRepository alunoRepository;
    public PerfilAcademicoDTO criaPerfil(PerfilAcademicoDTO perfilAcademicoDTO){
        PerfilAcademico perfil = PerfilAcademico.builder()
                .instituicaoAnterior(perfilAcademicoDTO.getInstituicaoAnterior())
                .nivelEscolaridade(perfilAcademicoDTO.getNivelEscolaridade())
                .anoConclusao(perfilAcademicoDTO.getAnoConclusao())
                .build();
        perfilAcademicoRepository.save(perfil);

        return PerfilAcademicoDTO.builder()
                .instituicaoAnterior(perfilAcademicoDTO.getInstituicaoAnterior())
                .nivelEscolaridade(perfil.getNivelEscolaridade())
                .anoConclusao(perfilAcademicoDTO.getAnoConclusao()).build();
    }
    public Page<PerfilAcademicoProjection> listarPerfil(Pageable pageable){
        return perfilAcademicoRepository.findAllProjectedBy(pageable);
    }

    public void excluirPerfil(Integer id) throws BadRequestException {
        if (alunoRepository.existsByPerfilAcademicoId(id))
            throw new BadRequestException("Não é possível excluir: perfil associado a um aluno");
        perfilAcademicoRepository.deleteById(id);

    }
    public PerfilAcademicoDTO atualizar(Integer id, PerfilAcademicoDTO perfilAcademicoDTO)throws NotFoundException{
        PerfilAcademico perfil= perfilAcademicoRepository.findById(id).orElseThrow(() -> new NotFoundException("Perfil nao encontrado"));

        perfil.setInstituicaoAnterior(perfilAcademicoDTO.getInstituicaoAnterior());
        perfil.setNivelEscolaridade(perfilAcademicoDTO.getNivelEscolaridade());
        perfil.setAnoConclusao(perfilAcademicoDTO.getAnoConclusao());

        PerfilAcademico save = perfilAcademicoRepository.save(perfil);
        return PerfilAcademicoDTO.builder().id(save.getId())
                .instituicaoAnterior(save.getInstituicaoAnterior())
                .nivelEscolaridade(save.getNivelEscolaridade())
                .anoConclusao(save.getAnoConclusao()).build();

    }

}
