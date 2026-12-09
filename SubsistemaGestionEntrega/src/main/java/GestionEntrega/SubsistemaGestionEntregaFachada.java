/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionEntrega;

import dtos.CamionDTO;
import dtos.CamioneroDTO;
import dtos.OrdenEntregaDTO;
import dtos.PedidoDTO;
import dtos.PedidoSeleccionadoDTO;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class SubsistemaGestionEntregaFachada implements ISubsistemaGestionEntregaFachada {
    private GestorOrdenEntrega gestorOrdenEntrega;
    private GestorCamion gestorCamion;
    private GestorCamionero gestorCamionero;

    
    /**
     * Crea la fachada de Gestion de entrega inicializa el
     * control del las clases de control.
     */
    public SubsistemaGestionEntregaFachada() {
        gestorCamion = new GestorCamion();
        gestorCamionero = new GestorCamionero();
        gestorOrdenEntrega = new GestorOrdenEntrega(gestorCamion, gestorCamionero);
    }
    
    @Override
    public List<PedidoDTO> obtenerPedidoSinEntregaProgramada() {
        return gestorOrdenEntrega.obtenerPedidosSinEntregaProgramada();
    }

    @Override
    public float agregarCamionSeleccionado(int idCamion) {
        return gestorCamion.agregarCamionSeleccionado(idCamion);
    }

    @Override
    public float quitarCamionSeleccionado(int idCamion) {
        return gestorCamion.quitarCamionSeleccionado(idCamion);
    }

    @Override
    public OrdenEntregaDTO confirmarOrdenEntrega(PedidoDTO pedido, List<CamionDTO> camiones, Date fecha, LocalTime horaInicio, Date fechaEntrega, LocalTime horaEntrega, float pesoTotal) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<CamionDTO> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        return gestorCamion.obtenerCamionesLibres(fecha, horaInicio, horaFin);
    }

    @Override
    public PedidoSeleccionadoDTO seleccionarPedido(int idPedido) {
        return gestorOrdenEntrega.seleccionarPedido(idPedido);
    }

    @Override
    public List<CamioneroDTO> obtenerCamioneros(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        return gestorCamionero.obtenerCamionerosLibres(fecha, horaInicio, horaFin);
    }

    @Override
    public PedidoDTO buscarPedidoPorTelefono(String telefono) {
        return gestorOrdenEntrega.buscarPedidoPorTelefono(telefono);
    }

    @Override
    public CamioneroDTO asignarCamionero(int idCamion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
