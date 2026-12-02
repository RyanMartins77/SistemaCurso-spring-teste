package com.example.sistema_curso_pring.Controller;

import com.example.sistema_curso_pring.DTO.PerfilAcademicoDTO;
import com.example.sistema_curso_pring.DTO.PerfilAcademicoProjection;
import com.example.sistema_curso_pring.Service.PerfilAcademicoService;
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
@RequestMapping("/api/perfilAcademico")
@RequiredArgsConstructor
public class perfilAcademicoController {
    private final PerfilAcademicoService perfilAcademicoService;

    @PostMapping
    public ResponseEntity<PerfilAcademicoDTO> criarPerfil(@Valid @RequestBody PerfilAcademicoDTO perfilAcademicoDTO){
        return ResponseEntity.status(201)
                .body(perfilAcademicoService.criaPerfil(perfilAcademicoDTO));
    }

    @GetMapping
    public ResponseEntity<Page<PerfilAcademicoProjection>> listarPerfil(@PageableDefault(size = 5, sort = "id") Pageable pageable){
        return ResponseEntity.status(201)
                .body(perfilAcademicoService.listarPerfil(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirAluno(@PathVariable Integer id)throws BadRequestException {
        perfilAcademicoService.excluirPerfil(id);
        return ResponseEntity.status(204).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerfilAcademicoDTO> atualizar(@PathVariable Integer id, @Valid @RequestBody PerfilAcademicoDTO perfilAcademicoDTO) throws NotFoundException {
        return ResponseEntity.ok(perfilAcademicoService.atualizar(id, perfilAcademicoDTO));

    }


}
