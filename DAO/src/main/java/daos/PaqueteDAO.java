/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Paquete;
import almacen.Almacen;
import excepciones.PersistenciaException;
import interfaces.IPaqueteDAO;
import java.util.List;

/**
 *
 * @author cinca
 */
public class PaqueteDAO implements IPaqueteDAO {
    
    private static PaqueteDAO instance;
    
    private PaqueteDAO() {
        
    }
    
    public static PaqueteDAO getInstance() {
        if(instance == null) {
            instance = new PaqueteDAO();
        }
        return instance;
    }
    
    @Override
    public List<Paquete> obtenerPaquetes() {
        List<Paquete> materiales = Almacen.obtenerPaquetes();

        if(materiales == null) {
           throw new PersistenciaException("No se encontraron los materiales");
        }
        
        return materiales;
    }    
    
}
