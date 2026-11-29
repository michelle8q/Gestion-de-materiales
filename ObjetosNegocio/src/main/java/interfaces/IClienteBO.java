/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import dtos.ClienteDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;

/**
 * Interfaz/Contrato de ClienteBO.
 * @author cinca
 */
public interface IClienteBO {
    ClienteDTO consultarCliente(String telefono) throws NegocioException;
    ClienteDTO guardarCliente(ClienteDTO cliente) throws PersistenciaException;
}
