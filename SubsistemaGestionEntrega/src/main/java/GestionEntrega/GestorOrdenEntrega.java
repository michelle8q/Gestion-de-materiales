/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.CamionDTO;
import dtos.CamioneroDTO;
import dtos.DireccionDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import excepciones.GestionEntregaException;
import interfaces.ICamionBO;
import interfaces.ICamioneroBO;
import interfaces.IOrdenEntregaBO;
import interfaces.IPedidoBO;
import java.time.LocalTime;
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

    public GestorOrdenEntrega() {
        this.ordenEntregaBO = OrdenEntregaBO.getInstance();
        this.camionBO = CamionBO.getInstance();
        this.camioneroBO = CamioneroBO.getInstance();
        this.pedidoBO = PedidoBO.getInstance();
    }
    
    public List<PedidoDTO> obtenerPedidosSinEntregaProgramada() {
        return pedidoBO.consultarPedidosConfirmados();
    }
    
    public PedidoDTO buscarPedidoPorTelefono(String telefono) {
        return pedidoBO.consultarPedidoPorTelefono(telefono);
    }
    
    private OrdenEntregaDTO crearOrdenEntrega(int id, PedidoDTO pedido, List<CamionDTO> camiones, List<CamioneroDTO> camioneros, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega) {
        return new OrdenEntregaDTO(id, pedido, camiones, camioneros, fecha, fechaEntrega, horaInicio, horaEntrega, pedido.getDireccion(), "PROGRAMADA");
    }
    
    private Boolean guardarPedidoProgramado(int idPedido, String estado) {
        return pedidoBO.guardarPedidoProgramado(idPedido, "PROGRAMADO");
    }
    
    private void validarCapacidadSuficiente(List<CamionDTO> camiones, float pesoTotal) {
        float capacidadCamion = 0;
        for(int i = 0; i < camiones.size(); i++) {
            capacidadCamion += camiones.get(i).getCapacidad();
        }
        if(capacidadCamion < pesoTotal || camiones.isEmpty()) {
            throw new GestionEntregaException("Error: la capacidad es insuficiente");
        }
        
    }
    
 
}
