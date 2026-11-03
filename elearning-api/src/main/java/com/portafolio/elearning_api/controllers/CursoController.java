package com.portafolio.elearning_api.controllers;

import com.portafolio.elearning_api.models.Curso;
import com.portafolio.elearning_api.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*") // Permite que cualquier frontend (Angular/React) consuma la API
public class CursoController {

    @Autowired
    private CursoService cursoService;

    // Endpoint GET: http://localhost:8081/api/cursos
    @GetMapping
    public List<Curso> listarCursos() {
        return cursoService.obtenerTodos();
    }

    // Endpoint POST: http://localhost:8081/api/cursos
    @PostMapping
    public Curso crearCurso(@RequestBody Curso curso) {
        return cursoService.guardarCurso(curso);
    }

    // Endpoint PUT: http://localhost:8081/api/cursos/{id}
    @PutMapping("/{id}")
    public Curso actualizarCurso(@PathVariable Long id, @RequestBody Curso curso) {
        return cursoService.actualizarCurso(id, curso);
    }

    // Endpoint DELETE: http://localhost:8081/api/cursos/{id}
    @DeleteMapping("/{id}")
    public void eliminarCurso(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
    }
}