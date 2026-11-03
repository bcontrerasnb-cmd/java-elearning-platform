package com.portafolio.elearning_api.controllers;

import com.portafolio.elearning_api.models.Inscripcion;
import com.portafolio.elearning_api.services.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionController {

    @Autowired
    private InscripcionService inscripcionService;

    // Endpoint POST: http://localhost:8081/api/inscripciones?cursoId=1&alumnoId=1
    @PostMapping
    public Inscripcion inscribir(@RequestParam Long cursoId, @RequestParam Long alumnoId) {
        return inscripcionService.inscribirAlumno(cursoId, alumnoId);
    }
}