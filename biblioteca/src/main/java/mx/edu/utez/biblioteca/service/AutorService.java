package mx.edu.utez.biblioteca.service;

import java.util.List;
import java.util.ArrayList;

import mx.edu.utez.biblioteca.entity.Autor;
import mx.edu.utez.biblioteca.dto.AutorResponseDTO;
import mx.edu.utez.biblioteca.dto.LibroResponseDTO;
import mx.edu.utez.biblioteca.repository.AutorRepository;

import org.springframework.stereotype.Service;

@Service
public class AutorService {

    private final AutorRepository autorRepository;
    private final LibroService libroService;

    public AutorService(AutorRepository autorRepository,
                        LibroService libroService) {

        this.autorRepository = autorRepository;
        this.libroService = libroService;
    }

    public List<AutorResponseDTO> listar() {

        List<Autor> autores = autorRepository.findAll();

        List<AutorResponseDTO> resultado = new ArrayList<>();

        for (Autor autor : autores) {

            List<LibroResponseDTO> libros =
                    libroService.listarPorAutor(autor.getId());

            AutorResponseDTO dto = new AutorResponseDTO(
                    autor.getId(),
                    autor.getNombre(),
                    libros
            );

            resultado.add(dto);
        }

        return resultado;
    }
}