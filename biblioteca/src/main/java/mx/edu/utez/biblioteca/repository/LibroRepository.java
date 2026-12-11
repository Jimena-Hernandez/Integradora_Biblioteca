package mx.edu.utez.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.utez.biblioteca.entity.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByAutorId(Long autorId);

}