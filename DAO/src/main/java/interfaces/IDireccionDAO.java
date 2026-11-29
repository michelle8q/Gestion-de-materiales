/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.Direccion;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IDireccionDAO {
    List<Direccion> consultarDirecciones(int idCliente);
    Direccion guardarDireccion(int idCliente, Direccion direccion);
}
