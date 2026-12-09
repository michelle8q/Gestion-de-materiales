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
    private Camion camioon;
    private Camionero camionero;

    public AsignacionTransporte(Camion camioon, Camionero camionero) {
        this.camioon = camioon;
        this.camionero = camionero;
    }

    public Camion getCamioon() {
        return camioon;
    }

    public void setCamioon(Camion camioon) {
        this.camioon = camioon;
    }

    public Camionero getCamionero() {
        return camionero;
    }

    public void setCamionero(Camionero camionero) {
        this.camionero = camionero;
    }
    
    
}
