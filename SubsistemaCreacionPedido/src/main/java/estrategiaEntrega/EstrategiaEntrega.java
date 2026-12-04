/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estrategiaEntrega;

/**
 * La clase que sirve de contexto del patron Strategy para el cliente (GestorCotizacion) la cual
 * utiliza una referencia a la estrategia de entrega seleccionada y delega el 
 * calculo del costo de envio y si existe una fecha limite de recoleccion para
 * el tipo de entrega en TIENDA.
 * 
 * @author cinca
 */
public class EstrategiaEntrega {
    private IEstrategiaEntrega estrategia;

    public EstrategiaEntrega(IEstrategiaEntrega estrategia) {
        this.estrategia = estrategia;
    }
    
    public void setEstrategiaEntrega(IEstrategiaEntrega estrategia) {
       this.estrategia = estrategia; 
    }
    
    public boolean fechaLimite() {
        return estrategia.fechaLimite();
        
    }
    
    public float calcularCostoEnvio() {
        return estrategia.calcularCostoEnvio();
    }
}
