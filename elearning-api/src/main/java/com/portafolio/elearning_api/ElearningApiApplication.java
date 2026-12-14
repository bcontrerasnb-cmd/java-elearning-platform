package com.portafolio.elearning_api;

import com.portafolio.elearning_api.models.Alumno;
import com.portafolio.elearning_api.models.Curso;
import com.portafolio.elearning_api.models.Inscripcion;
import com.portafolio.elearning_api.repositories.AlumnoRepository;
import com.portafolio.elearning_api.repositories.CursoRepository;
import com.portafolio.elearning_api.repositories.InscripcionRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@RestController
public class ElearningApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ElearningApiApplication.class, args);
    }

    @GetMapping("/")
    public void redirectToSwagger(HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui/index.html");
    }

    @Bean
    CommandLineRunner seedDatabase(
            CursoRepository cursoRepo,
            AlumnoRepository alumnoRepo,
            InscripcionRepository inscripcionRepo) {
        return args -> {
            if (cursoRepo.count() == 0) {
                Curso c1 = new Curso();
                c1.setNombre("Java 21 & Spring Boot Enterprise");
                c1.setDescripcion("Arquitectura en capas, JPA/Hibernate, validaciones y documentacion OpenAPI.");
                c1.setCuposMaximos(25);
                c1.setCuposDisponibles(23);

                Curso c2 = new Curso();
                c2.setNombre("Python & Data Analytics Aplicado");
                c2.setDescripcion("Analisis exploratorio con Pandas, estadistica aplicada y visualizacion ejecutiva.");
                c2.setCuposMaximos(20);
                c2.setCuposDisponibles(19);

                Curso c3 = new Curso();
                c3.setNombre("Desarrollo Full Stack con Angular");
                c3.setDescripcion("Componentes standalone, programacion reactiva con RxJS y consumo de APIs REST.");
                c3.setCuposMaximos(18);
                c3.setCuposDisponibles(18);

                Curso c4 = new Curso();
                c4.setNombre("Diseno y Optimizacion SQL");
                c4.setDescripcion("Modelado relacional, indices, transacciones ACID y consultas analiticas.");
                c4.setCuposMaximos(15);
                c4.setCuposDisponibles(15);

                cursoRepo.saveAll(List.of(c1, c2, c3, c4));

                Alumno a1 = new Alumno();
                a1.setNombre("Bastian");
                a1.setApellido("Contreras");
                a1.setEmail("bcontreras@educore.cl");

                Alumno a2 = new Alumno();
                a2.setNombre("Camila");
                a2.setApellido("Valdes");
                a2.setEmail("cvaldes@educore.cl");

                Alumno a3 = new Alumno();
                a3.setNombre("Matias");
                a3.setApellido("Sepulveda");
                a3.setEmail("msepulveda@educore.cl");

                alumnoRepo.saveAll(List.of(a1, a2, a3));

                Inscripcion i1 = new Inscripcion();
                i1.setCurso(c1);
                i1.setAlumno(a1);
                i1.setFechaInscripcion(LocalDate.now().minusDays(3));
                i1.setCalificacion(6.8);

                Inscripcion i2 = new Inscripcion();
                i2.setCurso(c1);
                i2.setAlumno(a2);
                i2.setFechaInscripcion(LocalDate.now().minusDays(1));
                i2.setCalificacion(6.5);

                Inscripcion i3 = new Inscripcion();
                i3.setCurso(c2);
                i3.setAlumno(a3);
                i3.setFechaInscripcion(LocalDate.now());
                i3.setCalificacion(null);

                inscripcionRepo.saveAll(List.of(i1, i2, i3));
            }
        };
    }
}
