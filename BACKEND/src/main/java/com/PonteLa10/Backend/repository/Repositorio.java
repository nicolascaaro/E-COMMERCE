package com.PonteLa10.Backend.repository;

import com.PonteLa10.Backend.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<Persona, Long> {
}