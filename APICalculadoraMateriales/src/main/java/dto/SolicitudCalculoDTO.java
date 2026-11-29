/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author ACER
 */
public class SolicitudCalculoDTO {

    private int idPaquete;
    private float medidaSolicitada;
    private String unidadMedida;
    private List<DetalleMaterialDTO> materiales;

    public SolicitudCalculoDTO() {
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

    public List<DetalleMaterialDTO> getMateriales() {
        return materiales;
    }

    public void setMateriales(List<DetalleMaterialDTO> materiales) {
        this.materiales = materiales;
    }
}