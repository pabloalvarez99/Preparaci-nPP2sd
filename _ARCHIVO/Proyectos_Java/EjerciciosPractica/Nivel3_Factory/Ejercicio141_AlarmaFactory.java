package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 141: ALARMA FACTORY (DOMÓTICA)
 * ============================================
 *
 * OBJETIVO: Factory que crea alarmas según tipo desde línea.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Alarma con:
 *    - id, nombre, activa (boolean), zona
 *    - Método abstracto String getTipoAlarma()
 *    - Método abstracto int getPrioridad()
 *
 * 2. Crear subclases:
 *    - AlarmaIncendio: sensoresHumo, getPrioridad() 1
 *    - AlarmaIntrusion: sensoresMovimiento, getPrioridad() 2
 *    - AlarmaGas: umbralPPM, getPrioridad() 1
 *    - AlarmaAgua: getPrioridad() 3
 *
 * 3. Crear AlarmaFactory:
 *    public static Alarma crearDesdeLinea(String linea)
 *    Formato: "tipo|id|nombre|activa|zona|extras"
 *
 * 4. Crear clase SistemaAlarmas con:
 *    - ArrayList<Alarma> alarmas
 *    - cargarDesdeLineas(String[])
 *    - getActivas(): activa == true
 *    - getPorPrioridad(int p): ArrayList
 *    - getPorZona(String zona): ArrayList
 *    - getPorTipo(String tipo): ArrayList
 *
 * 5. En el main:
 *    - Cargar 6-8 alarmas
 *
 * SALIDA ESPERADA:
 * === SISTEMA ALARMAS ===
 * Alarmas: 8 | Activas: 6
 * Por tipo: Incendio 2 | Intrusión 3 | Gas 1 | Agua 2
 * Prioridad 1: 3 alarmas
 */

public class Ejercicio141_AlarmaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Alarma y subclases

// TODO: Crear AlarmaFactory y SistemaAlarmas
