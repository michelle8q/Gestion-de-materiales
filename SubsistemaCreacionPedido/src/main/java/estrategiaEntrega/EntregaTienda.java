/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estrategiaEntrega;

/**
 * Estrategia concreta que sigue el patron Strategy.
 * Estrategia de entrega en tienda que implementa las operaciones de la 
 * interfaz de estrategia con las operaciones en comun.
 * Define los costos y la fecha segun la recoleccion en TIENDA.
 * 
 * @author cinca
 */
public class EntregaTienda implements IEstrategiaEntrega {

    @Override
    public boolean fechaLimite() {
        return true;
    }

    @Override
    public float calcularCostoEnvio() {
        return 0f;
    }
    
}
