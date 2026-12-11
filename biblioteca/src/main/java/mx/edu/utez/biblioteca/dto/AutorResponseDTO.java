package mx.edu.utez.biblioteca.dto;

import java.util.List;

public class AutorResponseDTO {

    private Long id;
    private String nombre;
    private List<LibroResponseDTO> libros;

    public AutorResponseDTO(Long id, String nombre,
                            List<LibroResponseDTO> libros) {
        this.id = id;
        this.nombre = nombre;
        this.libros = libros;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<LibroResponseDTO> getLibros() {
        return libros;
    }
}