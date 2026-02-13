package com.biblioteca.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "libros") // Esto crea la tabla en tu MySQL de Docker
@Data // Esto genera automáticamente los Getters y Setters
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private String isbn;
    private Integer anioPublicacion;
    private String editorial;
}