/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estrategiaEntrega;

/**
 * Estrategia concreta que sigue el patron Strategy.
 * Estrategia de entrega a domicilio que implementa las operaciones de la 
 * interfaz de estrategia con las operaciones en comun.
 * Define los costos y la fecha segun la recoleccion en DOMICILIO.
 * 
 * @author cinca
 */
public class EntregaDomicilio implements IEstrategiaEntrega {

    @Override
    public boolean fechaLimite() {
        return false;
    }

    @Override
    public float calcularCostoEnvio() {
        return 100f;
    }
    
}
