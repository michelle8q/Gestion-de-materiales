/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author cinca
 */
public class GestionEntregaException extends RuntimeException {
    
    /**
    *
    * Constructor vacio
    * 
    */
    public GestionEntregaException() {
        
    }
    
    /**
    * Constructor que inicializa la clase padre al valor de su parametro.
    * @param mensaje mensaje.
    */
    public GestionEntregaException(String mensaje) {
        super(mensaje);
    }
}
