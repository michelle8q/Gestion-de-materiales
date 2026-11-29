/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package creacionPedido;

import dtos.ClienteDTO;
import excepciones.CreacionPedidoException;
import interfaces.IClienteBO;
import objetosNegocio.ClienteBO;

/**
 *
 * @author cinca
 */
public class ValidadorCliente {
    private IClienteBO clienteBO;
    private ClienteDTO clienteActual;
            
    public ValidadorCliente() {
        this.clienteBO = ClienteBO.getInstance();
    }
    
    public ClienteDTO consultarCliente(String telefono) throws CreacionPedidoException {
        return clienteBO.consultarCliente(telefono);
    }
    
    public ClienteDTO registrarCliente(ClienteDTO cliente) throws CreacionPedidoException {
        return clienteBO.guardarCliente(cliente);
    }
    
    public void establecerClienteActual(ClienteDTO cliente) {
        clienteActual = cliente;
    }
    
    public ClienteDTO obtenerClienteActual() {
        return clienteActual;
    }
    
}
