/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Camionero;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface ICamioneroDAO {
    List<Camionero> obtenerCamioneros();
    Camionero obtenerCamioneroPorId(int idCamionero);
    List<Camionero> obtenerCamionerosLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin);   

}
