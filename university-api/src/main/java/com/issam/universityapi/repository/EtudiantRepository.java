package com.issam.universityapi.repository;

import com.issam.universityapi.entity.EtudiantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<EtudiantEntity, Long> {

    Optional<EtudiantEntity> findByEmail(String email);

    boolean existsByEmail(String email);
}