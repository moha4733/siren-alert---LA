package com.example.sirenalertla.repository;

import com.example.sirenalertla.entity.Siren;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SirenRepository extends JpaRepository<Siren,Long> {
}
