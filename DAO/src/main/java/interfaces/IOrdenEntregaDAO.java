/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Entidades.OrdenEntrega;
import excepciones.PersistenciaException;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IOrdenEntregaDAO {
    OrdenEntrega guardarOrdenEntrega(OrdenEntrega ordenEntrega) throws PersistenciaException;
    List<OrdenEntrega> obtenerOrdenesEntrega() throws PersistenciaException;
}
