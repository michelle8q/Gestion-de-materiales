/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import GestionEntrega.ISubsistemaGestionEntregaFachada;
import GestionEntrega.SubsistemaGestionEntregaFachada;
import dtos.CamionDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import dtos.PedidoSeleccionadoDTO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import pantallasProgramarEntrega.BC_EntregaConfirmada;
import pantallasProgramarEntrega.BC_PedidosConfirmados;
import pantallasProgramarEntrega.BC_ProgramacionEntrega;

/**
 *
 * @author cinca
 */
public class NavegadorProgramacionEntrega {
    private Navegador navegadorPrincipal; 
    private final ISubsistemaGestionEntregaFachada subsistemaGestionEntrega= new SubsistemaGestionEntregaFachada();

    
    BC_PedidosConfirmados pedidosConfirmados;
    BC_EntregaConfirmada entregaConfirmada;
    BC_ProgramacionEntrega programacionEntrega;
    
    public NavegadorProgramacionEntrega(Navegador navegadorPrincipal) {
        this.navegadorPrincipal = navegadorPrincipal;
    }
    
    public void mostrarListaPedidosConfirmados() {
        if(pedidosConfirmados == null) {
           pedidosConfirmados = new BC_PedidosConfirmados(this);
        } else {
            pedidosConfirmados.cargarPedidos(obtenerPedidosSinEntregaProgramada());
        }
        navegadorPrincipal.cambiarPanel(pedidosConfirmados);    
    }
    
    public void mostrarProgramacionEntrega(int idPedido) {
        PedidoSeleccionadoDTO pedidoSeleccionado = subsistemaGestionEntrega.seleccionarPedido(idPedido);
        programacionEntrega = new BC_ProgramacionEntrega(this, pedidoSeleccionado);
        navegadorPrincipal.cambiarPanel(programacionEntrega);   
    }        
    
    public void mostrarEntregaProgramada(OrdenEntregaDTO orden) {
        entregaConfirmada = new BC_EntregaConfirmada(navegadorPrincipal.framePrincipal, this, orden);              
        entregaConfirmada.setVisible(true);   
        mostrarListaPedidosConfirmados();
    }         
    
    public void mostrarMenuPrincipal() {
        navegadorPrincipal.mostrarPanelMenuPrincipal();
    }
    
    public List<PedidoDTO> obtenerPedidosSinEntregaProgramada() {
        return subsistemaGestionEntrega.obtenerPedidoSinEntregaProgramada();
    }
    
    public List<PedidoDTO> buscarPedidoPorTelefono(String telefono) {
        return subsistemaGestionEntrega.buscarPedidoPorTelefono(telefono);
    }
    
    public List<CamionDTO> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        return subsistemaGestionEntrega.obtenerCamionesLibres(fecha, horaInicio, horaFin);
    }
    
    public float agregarCamionSeleccionado(int idCamion) {
        return subsistemaGestionEntrega.agregarCamionSeleccionado(idCamion);
    }
   
    public float quitarCamionSeleccionado(int idCamion) {
        return subsistemaGestionEntrega.quitarCamionSeleccionado(idCamion);
    }
    
    public OrdenEntregaDTO confirmarEntrega(PedidoDTO pedido, List<CamionDTO> camiones, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega, float pesoTotal) {
        return subsistemaGestionEntrega.confirmarOrdenEntrega(pedido, camiones, fecha, horaInicio, fechaEntrega, horaEntrega, pesoTotal);       
    }

}
