/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estrategiaEntrega;

/**
 *
 * Concreto.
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
