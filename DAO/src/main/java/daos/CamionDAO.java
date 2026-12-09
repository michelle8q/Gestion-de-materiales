/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.AsignacionTransporte;
import Entidades.Camion;
import Entidades.OrdenEntrega;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.ICamionDAO;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class CamionDAO implements ICamionDAO {
    private static CamionDAO instance;
    
    private CamionDAO() {
        
    }
    
    public static CamionDAO getInstance() {
        if(instance == null) {
            instance = new CamionDAO();
        }
        return instance;
    }


    @Override
    public List<Camion> consultarCamiones() {
        List<Camion> camiones = Almacen.obtenerCamiones();

        if(camiones == null) {
           throw new PersistenciaException("No se encontraron camiones");
        }
        
        return camiones;    
    }

    @Override
    public float consultarCapacidad(int idCamion) {
        float capacidad = Almacen.consultarCapacidad(idCamion);

        if(capacidad < 0) {
           throw new PersistenciaException("la capacidad es invalida");
        }
        
        return capacidad;      
    }

    @Override
    public Camion consultarCamionPorId(int idCamion) {
        Camion camion = Almacen.consultarCamionPorId(idCamion);

        if(camion == null) {
           throw new PersistenciaException("No se encontro el Ccamion consultado");
        }
        
        return camion;      
    }

    @Override
    public List<Camion> obtenerCamionesLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        List<Camion> camiones = consultarCamiones(); 
        List<OrdenEntrega> ordenesEnHorario = OrdenEntregaDAO.getInstance().obtenerOrdenesEnHorario(fecha, horaInicio, horaFin);
        
        List<Camion> camionesLibres = new ArrayList<>();
        for(int i = 0; i < camiones.size(); i++) {
            if(!validarCamionEstaAsignado(camiones.get(i), ordenesEnHorario)) {
                camionesLibres.add(camiones.get(i));
            }
        }
        return camionesLibres;    
    }
    
            
    private boolean validarCamionEstaAsignado(Camion camion, List<OrdenEntrega> ordenesEnHorario) {
        for(int i = 0; i < ordenesEnHorario.size(); i++) {
            List<AsignacionTransporte> asignaciones = ordenesEnHorario.get(i).getAsignaciones();
            for(int j= 0; j<asignaciones.size(); j++) {
                if(asignaciones.get(i).getCamion().getIdCamion() == camion.getIdCamion()) {
                    return true;
                }
            }
        }
        return false;
    }
}
