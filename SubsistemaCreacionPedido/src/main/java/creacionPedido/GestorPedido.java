/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package creacionPedido;

import dtos.CotizacionDTO;
import dtos.DetallePedidoDTO;
import dtos.DetallePropuestaDTO;
import dtos.DireccionDTO;
import dtos.MaterialDTO;
import dtos.PedidoDTO;
import dtos.PropuestaMaterialesDTO;
import excepciones.CreacionPedidoException;
import gestionInventario.GestionInventarioFachada;
import interfaces.IDireccionBO;
import interfaces.IPedidoBO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import objetosNegocio.DireccionBO;
import objetosNegocio.PedidoBO;
import gestionInventario.ISubsistemaGestionInventario;

/**
 *
 * @author cinca
 */
public class GestorPedido {
    
    private IPedidoBO pedidoBO;
    private IDireccionBO direccionBO;
    private DireccionDTO direccionActual;
    private ISubsistemaGestionInventario inventario;
    
    public GestorPedido() {
        this.pedidoBO = PedidoBO.getInstance();
        this.direccionBO = DireccionBO.getInstance();
        this.inventario= new GestionInventarioFachada();
    }
    
    public PedidoDTO confirmarPedido(CotizacionDTO cotizacion) throws CreacionPedidoException {
        if(cotizacion == null || cotizacion.getPropuesta() == null) {
            throw new CreacionPedidoException("No hay una cotizacion disponible.");
        }
        
        PropuestaMaterialesDTO propuesta = cotizacion.getPropuesta();
        
        validarDatosConfirmacionPedido(propuesta, cotizacion.getTipoEntrega(), direccionActual, cotizacion);
        List<DetallePedidoDTO> detalles = new ArrayList<>();
        

        for (int i = 0; i < propuesta.getDetalles().size(); i++) {
            DetallePropuestaDTO detalle = propuesta.getDetalles().get(i);
            MaterialDTO materialEncontrado = inventario.consultarMaterial(detalle.getMaterial().getNombre());
            
            if(!inventario.validarMaterialDisponible(materialEncontrado, detalle.getCantidad())) {
                throw new CreacionPedidoException("No hay existencias del material" + detalle.getMaterial().getNombre());
            }
        }

        for(int i= 0; i< propuesta.getDetalles().size(); i++) {
            DetallePropuestaDTO detalle = propuesta.getDetalles().get(i);
            MaterialDTO materialEncontrado = inventario.consultarMaterial(detalle.getMaterial().getNombre());

            if(!inventario.actualizarCantidad(materialEncontrado, detalle.getCantidad())) {
                throw new CreacionPedidoException("No fue posible actualizar el inventario del material" + detalle.getMaterial().getNombre());
            }
                  
        detalles.add(new DetallePedidoDTO(detalle.getMaterial(), detalle.getCantidad(), 
                detalle.getPrecioUnitario(), detalle.getCantidad() * detalle.getPrecioUnitario()));
        }
        
        PedidoDTO pedido = new PedidoDTO(0, cotizacion.getTipoEntrega(), new Date(), "CONFIRMADO",
                           cotizacion.getTotal(), propuesta.getCliente(), detalles);
        
        PedidoDTO pedidoAlmacenado = pedidoBO.guardarPedido(pedido);
        
        if (pedidoAlmacenado == null) {
           throw new CreacionPedidoException("Error al guardar el pedido.");
        }
        
        return pedidoAlmacenado;

    }
    
    private void validarDatosConfirmacionPedido(PropuestaMaterialesDTO propuesta, String tipoEntrega, DireccionDTO direccion, CotizacionDTO cotizacion) throws CreacionPedidoException {
        if(propuesta == null || !"PENDIENTE".equals(propuesta.getEstado())) {
            throw new CreacionPedidoException("No hay una propuesta pendiente para confirmar");
        }   
        
        if(propuesta.getDetalles() == null || propuesta.getDetalles().isEmpty()) {
           throw new CreacionPedidoException("Agrega minimo un material para confirmar el pedido."); 
        }
        
        if(tipoEntrega == null || cotizacion== null) {
            throw new CreacionPedidoException("Se necesitan datos para confirmar el pedido.");
        }
        
        if("DOMICILIO".equals(tipoEntrega) && direccion == null) {          
            throw new CreacionPedidoException("Se debe seleccionar una direccion para la entrega a domicilio.");
        }   
        
    }
    
    public void seleccionarDireccion(DireccionDTO direccion) {
        direccionActual = direccion;
    }
    
    public DireccionDTO obtenerDireccionSeleccionada() {
        return direccionActual;
    }
    
    public List<DireccionDTO> obtenerDirecciones(int idCliente) {
        return direccionBO.consultarDirecciones(idCliente);
    }
    
    public DireccionDTO guardarDireccion(int idCliente, DireccionDTO direccion) {
        return direccionBO.guardarDireccion(idCliente, direccion);
    }
}
