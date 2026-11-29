/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Jorge
 */
public class SolicitudCalculoPaqueteDTO {
    private int idPaquete;
    private float medidaSolicitada;
    private String unidadMedida;
    private List<DetallePaqueteInfraestructuraDTO> materiales;

    public SolicitudCalculoPaqueteDTO() {
    }

    public SolicitudCalculoPaqueteDTO(int idPaquete, float medidaSolicitada, String unidadMedida, List<DetallePaqueteInfraestructuraDTO> materiales) {
        this.idPaquete = idPaquete;
        this.medidaSolicitada = medidaSolicitada;
        this.unidadMedida = unidadMedida;
        this.materiales = materiales;
    }

    public int getIdPaquete() {
        return idPaquete;
    }

    public void setIdPaquete(int idPaquete) {
        this.idPaquete = idPaquete;
    }

    public float getMedidaSolicitada() {
        return medidaSolicitada;
    }

    public void setMedidaSolicitada(float medidaSolicitada) {
        this.medidaSolicitada = medidaSolicitada;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public List<DetallePaqueteInfraestructuraDTO> getMateriales() {
        return materiales;
    }

    public void setMateriales(List<DetallePaqueteInfraestructuraDTO> materiales) {
        this.materiales = materiales;
    }
}