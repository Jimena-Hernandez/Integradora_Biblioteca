package mx.edu.utez.multas.multas.Service;

import org.springframework.stereotype.Service;

import mx.edu.utez.multas.multas.dto.MultaResponseDTO;

@Service
public class MultaService {

    public MultaResponseDTO calcular(String seccion, int dias) {

        double multaPorDia = 0;

        if (seccion.equalsIgnoreCase("Juvenil")) {
            multaPorDia = 20;

        } else if (seccion.equalsIgnoreCase("Romance")) {
            multaPorDia = 30;

        } else if (seccion.equalsIgnoreCase("General")) {
            multaPorDia = 10;
        }

        double multaTotal = multaPorDia * dias;

        return new MultaResponseDTO(multaPorDia, multaTotal);
    }
}