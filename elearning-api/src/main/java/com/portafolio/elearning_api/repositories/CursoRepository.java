package com.portafolio.elearning_api.repositories;

import com.portafolio.elearning_api.models.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    // Al heredar de JpaRepository, Spring Boot nos regala todos los métodos 
    // para hacer CRUD (save, findAll, findById, delete) sin escribir SQL.
}