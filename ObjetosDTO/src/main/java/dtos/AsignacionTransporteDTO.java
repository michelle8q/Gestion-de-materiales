/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

/**
 *
 * @author cinca
 */
public class AsignacionTransporteDTO {
    private CamionDTO camion;
    private CamioneroDTO camionero;

    public AsignacionTransporteDTO(CamionDTO camion, CamioneroDTO camionero) {
        this.camion = camion;
        this.camionero = camionero;
    }

    public CamionDTO getCamion() {
        return camion;
    }

    public void setCamion(CamionDTO camion) {
        this.camion = camion;
    }

    public CamioneroDTO getCamionero() {
        return camionero;
    }

    public void setCamionero(CamioneroDTO camionero) {
        this.camionero = camionero;
    }
}