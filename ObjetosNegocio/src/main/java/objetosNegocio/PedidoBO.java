/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio;

import Entidades.Pedido;
import adapters.PedidoAdaptador;
import daos.PedidoDAO;
import dtos.PedidoDTO;
import excepciones.NegocioException;
import excepciones.PersistenciaException;
import interfaces.IPedidoBO;
import java.util.List;

/**
 * Objeto negocio que usa AlmacenTemporal temporalmente.
 * @author cinca
 */
public class PedidoBO implements IPedidoBO {
    private static PedidoBO instancia;
    private PedidoDAO pedidoDAO = PedidoDAO.getInstance();
    
    private PedidoBO() {
        
    }
    
    public static PedidoBO getInstance() {
        if(instancia == null) {
            instancia = new PedidoBO();
        }
        return instancia;
    }
       
    @Override
    public PedidoDTO guardarPedido(PedidoDTO pedido) throws NegocioException {
        try {
            Pedido almacenado = pedidoDAO.guardarPedido(PedidoAdaptador.covertirAEntidad(pedido));
            return PedidoAdaptador.convertirADTO(almacenado);
            
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }

    @Override
    public PedidoDTO consultarPedido(int idPedido) throws NegocioException {
        try { 
            return PedidoAdaptador.convertirADTO(pedidoDAO.consultarPedido(idPedido));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        } 
    }    

    @Override
    public List<PedidoDTO> consultarPedidosConfirmados() throws NegocioException {
        try { 
            return PedidoAdaptador.listaDTOS(pedidoDAO.consultarPedidosConfirmados());
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }
    }
    
    @Override
    public Boolean guardarPedidoProgramado(int idPedido, String estado) throws NegocioException {
        try {
            PedidoDTO pedido = consultarPedido(idPedido);
            pedido.setEstado(estado);
            return true;
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }   
    }
    
    @Override   
    public PedidoDTO consultarPedidoPorTelefono(String telefono) throws NegocioException {
        try { 
            return PedidoAdaptador.convertirADTO(pedidoDAO.consultarPedidoPorTelefono(telefono));
        } catch (PersistenciaException e) {
            throw new NegocioException(e.getMessage());
        }        
    }
    
}
