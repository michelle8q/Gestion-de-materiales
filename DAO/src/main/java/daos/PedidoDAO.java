/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Pedido;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IPedidoDAO;
import java.util.List;

/**
 *
 * @author cinca
 */
public class PedidoDAO implements IPedidoDAO {
    
    private static PedidoDAO instance;
    
    private PedidoDAO() {
        
    }
    
    public static PedidoDAO getInstance() {
        if(instance == null) {
            instance = new PedidoDAO();
        }
        return instance;
    }

    @Override
    public Pedido guardarPedido(Pedido pedido) throws PersistenciaException {
        Pedido almacenado = Almacen.guardarPedido(pedido);
        if(almacenado == null) {
            throw new PersistenciaException("No se pudo guardar el pedido");
        }
        return almacenado;
    }

    @Override
    public Pedido consultarPedido(int idPedido) throws PersistenciaException {
        Pedido pedido = Almacen.consultarPedidoPorId(idPedido);

        if(pedido == null) {
           throw new PersistenciaException("No se encontro el pedido");
        }
        
        return pedido;    
    }

    @Override
    public List<Pedido> consultarPedidosConfirmados() throws PersistenciaException {
        List<Pedido> pedidos = Almacen.obtenerPedidosConfirmados();

        if(pedidos == null) {
           throw new PersistenciaException("No se encontraron pedidos confirmados");
        }
        
        return pedidos;      
    }

    @Override
    public List<Pedido> consultarPedidoPorTelefono(String telefono) throws PersistenciaException {
        List<Pedido> pedidos = Almacen.consultarPedidoPorTelefono(telefono);

        if(pedidos.isEmpty()) {
           throw new PersistenciaException("No se encontraron pedidos con el telefono ingresado");
        }
        
        return pedidos;       
    }

    @Override
    public Pedido cambiarEstadoPedido(int idPedido, String estado) throws PersistenciaException {
        Pedido pedido = consultarPedido(idPedido);
        
        if(pedido == null) {
            throw new PersistenciaException("No se encontro el pedido a actualizar");
        }
        
        pedido.setEstado(estado);
        return pedido;
    }

}
