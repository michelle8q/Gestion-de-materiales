/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import dtos.CamionDTO;
import java.util.List;


/**
 *
 * @author cinca
 */
public interface ICamionBO {
   List<CamionDTO> consultarCamiones();
   float consultarCapacidad(int idCamion);
   CamionDTO consultarCamionPorId(int idCamion);
    
}
