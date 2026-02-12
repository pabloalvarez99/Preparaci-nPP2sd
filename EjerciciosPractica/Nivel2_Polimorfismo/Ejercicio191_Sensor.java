package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 191: SENSORES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes sensores con lectura y umbrales.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Sensor con:
 *    - double getValorActual()
 *    - String getUnidad()
 *    - boolean estaEnRango()
 *    - String getNombre()
 *    - String getAlerta() // mensaje si fuera de rango
 *
 * 2. Crear implementaciones:
 *    - SensorTemperatura: valor, rango [min, max]
 *    - SensorHumedad: valor, rango 0-100
 *    - SensorPresion: valor, rango [1010, 1025] hPa
 *    - SensorLuz: valor en lux, rango [0, 1000]
 *    - SensorMovimiento: valor 0/1, "Sin movimiento" / "Movimiento detectado"
 *
 * 3. Crear clase RedSensores con:
 *    - ArrayList<Sensor> sensores
 *    - agregar(Sensor s)
 *    - getFueraDeRango(): ArrayList ( !estaEnRango() )
 *    - getPorUnidad(String unidad): ArrayList
 *    - getValorPromedio(): solo sensores numéricos
 *    - listarAlertas(): getAlerta() de los que están fuera
 *
 * 4. En el main:
 *    - Red con 2 temperatura, 1 humedad, 1 movimiento
 *
 * SALIDA ESPERADA:
 * === RED SENSORES ===
 * Sensores: 4
 * Fuera de rango: 1
 * Alertas: Temperatura sala: 35°C (max 30)
 */

public class Ejercicio191_Sensor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Sensor e implementaciones

// TODO: Crear clase RedSensores
