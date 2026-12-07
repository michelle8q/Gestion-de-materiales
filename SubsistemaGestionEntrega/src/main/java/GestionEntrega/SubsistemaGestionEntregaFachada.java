/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.CamionDTO;
import dtos.CamioneroDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class SubsistemaGestionEntregaFachada implements ISubsistemaGestionEntregaFachada {
    private GestorOrdenEntrega gestorOrdenEntrega;
    
    /**
     * Crea la fachade creacion de pedidos e inicializa el
     * control del las clases de control.
     */
    public SubsistemaGestionEntregaFachada() {
        gestorOrdenEntrega = new GestorOrdenEntrega();
    }
    
    @Override
    public List<PedidoDTO> obtenerPedidoSinEntregaProgramada() {
        return gestorOrdenEntrega.obtenerPedidosSinEntregaProgramada();
    }

    @Override
    public float agregarCamionSeleccionado(int idCamion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public float quitarCamionSeleccionado(int idCamion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public OrdenEntregaDTO confirmarOrdenEntrega(PedidoDTO pedido, List<CamionDTO> camiones, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega, float pesoTotal) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<CamionDTO> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public PedidoDTO seleccionarPedido(int idPedido) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<CamioneroDTO> obtenerCamioneros(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public PedidoDTO buscarPedidoPorTelefono(String telefono) {
        return gestorOrdenEntrega.buscarPedidoPorTelefono(telefono);
    }
    
}
