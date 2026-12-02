package com.example.sistema_curso_pring.Controller;

import com.example.sistema_curso_pring.DTO.CursoDTO;
import com.example.sistema_curso_pring.DTO.CursoProjection;
import com.example.sistema_curso_pring.Service.CursoService;
import com.example.sistema_curso_pring.exception.BadRequestException;
import com.example.sistema_curso_pring.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {
     public final CursoService cursoService;

    @GetMapping
    public ResponseEntity<Page<CursoProjection>> listar(@PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(cursoService.listrCurso(pageable));
    }



    // Criar
    @PostMapping
    public ResponseEntity<CursoDTO> criar(@RequestBody CursoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cursoService.criarCurso(dto));
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<CursoDTO> atualizar(
            @PathVariable Integer id,
            @RequestBody CursoDTO dto) throws NotFoundException {

        return ResponseEntity.ok(cursoService.atualizar(id, dto));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) throws NotFoundException, BadRequestException {
        cursoService.removerCurso(id);
        return ResponseEntity.noContent().build();
    }
}
