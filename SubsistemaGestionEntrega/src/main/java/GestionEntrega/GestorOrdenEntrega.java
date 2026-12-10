/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.AsignacionTransporteDTO;
import dtos.CamionDTO;
import dtos.CamioneroDTO;
import dtos.DetallePedidoDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import dtos.PedidoSeleccionadoDTO;
import excepciones.GestionEntregaException;
import interfaces.IOrdenEntregaBO;
import interfaces.IPedidoBO;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import objetosNegocio.OrdenEntregaBO;
import objetosNegocio.PedidoBO;

/**
 *
 * @author cinca
 */
public class GestorOrdenEntrega {
    private IOrdenEntregaBO ordenEntregaBO;
    private IPedidoBO pedidoBO;
    private GestorCamion gestorCamion;
    private GestorCamionero gestorCamionero;

    public GestorOrdenEntrega(GestorCamion gestorCamion, GestorCamionero gestorCamionero) {
        this.ordenEntregaBO = OrdenEntregaBO.getInstance();
        this.pedidoBO = PedidoBO.getInstance();
        this.gestorCamion = gestorCamion;
        this.gestorCamionero = gestorCamionero;  
    }
    
    public OrdenEntregaDTO confimarOrdenEntrega(PedidoDTO pedido, List<CamionDTO> camiones, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega, float pesoTotal) {
        if(pedido == null) {
            throw new GestionEntregaException("No hay un pedido seleccionado");
        }        
        if(camiones == null || camiones.isEmpty()) {
           throw new GestionEntregaException("selecciona minimo un camion");
        }
                
        List<CamionDTO> camionesLibres = gestorCamion.obtenerCamionesLibres(fechaEntrega, horaInicio, horaEntrega);            
        gestorCamion.validarCapacidadSuficiente(camiones, pesoTotal);
        validarCamionesLibres(camiones, camionesLibres);   
        
        List<CamioneroDTO> camionerosLibres = gestorCamionero.obtenerCamionerosLibres(fechaEntrega, horaInicio, horaEntrega);
       
        if(camionerosLibres.size() < camiones.size()) {
            throw new GestionEntregaException("no hay camioneros libres en ese horario.");
        }
        
        List<AsignacionTransporteDTO> asignaciones = crearAsignaciones(camiones, camionerosLibres);
        OrdenEntregaDTO orden = crearOrdenEntrega(pedido, asignaciones, fecha, horaInicio, fechaEntrega, horaEntrega);
        
        OrdenEntregaDTO ordenAlmacenada = ordenEntregaBO.guardarOrdenEntrega(orden);
        guardarPedidoProgramado(pedido.getIdPedido(), "PROGRAMADO");
                
        gestorCamion.limpiarSeleccion();
        return ordenAlmacenada;
        
    }
    
    private void validarCamionesLibres(List<CamionDTO> camiones, List<CamionDTO> camionesLibres) {
        for(int i= 0; i < camiones.size(); i++) {
            boolean estaLibre = false;
            for(int j =0; j < camionesLibres.size(); j++) {
                if(camionesLibres.get(j).getIdCamion() == camiones.get(i).getIdCamion()){
                    estaLibre= true;
                    break;
                }
            }
            if(!estaLibre) {
               throw new GestionEntregaException("El camion: " + camiones.get(i).getIdCamion() + "ya no esta libre en ese horario"); 
            }
        }     
    }
    
    private List<AsignacionTransporteDTO> crearAsignaciones(List<CamionDTO> camiones, List<CamioneroDTO> camionerosLibres) {
        List<AsignacionTransporteDTO> asignaciones = new ArrayList();
        
        for(int i = 0; i< camiones.size(); i++) {
            CamioneroDTO camioneroLibre = tomarSiguienteCamionero(camionerosLibres);
            asignaciones.add(crearAsignacion(camiones.get(i), camioneroLibre));
        }
        return asignaciones;
    }
    
    private AsignacionTransporteDTO crearAsignacion(CamionDTO camion, CamioneroDTO camionero) {
        return new AsignacionTransporteDTO(camion, camionero);
    }
    
    private CamioneroDTO tomarSiguienteCamionero( List<CamioneroDTO> libres) {
        return libres.remove(0);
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
    
    public List<PedidoDTO> buscarPedidoPorTelefono(String telefono) {
        List<PedidoDTO> pedidos = pedidoBO.consultarPedidoPorTelefono(telefono);
        List<PedidoDTO> aProgramar = new ArrayList<>();
        for(int i = 0; i< pedidos.size(); i++) {
            if(!"CONFIRMADO".equals(pedidos.get(i).getEstado()) || !"DOMICILIO".equals(pedidos.get(i).getFormaSuministro())) {
                continue;
            } 
            aProgramar.add(pedidos.get(i));
        }        
        if(aProgramar.isEmpty()) {
            throw new GestionEntregaException("El pedido con el numero ingresado no es un pedido a domicilio por programar");
        }
        return aProgramar;
    }
    
    public PedidoSeleccionadoDTO seleccionarPedido(int idPedido) {
        PedidoDTO pedido = pedidoBO.consultarPedido(idPedido);
        if(pedido == null) {
            throw new GestionEntregaException("No se encontro el pedido");
        }
        gestorCamion.limpiarSeleccion();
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
    
    private OrdenEntregaDTO crearOrdenEntrega(PedidoDTO pedido, List<AsignacionTransporteDTO> asignaciones, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega) {
        OrdenEntregaBuilder builder = new OrdenEntregaBuilder();
        DirectorOrdenEntrega director = new DirectorOrdenEntrega(builder);
        director.construirOrdenProgramada(pedido, asignaciones, fecha, fechaEntrega, horaInicio, horaEntrega);
        
        return builder.obtenerResultado();
    }
    
    private Boolean guardarPedidoProgramado(int idPedido, String estado) {
        return pedidoBO.guardarPedidoProgramado(idPedido, "PROGRAMADO");
    }
    
    
}
