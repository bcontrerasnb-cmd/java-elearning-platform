package com.portafolio.elearning_api.services;

import com.portafolio.elearning_api.models.Alumno;
import com.portafolio.elearning_api.models.Curso;
import com.portafolio.elearning_api.models.Inscripcion;
import com.portafolio.elearning_api.repositories.AlumnoRepository;
import com.portafolio.elearning_api.repositories.CursoRepository;
import com.portafolio.elearning_api.repositories.InscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InscripcionService {

    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private AlumnoRepository alumnoRepository;

    public List<Inscripcion> obtenerTodas() {
        return inscripcionRepository.findAll();
    }

    @Transactional
    public Inscripcion inscribirAlumno(Long cursoId, Long alumnoId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Alumno alumno = alumnoRepository.findById(alumnoId)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));

        if (curso.getCuposDisponibles() <= 0) {
            throw new RuntimeException("No hay cupos disponibles en este curso");
        }

        curso.setCuposDisponibles(curso.getCuposDisponibles() - 1);
        cursoRepository.save(curso);

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setCurso(curso);
        inscripcion.setAlumno(alumno);

        return inscripcionRepository.save(inscripcion);
    }
}
