package com.biblioteca.api.repository;

import com.biblioteca.api.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Indica que esta clase manejará la base de datos
public interface LibroRepository extends JpaRepository<Libro, Long> {
    // Aquí no necesitas escribir nada más. 
    // JpaRepository ya trae listos los métodos para guardar y buscar libros.
}