/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Camion;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface ICamionDAO {
    List<Camion> consultarCamiones();
    float consultarCapacidad(int idCamion);
    Camion consultarCamionPorId(int idCamion);
    
}
