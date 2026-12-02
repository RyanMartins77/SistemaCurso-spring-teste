package com.example.sistema_curso_pring.Controller;

import com.example.sistema_curso_pring.DTO.AlunoDTO;
import com.example.sistema_curso_pring.DTO.AlunoProjection;
import com.example.sistema_curso_pring.Service.AlunoService;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
@RequiredArgsConstructor
public class AlunoController {
    private final AlunoService alunoService;

    @PostMapping
    public ResponseEntity<AlunoDTO> criarAluno(@Valid @RequestBody AlunoDTO alunoDTO) throws
            NotFoundException, BadRequestException {
        return ResponseEntity.status(201).body(alunoService.criarAluno(alunoDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirAluno(@PathVariable Integer id) throws NotFoundException, BadRequestException {
        alunoService.excluirAluno(id);
        return ResponseEntity.status(204).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<AlunoDTO> atualizar(
            @PathVariable Integer id,
            @RequestBody AlunoDTO alunoDTO) throws NotFoundException {

        return ResponseEntity.ok(alunoService.atualizar(id, alunoDTO));
    }
    @GetMapping
    public List<AlunoProjection> getallpageable(@PageableDefault(size = 5, sort = "id") Pageable pageable){
        return alunoService.listarPorPagina(pageable).getContent();
    }
}
