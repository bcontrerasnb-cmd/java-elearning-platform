package com.portafolio.elearning_api.controllers;

import com.portafolio.elearning_api.models.Inscripcion;
import com.portafolio.elearning_api.services.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionController {

    @Autowired
    private InscripcionService inscripcionService;

    @GetMapping
    public List<Inscripcion> listarInscripciones() {
        return inscripcionService.obtenerTodas();
    }

    @PostMapping
    public Inscripcion inscribir(@RequestParam Long cursoId, @RequestParam Long alumnoId) {
        return inscripcionService.inscribirAlumno(cursoId, alumnoId);
    }
}
