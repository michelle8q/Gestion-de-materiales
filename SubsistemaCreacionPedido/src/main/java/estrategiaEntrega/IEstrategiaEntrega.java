/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package estrategiaEntrega;

/**
 * La  interfaz que declara las operaciones en comun para las estrategias 
 * concretas.
 * 
 * @author cinca
 */
public interface IEstrategiaEntrega {
    boolean fechaLimite();
    float calcularCostoEnvio();
}
