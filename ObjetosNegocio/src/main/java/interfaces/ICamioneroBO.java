/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Camionero;
import dtos.CamioneroDTO;
import excepciones.NegocioException;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface ICamioneroBO {
    List<CamioneroDTO> consultarCamioneros() throws NegocioException;
    CamioneroDTO consultarCamioneroPorId(int idCamionero) throws NegocioException;
    List<CamioneroDTO> obtenerCamionerosLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin);
}
