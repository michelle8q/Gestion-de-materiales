/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

/**
 *
 * @author cinca
 */
public class CamionDTO {
    private int idCamion;
    private float capacidad;
    private CamioneroDTO camionero;

    public CamionDTO(int idCamion, float capacidad, CamioneroDTO camionero) {
        this.idCamion = idCamion;
        this.capacidad = capacidad;
        this.camionero = camionero;
    }

    public int getIdCamion() {
        return idCamion;
    }

    public void setIdCamion(int idCamion) {
        this.idCamion = idCamion;
    }

    public float getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(float capacidad) {
        this.capacidad = capacidad;
    }

    public CamioneroDTO getCamionero() {
        return camionero;
    }

    public void setCamionero(CamioneroDTO camionero) {
        this.camionero = camionero;
    }
    
    
            
}
