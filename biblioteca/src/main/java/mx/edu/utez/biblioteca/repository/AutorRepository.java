package mx.edu.utez.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.utez.biblioteca.entity.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {

}