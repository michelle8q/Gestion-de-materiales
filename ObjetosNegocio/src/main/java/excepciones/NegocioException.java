/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author cinca
 */
public class NegocioException extends RuntimeException {
        
    /**
    *
    * Constructor vacio
    * 
    */
    public NegocioException() {
        
    }
    
    /**
    * Constructor que inicializa la clase padre al valor de su parametro.
    * @param mensaje mensaje.
    */
    public NegocioException(String mensaje) {
        super(mensaje);
    }    
}
