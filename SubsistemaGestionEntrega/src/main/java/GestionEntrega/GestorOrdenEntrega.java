/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.CamionDTO;
import dtos.CamioneroDTO;
import dtos.DetallePedidoDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import dtos.PedidoSeleccionadoDTO;
import excepciones.GestionEntregaException;
import interfaces.ICamionBO;
import interfaces.ICamioneroBO;
import interfaces.IOrdenEntregaBO;
import interfaces.IPedidoBO;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import objetosNegocio.CamionBO;
import objetosNegocio.CamioneroBO;
import objetosNegocio.OrdenEntregaBO;
import objetosNegocio.PedidoBO;

/**
 *
 * @author cinca
 */
public class GestorOrdenEntrega {
    private IOrdenEntregaBO ordenEntregaBO;
    private ICamionBO camionBO;
    private ICamioneroBO camioneroBO;
    private IPedidoBO pedidoBO;
    private List<CamioneroDTO> camionerosAsignados = new ArrayList<>();

    public GestorOrdenEntrega() {
        this.ordenEntregaBO = OrdenEntregaBO.getInstance();
        this.camionBO = CamionBO.getInstance();
        this.camioneroBO = CamioneroBO.getInstance();
        this.pedidoBO = PedidoBO.getInstance();
    }
    
    public List<PedidoDTO> obtenerPedidosSinEntregaProgramada() {
        List<PedidoDTO> confirmados = pedidoBO.consultarPedidosConfirmados();
        List<PedidoDTO> pedidosDomicilio = new ArrayList<>();
        for(int i = 0; i < confirmados.size(); i++) {
            if("DOMICILIO".equals(confirmados.get(i).getFormaSuministro())) {
                pedidosDomicilio.add(confirmados.get(i));
            }
        } 
        
        return pedidosDomicilio;
    }
    
    public PedidoDTO buscarPedidoPorTelefono(String telefono) {
        PedidoDTO pedido = pedidoBO.consultarPedidoPorTelefono(telefono);
        if(!"CONFIRMADO".equals(pedido.getEstado()) || !"DOMICILIO".equals(pedido.getFormaSuministro())) {
            throw new GestionEntregaException("El pedido con el numero ingresado no es un pedido a domicilio por programar.");
        }
        
        return pedido;
    }
    
    public PedidoSeleccionadoDTO seleccionarPedido(int idPedido) {
        PedidoDTO pedido = pedidoBO.consultarPedido(idPedido);
        if(pedido == null) {
            throw new GestionEntregaException("No se encontro el pedido");
        }
        camionerosAsignados.clear();
        return new PedidoSeleccionadoDTO(pedido, calcularPesoTotalMateriales(pedido));
    }
    
    private float calcularPesoTotalMateriales(PedidoDTO pedido) {
        float pesoTotal = 0.0f;
        
        if(pedido == null) {
            throw new GestionEntregaException("Error, el pedido esta vacio.");
        }
        
        if(pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new GestionEntregaException("Error, el pedido no tiene materiales para calcular el peso.");
        }
        
        for(int i = 0; i < pedido.getDetalles().size(); i++) {
            DetallePedidoDTO detalle = pedido.getDetalles().get(i);
            
            if(detalle != null && detalle.getMaterial() != null) {
               pesoTotal += detalle.getCantidad() * detalle.getMaterial().getPesoUnidad();
            }
        }
        return pesoTotal;
    }
    
    private OrdenEntregaDTO crearOrdenEntrega(int id, PedidoDTO pedido, CamionDTO camion, CamioneroDTO camionero, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega) {
        return new OrdenEntregaDTO(id, pedido, camion, camionero, fecha, fechaEntrega, horaInicio, horaEntrega, pedido.getDireccion(), "PROGRAMADA");
    }
    
    private Boolean guardarPedidoProgramado(int idPedido, String estado) {
        return pedidoBO.guardarPedidoProgramado(idPedido, "PROGRAMADO");
    }
    
    public List<CamioneroDTO> obtenerCamionerosLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        return camioneroBO.obtenerCamionerosLibres(fecha, horaInicio, horaFin);

    }
    
}
