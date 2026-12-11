package mx.edu.utez.multas.multas.dto;

public class MultaResponseDTO {

    private double multaPorDia;
    private double multaTotal;

    public MultaResponseDTO(double multaPorDia, double multaTotal) {
        this.multaPorDia = multaPorDia;
        this.multaTotal = multaTotal;
    }

    public double getMultaPorDia() {
        return multaPorDia;
    }

    public double getMultaTotal() {
        return multaTotal;
    }
}