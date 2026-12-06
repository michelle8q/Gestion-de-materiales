/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Camion;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.ICamionDAO;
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
    
}
