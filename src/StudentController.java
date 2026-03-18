package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173") // Permite peticiones desde el entorno de desarrollo de Vue
public class StudentController {

    // Estructura en memoria simulando el modelo de la tabla de Swing
    private final List<Student> students = new ArrayList<>();

    @PostMapping
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {
        // Validación de completitud
        if (student.nombre() == null || student.nombre().trim().isEmpty() ||
                student.apellidos() == null || student.apellidos().trim().isEmpty() ||
                student.control() == null || student.control().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Debe ingresar Nombre, Apellidos y Número de Control.");
        }

        // Validación de integridad (Regla de negocio: Número de control único)
        boolean isDuplicate = students.stream()
                .anyMatch(s -> s.control().equalsIgnoreCase(student.control()));

        if (isDuplicate) {
            return ResponseEntity.badRequest().body("El Número de Control ya se encuentra registrado.");
        }

        students.add(student);
        return ResponseEntity.ok(student);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }
}