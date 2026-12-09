/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.CamioneroDTO;
import interfaces.ICamioneroBO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import objetosNegocio.CamioneroBO;


/**
 *
 * @author cinca
 */
public class GestorCamionero {
    private ICamioneroBO camioneroBO;

    public GestorCamionero() {
        this.camioneroBO = CamioneroBO.getInstance();

    }
    
    public List<CamioneroDTO> obtenerCamionerosLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        return camioneroBO.obtenerCamionerosLibres(fecha, horaInicio, horaFin);

    }
    
}
