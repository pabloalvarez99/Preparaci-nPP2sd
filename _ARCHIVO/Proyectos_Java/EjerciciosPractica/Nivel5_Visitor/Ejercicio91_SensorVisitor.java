package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 91: VISITOR DE SENSORES
 * ============================================
 *
 * OBJETIVO: Visitor para analizar jerarquía de sensores (IoT).
 *
 * INSTRUCCIONES:
 * 1. Crear interface SensorVisitor con:
 *    - void visit(Temperatura t)
 *    - void visit(Humedad h)
 *    - void visit(Presion p)
 *    - void visit(Luz l)
 *    - void visit(Movimiento m)
 *
 * 2. Crear interface Sensor con:
 *    - void accept(SensorVisitor v)
 *    - String getId()
 *    - double getValorActual()
 *    - String getUnidad()
 *    - boolean estaEnRango()
 *
 * 3. Crear clases que implementan Sensor:
 *    - Temperatura: id, valorActual, unidad "°C", rango [10, 30]
 *    - Humedad: id, valorActual, unidad "%", rango [30, 70]
 *    - Presion: id, valorActual, unidad "hPa", rango [1010, 1025]
 *    - Luz: id, valorActual, unidad "lux", rango [0, 1000]
 *    - Movimiento: id, valorActual (0=no, 1=si), unidad "binario"
 *
 * 4. Crear VisitorValorPromedio:
 *    - Acumula getValorActual() y cuenta
 *    - getPromedio(): double
 *    - getCantidad(): int
 *
 * 5. Crear VisitorFueraDeRango:
 *    - Lista sensores donde !estaEnRango()
 *    - getSensoresFueraDeRango(): ArrayList<Sensor>
 *
 * 6. Crear VisitorResumenPorTipo:
 *    - Cuenta Temperatura, Humedad, etc.
 *    - getResumen(): String
 *
 * 7. Crear VisitorValorMaximo y VisitorValorMinimo:
 *    - Encuentra el sensor con mayor/menor getValorActual()
 *
 * 8. En el main:
 *    - Crear lista con 2 temperatura, 1 humedad, 1 presión, 1 luz
 *    - Aplicar visitors
 *    - Mostrar promedio, fuera de rango, resumen
 *
 * SALIDA ESPERADA:
 * === SENSORES ===
 * Valor promedio: 22.5
 * Sensores fuera de rango: 1 (Temperatura sensor1: 35°C)
 * Por tipo: Temperatura 2 | Humedad 1 | Presión 1 | Luz 1
 * Valor máximo: Temperatura sensor2 (28.0 °C)
 * Valor mínimo: Luz sensor4 (150.0 lux)
 */

public class Ejercicio91_SensorVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface SensorVisitor y Sensor

// TODO: Crear clases Temperatura, Humedad, Presion, Luz, Movimiento

// TODO: Crear VisitorValorPromedio, VisitorFueraDeRango, VisitorResumenPorTipo, VisitorValorMaximo, VisitorValorMinimo
