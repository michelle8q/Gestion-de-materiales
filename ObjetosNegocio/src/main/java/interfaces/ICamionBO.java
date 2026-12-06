/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import dtos.CamionDTO;
import excepciones.NegocioException;
import java.util.List;


/**
 *
 * @author cinca
 */
public interface ICamionBO {
   List<CamionDTO> consultarCamiones() throws NegocioException;
   float consultarCapacidad(int idCamion) throws NegocioException;
   CamionDTO consultarCamionPorId(int idCamion) throws NegocioException;
    
}
