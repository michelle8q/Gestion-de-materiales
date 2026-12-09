/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.OrdenEntrega;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IOrdenEntregaDAO;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class OrdenEntregaDAO implements IOrdenEntregaDAO {
        
    private static OrdenEntregaDAO instance;
    
    private OrdenEntregaDAO() {
        
    }
    
    public static OrdenEntregaDAO getInstance() {
        if(instance == null) {
            instance = new OrdenEntregaDAO();
        }
        return instance;
    }

    @Override
    public OrdenEntrega guardarOrdenEntrega(OrdenEntrega ordenEntrega) throws PersistenciaException {
        OrdenEntrega guadada = Almacen.guardarOrdenEntrega(ordenEntrega);
        if(guadada == null) {
            throw new PersistenciaException("No se pudo guardar orden");
        }
        return guadada;
    }    

    @Override
    public List<OrdenEntrega> obtenerOrdenesEntrega() throws PersistenciaException {
        List<OrdenEntrega> ordenes = Almacen.obtenerOrdenesEntrega();
        if(ordenes == null) {
            throw new PersistenciaException("No se encontraron ordenes confirmadas");
        }
        return ordenes;    
    }

    @Override
    public List<OrdenEntrega> filtrarOrdenesHorario(List<OrdenEntrega> ordenes, Date fecha, LocalTime horaInicio, LocalTime horaFin) throws PersistenciaException {
        List<OrdenEntrega> enHorario = new ArrayList<>();
        for(int i = 0; i < ordenes.size(); i++) {
            if("PROGRAMADA".equals(ordenes.get(i).getEstado()) && mismoDia(ordenes.get(i).getFechaEntrega(), fecha) && horaInicio.isBefore(ordenes.get(i).getHoraEntrega())
                && ordenes.get(i).getHoraInicio().isBefore(horaFin)) {
                enHorario.add(ordenes.get(i));
            }
        }
        
        return enHorario;
    }
    
    private boolean mismoDia(Date fecha1, Date fecha2) {
        LocalDate dia1 = fecha1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate dia2 = fecha2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return dia1.equals(dia2);
    }


    @Override
    public List<OrdenEntrega> obtenerOrdenesEnHorario(Date fecha, LocalTime horaInicio, LocalTime horaFin) throws PersistenciaException {
        validarHorario(fecha, horaInicio, horaFin);
        List<OrdenEntrega> ordenes = obtenerOrdenesEntrega();
        if(ordenes == null) {
            throw new PersistenciaException("No se encontraron ordenes en entrega");
        }
        return filtrarOrdenesHorario(ordenes, fecha, horaInicio, horaFin);       
    }
    
    private void validarHorario(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        if(horaInicio == null || fecha == null || horaFin == null) {
           throw new PersistenciaException("La fecha y el horario no deben estar vacios");
        }
        if(!horaInicio.isBefore(horaFin)) {
           throw new PersistenciaException("La hora de inicio debe ser anterior a la hora fin/entrega.");
        }
    }
        
}
