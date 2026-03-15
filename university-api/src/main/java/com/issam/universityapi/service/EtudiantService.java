package com.issam.universityapi.service;

import com.issam.universityapi.dto.EtudiantRequestDTO;
import com.issam.universityapi.dto.EtudiantResponseDTO;
import com.issam.universityapi.entity.EtudiantEntity;
import com.issam.universityapi.exception.ResourceNotFoundException;
import com.issam.universityapi.mapper.EtudiantMapper;
import com.issam.universityapi.repository.EtudiantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final EtudiantMapper etudiantMapper;

    public EtudiantService(EtudiantRepository etudiantRepository, EtudiantMapper etudiantMapper) {
        this.etudiantRepository = etudiantRepository;
        this.etudiantMapper = etudiantMapper;
    }

    public EtudiantResponseDTO addEtudiant(EtudiantRequestDTO dto) {
        EtudiantEntity etudiant = etudiantMapper.toEntity(dto);
        EtudiantEntity savedEtudiant = etudiantRepository.save(etudiant);
        return etudiantMapper.toResponseDTO(savedEtudiant);
    }

    public List<EtudiantResponseDTO> getAllEtudiants() {
        return etudiantRepository.findAll()
                .stream()
                .map(etudiantMapper::toResponseDTO)
                .toList();
    }

    public EtudiantResponseDTO getEtudiantById(Long id) {
        EtudiantEntity etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id));
        return etudiantMapper.toResponseDTO(etudiant);
    }

    public EtudiantResponseDTO updateEtudiant(Long id, EtudiantRequestDTO dto) {
        EtudiantEntity etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id));

        etudiantMapper.updateEntityFromDTO(dto, etudiant);
        EtudiantEntity updatedEtudiant = etudiantRepository.save(etudiant);

        return etudiantMapper.toResponseDTO(updatedEtudiant);
    }

    public void deleteEtudiant(Long id) {
        EtudiantEntity etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id));

        etudiantRepository.delete(etudiant);
    }
}