/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.math.BigDecimal;

/**
 *
 * @author Jorge
 */
public class DetallePaqueteInfraestructuraDTO {
    private int idMaterial;
    private String nombreMaterial;
    private float cantidadPorUnidad;
    private String unidadMedida;

    public DetallePaqueteInfraestructuraDTO() {
        
    }

    public DetallePaqueteInfraestructuraDTO(int idMaterial, String nombreMaterial, float cantidadPorUnidad, String unidadMedida) {
        this.idMaterial = idMaterial;
        this.nombreMaterial = nombreMaterial;
        this.cantidadPorUnidad = cantidadPorUnidad;
        this.unidadMedida = unidadMedida;
    }

    public int getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(int idMaterial) {
        this.idMaterial = idMaterial;
    }

    public String getNombreMaterial() {
        return nombreMaterial;
    }

    public void setNombreMaterial(String nombreMaterial) {
        this.nombreMaterial = nombreMaterial;
    }

    public float getCantidadPorUnidad() {
        return cantidadPorUnidad;
    }

    public void setCantidadPorUnidad(float cantidadPorUnidad) {
        this.cantidadPorUnidad = cantidadPorUnidad;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }
}
