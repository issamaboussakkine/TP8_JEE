package com.issam.universityapi.controller;

import jakarta.validation.Valid;
import com.issam.universityapi.dto.EtudiantRequestDTO;
import com.issam.universityapi.dto.EtudiantResponseDTO;
import com.issam.universityapi.service.EtudiantService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponseDTO addEtudiant(@Valid @RequestBody EtudiantRequestDTO dto) {
        return etudiantService.addEtudiant(dto);
    }

    @GetMapping
    public List<EtudiantResponseDTO> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public EtudiantResponseDTO getEtudiantById(@PathVariable Long id) {
        return etudiantService.getEtudiantById(id);
    }

    @PutMapping("/{id}")
    public EtudiantResponseDTO updateEtudiant(@PathVariable Long id,
                                              @Valid @RequestBody EtudiantRequestDTO dto) {
        return etudiantService.updateEtudiant(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
    }
}