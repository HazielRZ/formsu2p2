package com.example.demo.model;

public record Student(
        String nombre,
        String apellidos,
        String carrera,
        String semestre,
        int edad,
        String control
) {}