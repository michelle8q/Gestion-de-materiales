/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

import Entidades.Cliente;
import excepciones.PersistenciaException;
import java.util.List;

/**
 *
 * @author cinca
 */
public interface IClienteDAO {
    
    Cliente consultarCliente(String telefono) throws PersistenciaException;
    Cliente guardarCliente(Cliente cliente) throws PersistenciaException;
    List<Cliente> obtenerClientes() throws PersistenciaException;
}
