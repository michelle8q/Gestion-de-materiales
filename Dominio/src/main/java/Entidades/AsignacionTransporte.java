/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author cinca
 */
public class AsignacionTransporte {
    private Camion camion;
    private Camionero camionero;

    public AsignacionTransporte(Camion camion, Camionero camionero) {
        this.camion = camion;
        this.camionero = camionero;
    }

    public Camion getCamioon() {
        return camion;
    }

    public void setCamioon(Camion camioon) {
        this.camion = camioon;
    }

    public Camionero getCamionero() {
        return camionero;
    }

    public void setCamionero(Camionero camionero) {
        this.camionero = camionero;
    }
    
    
}
