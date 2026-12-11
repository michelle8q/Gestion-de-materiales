/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.CamionDTO;
import excepciones.GestionEntregaException;
import interfaces.ICamionBO;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import objetosNegocio.CamionBO;

/**
 *
 * @author cinca
 */
public class GestorCamion {
    private ICamionBO camionBO;
    private List<CamionDTO> camionesSeleccionados = new ArrayList<>();
    
    public GestorCamion() {
        this.camionBO = CamionBO.getInstance();

    }
    
    public void validarCapacidadSuficiente(List<CamionDTO> camiones, float pesoTotal) {
        if(camiones == null || camiones.isEmpty()) {
           throw new GestionEntregaException("selecciona minimo un camion");
        }
        
        float capacidadCamion = 0;
        for(int i = 0; i < camiones.size(); i++) {
            capacidadCamion += camiones.get(i).getCapacidad();
        }
        if(capacidadCamion < pesoTotal || camiones.isEmpty()) {
            throw new GestionEntregaException("Error: la capacidad es insuficiente");
        }
        
    }
    
    public List<CamionDTO> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        return camionBO.obtenerCamionesLibres(fecha, horaInicio, horaFin);
    }
    
    public float quitarCamionSeleccionado(int idCamion) {
        for(int i = 0; i < camionesSeleccionados.size(); i++) {
            if(camionesSeleccionados.get(i).getIdCamion() == idCamion) {
                camionesSeleccionados.remove(i);
                break;
            }
        }
        return sumarCapacidadSeleccionada();
    }
    
    private float sumarCapacidadSeleccionada() {
        float suma = 0;
        for(int i = 0; i < camionesSeleccionados.size(); i++) {
            suma += camionesSeleccionados.get(i).getCapacidad();
        }
        return suma;
    }
    
    
    public float agregarCamionSeleccionado(int idCamion) {
        CamionDTO camion = camionBO.consultarCamionPorId(idCamion);
        if(camion == null) {
            throw new GestionEntregaException("No se encontro el camion");
        }
        quitarCamionSeleccionado(idCamion);
        camionesSeleccionados.add(camion);
        return sumarCapacidadSeleccionada();
    }
    
    public void limpiarSeleccion() {
       camionesSeleccionados.clear();
    }

}
