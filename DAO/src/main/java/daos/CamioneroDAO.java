/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.AsignacionTransporte;
import Entidades.Camionero;
import Entidades.OrdenEntrega;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.ICamioneroDAO;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author cinca
 */
public class CamioneroDAO implements ICamioneroDAO {
    private static CamioneroDAO instance;
    
    private CamioneroDAO() {
        
    }
    
    public static CamioneroDAO getInstance() {
        if(instance == null) {
            instance = new CamioneroDAO();
        }
        return instance;
    }

    @Override
    public List<Camionero> obtenerCamioneros() {
        List<Camionero> camioneros = Almacen.obtenerCamioneros();

        if(camioneros == null) {
           throw new PersistenciaException("No se encontraron camioneros");
        }
        
        return camioneros;     
    }

    @Override
    public Camionero obtenerCamioneroPorId(int idCamionero) {
        Camionero camionero = Almacen.consultarCamioneroPorId(idCamionero);

        if(camionero == null) {
           throw new PersistenciaException("No se encontro el camionero consultado");
        }
        
        return camionero;        
    }

    @Override
    public List<Camionero> obtenerCamionerosLibres(Date fecha, LocalTime horaInicio, LocalTime horaFin) {
        List<Camionero> camioneros = obtenerCamioneros(); 
        List<OrdenEntrega> ordenesEnHorario = OrdenEntregaDAO.getInstance().obtenerOrdenesEnHorario(fecha, horaInicio, horaFin);
        
        List<Camionero> camionerosLibres = new ArrayList<>();
        for(int i = 0; i < camioneros.size(); i++) {
            if(!validarCamioneroEstaAsignado(camioneros.get(i), ordenesEnHorario)) {
                camionerosLibres.add(camioneros.get(i));
            }
        }
        return camionerosLibres;    
    }
    
            
    private boolean validarCamioneroEstaAsignado(Camionero camionero, List<OrdenEntrega> ordenesEnHorario) {
        for(int i = 0; i < ordenesEnHorario.size(); i++) {
            List<AsignacionTransporte> asignaciones = ordenesEnHorario.get(i).getAsignaciones();
            for(int j= 0; j<asignaciones.size(); j++) {
                if(asignaciones.get(i).getCamionero().getIdCamionero() == camionero.getIdCamionero()) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
}
