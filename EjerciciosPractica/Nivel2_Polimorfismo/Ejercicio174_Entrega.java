package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 174: ENTREGAS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes métodos de entrega con costo y plazo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Entrega con:
 *    - double getCosto(double pesoKg, String destino)
 *    - int getPlazoDias()
 *    - String getNombre()
 *    - boolean disponiblePara(String destino)
 *
 * 2. Crear implementaciones:
 *    - CorreoNormal: costo bajo, plazo 5-7
 *    - CorreoExpress: costo medio, plazo 2-3
 *    - Mensajeria: costo por peso y zona
 *    - RetiroEnTienda: costo 0, plazo 0
 *    - Lockers: costo fijo, plazo 1-2
 *
 * 3. Crear clase GestorEntregas con:
 *    - ArrayList<Entrega> metodos
 *    - agregar(Entrega e)
 *    - getMasEconomico(double peso, String dest): menor getCosto
 *    - getMasRapido(): menor getPlazoDias()
 *    - listarDisponibles(String dest): disponiblePara true
 *
 * 4. En el main:
 *    - Gestor con todos los métodos
 *    - Más económico y más rápido para 2 kg, "Santiago"
 *
 * SALIDA ESPERADA:
 * === ENTREGAS ===
 * Para 2 kg a Santiago:
 * Más económico: Retiro en tienda ($0)
 * Más rápido: Retiro en tienda (0 días)
 */

public class Ejercicio174_Entrega {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Entrega e implementaciones

// TODO: Crear clase GestorEntregas
