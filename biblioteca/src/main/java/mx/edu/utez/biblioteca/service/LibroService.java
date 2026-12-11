package mx.edu.utez.biblioteca.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import mx.edu.utez.biblioteca.dto.LibroRequestDTO;
import mx.edu.utez.biblioteca.dto.LibroResponseDTO;
import mx.edu.utez.biblioteca.dto.MultaResponseDTO;
import mx.edu.utez.biblioteca.entity.Autor;
import mx.edu.utez.biblioteca.entity.Libro;
import mx.edu.utez.biblioteca.exception.ResourceNotFoundException;
import mx.edu.utez.biblioteca.repository.AutorRepository;
import mx.edu.utez.biblioteca.repository.LibroRepository;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    @Value("${multas.url}")
    private String multasUrl;

    public LibroService(LibroRepository libroRepository,
                        AutorRepository autorRepository) {

        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public Double consultarMulta(String seccion) {

        try {

            SimpleClientHttpRequestFactory factory =
                    new SimpleClientHttpRequestFactory();

            factory.setConnectTimeout(2000);
            factory.setReadTimeout(2000);

            RestTemplate restTemplate = new RestTemplate(factory);

            String url = multasUrl + "/api/multas/{seccion}/0";

            MultaResponseDTO respuesta = restTemplate.getForObject(
                    url,
                    MultaResponseDTO.class,
                    seccion
            );

            if (respuesta != null) {
                return respuesta.getMultaPorDia();
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }

    public LibroResponseDTO convertirDTO(Libro libro) {

        Double multa = consultarMulta(libro.getSeccion());

        return new LibroResponseDTO(
                libro.getId(),
                libro.getTitulo(),
                libro.getSeccion(),
                libro.getAutor().getId(),
                libro.getAutor().getNombre(),
                multa
        );
    }

    public List<LibroResponseDTO> listar() {

        List<Libro> libros = libroRepository.findAll();

        List<LibroResponseDTO> resultado = new ArrayList<>();

        for (Libro libro : libros) {
            resultado.add(convertirDTO(libro));
        }

        return resultado;
    }

    public LibroResponseDTO buscarPorId(Long id) {

        Libro libro = libroRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Libro no encontrado"));

        return convertirDTO(libro);
    }

    public List<LibroResponseDTO> listarPorAutor(Long autorId) {

        if (!autorRepository.existsById(autorId)) {
            throw new ResourceNotFoundException("Autor no encontrado");
        }

        List<Libro> libros = libroRepository.findByAutorId(autorId);

        List<LibroResponseDTO> resultado = new ArrayList<>();

        for (Libro libro : libros) {
            resultado.add(convertirDTO(libro));
        }

        return resultado;
    }

    public LibroResponseDTO agregar(LibroRequestDTO dto) {

        Autor autor = autorRepository.findById(dto.getAutorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Autor no encontrado"));

        Libro libro = new Libro();

        libro.setTitulo(dto.getTitulo());
        libro.setSeccion(dto.getSeccion());
        libro.setAutor(autor);

        Libro guardado = libroRepository.save(libro);

        return convertirDTO(guardado);
    }
}