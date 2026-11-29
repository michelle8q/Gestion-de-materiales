/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.math.BigDecimal;

/**
 *
 * @author ACER
 */
public class MaterialCalculadoDTO {

    private int idMaterial;
    private String nombreMaterial;
    private float cantidadNecesaria;
    private String unidadMedida;

    public MaterialCalculadoDTO() {
    }

    public MaterialCalculadoDTO(
            int idMaterial,
            String nombreMaterial,
            float cantidadNecesaria,
            String unidadMedida) {

        this.idMaterial = idMaterial;
        this.nombreMaterial = nombreMaterial;
        this.cantidadNecesaria = cantidadNecesaria;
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

    public float getCantidadNecesaria() {
        return cantidadNecesaria;
    }

    public void setCantidadNecesaria(float cantidadNecesaria) {
        this.cantidadNecesaria = cantidadNecesaria;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }
}