/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import dtos.OrdenEntregaDTO;
import excepciones.NegocioException;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IOrdenEntregaBO {
    OrdenEntregaDTO guardarOrdenEntrega(OrdenEntregaDTO ordenEntrega) throws NegocioException;
    List<OrdenEntregaDTO> obtenerOrdenesEntrega() throws NegocioException;
}
