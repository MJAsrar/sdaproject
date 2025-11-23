package com.campuscraves.repository;

import com.campuscraves.model.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CafeRepository extends JpaRepository<Cafe, Integer> {
    Optional<Cafe> findByEmail(String email);
    Boolean existsByEmail(String email);
}

