/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.Cliente;
import adapters.ClienteAdaptador;
import daos.ClienteDAO;
import dtos.ClienteDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IClienteBO;

/**
 * Objeto negocio que usa AlmacenTemporal temporalmente.
 * @author cinca
 */
public class ClienteBO implements IClienteBO {
    private static ClienteBO instancia;
    private ClienteDAO clienteDAO = ClienteDAO.getInstance();
    
    private ClienteBO() {
        
    }
    
    public static ClienteBO getInstance() {
        if(instancia == null) {
            instancia = new ClienteBO();
        }
        return instancia;
    }

    @Override
    public ClienteDTO consultarCliente(String telefono) throws NegocioException {
        try { 
            return ClienteAdaptador.convertirADTO(clienteDAO.consultarCliente(telefono));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }    }

    @Override
    public ClienteDTO guardarCliente(ClienteDTO cliente) throws PersistenciaException {
        try {
            Cliente almacenado = clienteDAO.guardarCliente(ClienteAdaptador.convertirAEntidad(cliente));
            return ClienteAdaptador.convertirADTO(almacenado);
            
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }    
    }
    
}
