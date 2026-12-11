package mx.edu.utez.biblioteca.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LibroResponseDTO {

    private Long id;
    private String titulo;
    private String seccion;

    @JsonProperty("Autor ID")
    private Long autorId;
    private String autor;
    
    @JsonProperty("Multa por dia")
    private Double multaPorDia;

    public LibroResponseDTO(Long id, String titulo,
                            String seccion, Long autorId,
                            String autor, Double multaPorDia) {

        this.id = id;
        this.titulo = titulo;
        this.seccion = seccion;
        this.autorId = autorId;
        this.autor = autor;
        this.multaPorDia = multaPorDia;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getSeccion() {
        return seccion;
    }

    public Long getAutorId() {
        return autorId;
    }

    public String getAutor() {
        return autor;
    }

    public Double getMultaPorDia() {
        return multaPorDia;
    }
}