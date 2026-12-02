package com.example.sistema_curso_pring.Controller;

import com.example.sistema_curso_pring.DTO.AlunoDTO;
import com.example.sistema_curso_pring.DTO.MatriculaDTO;
import com.example.sistema_curso_pring.DTO.MatriculaProjection;
import com.example.sistema_curso_pring.Service.MatriculaService;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@RequiredArgsConstructor
public class MatriculaController {
    private final MatriculaService matriculaService;

    @PostMapping
    public ResponseEntity<MatriculaDTO> criarMatricula(@Valid @RequestBody MatriculaDTO matriculaDTO)
            throws
            NotFoundException, BadRequestException {
        return ResponseEntity.status(201).body(matriculaService.criarMatricula(matriculaDTO));
    }
    @GetMapping
    public ResponseEntity<Page<MatriculaProjection>> listarAluno(@PageableDefault(size = 5, sort = "id") Pageable pageable){
        return ResponseEntity.status(201).body(matriculaService.listarMatriculas(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirAluno(@PathVariable Integer id){
        matriculaService.removerMatricula(id);
        return ResponseEntity.status(204).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<MatriculaDTO> atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody MatriculaDTO matriculaDTO) throws NotFoundException {

        return ResponseEntity.ok(matriculaService.atualizar( id ,matriculaDTO));
    }

}
