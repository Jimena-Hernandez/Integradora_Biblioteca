package mx.edu.utez.biblioteca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.edu.utez.biblioteca.dto.AutorResponseDTO;
import mx.edu.utez.biblioteca.dto.LibroResponseDTO;
import mx.edu.utez.biblioteca.service.AutorService;
import mx.edu.utez.biblioteca.service.LibroService;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;
    private final LibroService libroService;

    public AutorController(AutorService autorService,
                           LibroService libroService) {

        this.autorService = autorService;
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<List<AutorResponseDTO>> listar() {
        return ResponseEntity.ok(autorService.listar());
    }

    @GetMapping("/{id}/libros")
    public ResponseEntity<List<LibroResponseDTO>> listarLibros(
            @PathVariable Long id) {

        return ResponseEntity.ok(libroService.listarPorAutor(id));
    }
}