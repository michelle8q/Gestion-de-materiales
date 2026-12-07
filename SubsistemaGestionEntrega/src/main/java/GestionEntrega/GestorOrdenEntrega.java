/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.PedidoDTO;
import interfaces.ICamionBO;
import interfaces.ICamioneroBO;
import interfaces.IOrdenEntregaBO;
import interfaces.IPedidoBO;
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
    
 
}
