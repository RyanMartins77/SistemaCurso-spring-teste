package com.example.sistema_curso_pring.Service;

import com.example.sistema_curso_pring.DTO.AlunoDTO;
import com.example.sistema_curso_pring.DTO.AlunoProjection;
import com.example.sistema_curso_pring.Model.AlunoEntity;
import com.example.sistema_curso_pring.Model.PerfilAcademico;
import com.example.sistema_curso_pring.Repository.AlunoRepository;
import com.example.sistema_curso_pring.Repository.PerfilAcademicoRepository;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AlunoService {
    private final AlunoRepository alunoRepository;
    private final PerfilAcademicoRepository perfilAcademicoRepository;

    public AlunoDTO criarAluno(AlunoDTO alunoDTO) throws NotFoundException, BadRequestException {
        PerfilAcademico perfilAcademico = perfilAcademicoRepository
                .findById(alunoDTO.getPerfilAcademicoId())
                .orElseThrow(() -> new NotFoundException("nenhum perfil academico encontrado"));

        if (alunoRepository.existsByPerfilAcademicoId(perfilAcademico.getId())){
            throw new BadRequestException("perfil academico ja associado a outro aluno");
        }

        AlunoEntity alunoEntity = AlunoEntity.builder()
                .nome(alunoDTO.getNome())
                .email(alunoDTO.getEmail())
                .cpf(alunoDTO.getCpf())
                .perfilAcademico(perfilAcademico).build();
        alunoRepository.save(alunoEntity);

        return AlunoDTO.builder()
                .id(alunoEntity.getId())
                .nome(alunoEntity.getNome())
                .email(alunoEntity.getEmail())
                .perfilAcademicoId(alunoEntity.getPerfilAcademico().getId()).build();
    }
    @Transactional
    public void excluirAluno(Integer id) throws NotFoundException, BadRequestException {
       AlunoEntity a1 = alunoRepository.findById(id).orElseThrow(() -> new NotFoundException("aluno nao encontrado"));
       if (!a1.getMatriculaList().isEmpty()){
           throw new BadRequestException("esse aluno tem um vinculo de matricula");
       }
        alunoRepository.delete(a1);
    }
    public AlunoDTO atualizar(Integer id, AlunoDTO alunoDTO)
            throws NotFoundException {

        AlunoEntity aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        aluno.setNome(alunoDTO.getNome());
        aluno.setEmail(alunoDTO.getEmail());
        aluno.setCpf(alunoDTO.getCpf());

        AlunoEntity save = alunoRepository.save(aluno);

        return AlunoDTO.builder()
                .id(save.getId())
                .nome(save.getNome())
                .email(save.getEmail())
                .perfilAcademicoId(
                        save.getPerfilAcademico() != null
                                ? save.getPerfilAcademico().getId()
                                : null
                )
                .build();
    }
    public Page<AlunoProjection> listarPorPagina(Pageable pageable){
        return alunoRepository.findAllProjectedBy(pageable);
    }

}
