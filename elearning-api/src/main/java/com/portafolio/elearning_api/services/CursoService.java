package com.portafolio.elearning_api.services;

import com.portafolio.elearning_api.models.Curso;
import com.portafolio.elearning_api.repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    // Método para listar todos los cursos
    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    // Método para crear o actualizar un curso
    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    // Método para actualizar (UPDATE)
    public Curso actualizarCurso(Long id, Curso detallesCurso) {
        return cursoRepository.findById(id).map(curso -> {
            curso.setNombre(detallesCurso.getNombre());
            curso.setDescripcion(detallesCurso.getDescripcion());
            curso.setCuposMaximos(detallesCurso.getCuposMaximos());
            curso.setCuposDisponibles(detallesCurso.getCuposDisponibles());
            return cursoRepository.save(curso);
        }).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    // Método para eliminar (DELETE)
    public void eliminarCurso(Long id) {
        cursoRepository.deleteById(id);
    }
}