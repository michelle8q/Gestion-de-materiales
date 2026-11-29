/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Cliente;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IClienteDAO;
import java.util.List;

/**
 *
 * @author cinca
 */
public class ClienteDAO implements IClienteDAO {
    
    private static ClienteDAO instance;
    
    private ClienteDAO() {
        
    }
    
    public static ClienteDAO getInstance() {
        if(instance == null) {
            instance = new ClienteDAO();
        }
        return instance;
    }


    @Override
    public Cliente consultarCliente(String telefono) throws PersistenciaException {
        Cliente clienteActual = Almacen.buscarCliente(telefono);    
        
        if(clienteActual == null) {
           throw new PersistenciaException("No se encontro el cliente.");
        }
        
        return clienteActual;
    }

    @Override
    public Cliente guardarCliente(Cliente cliente) throws PersistenciaException {
        Cliente almacenado = Almacen.GuardarCliente(cliente);    
        
        if(almacenado == null) {
           throw new PersistenciaException("No se pudo guardar el cliente.");
        }
        
        return almacenado;
    }

    @Override
    public List<Cliente> obtenerClientes() throws PersistenciaException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
