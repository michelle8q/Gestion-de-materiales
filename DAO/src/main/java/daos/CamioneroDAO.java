/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Camionero;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.ICamioneroDAO;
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
    
    
}
