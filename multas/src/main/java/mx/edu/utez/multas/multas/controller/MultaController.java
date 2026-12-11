package mx.edu.utez.multas.multas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.edu.utez.multas.multas.Service.MultaService;
import mx.edu.utez.multas.multas.dto.MultaResponseDTO;

@RestController
@RequestMapping("/api/multas")
public class MultaController {

    private final MultaService multaService;

    public MultaController(MultaService multaService) {
        this.multaService = multaService;
    }

    @GetMapping("/{seccion}/{dias}")
    public ResponseEntity<MultaResponseDTO> calcular(
            @PathVariable String seccion,
            @PathVariable int dias) {

        if (dias < 0) {
            return ResponseEntity.badRequest().build();
        }

        if (!seccion.equalsIgnoreCase("Juvenil")
                && !seccion.equalsIgnoreCase("Romance")
                && !seccion.equalsIgnoreCase("General")) {

            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                multaService.calcular(seccion, dias)
        );
    }
}