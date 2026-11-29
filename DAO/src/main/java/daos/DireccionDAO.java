/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import Entidades.Direccion;
import almacen.Almacen;
import dtos.DireccionDTO;
import excepciones.PersistenciaException;
import interfaces.IDireccionDAO;
import java.util.List;

/**
 *
 * @author cinca
 */
public class DireccionDAO implements IDireccionDAO {
        
    private static DireccionDAO instance;
    
    private DireccionDAO() {
        
    }
    
    public static DireccionDAO getInstance() {
        if(instance == null) {
            instance = new DireccionDAO();
        }
        return instance;
    }
    @Override
    public List<Direccion> consultarDirecciones(int idCliente) {
        List<Direccion> direcciones = Almacen.obtenerDirecciones(idCliente);

        if(direcciones == null) {
           throw new PersistenciaException("No se encontraron los materiales");
        }
        
        return direcciones;    }

    @Override
    public Direccion guardarDireccion(int idCliente, Direccion direccion) {
        Direccion almacenado = Almacen.guardarDireccion(idCliente, direccion);
        if(almacenado == null) {
            throw new PersistenciaException("No se pudo guardar la direccion");
        }
        return almacenado;
    }    
    
}
