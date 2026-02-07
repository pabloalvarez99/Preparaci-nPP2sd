package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 129: VISITOR DE DISPOSITIVOS IoT
 * ============================================
 *
 * OBJETIVO: Visitor para dispositivos inteligentes.
 *
 * INSTRUCCIONES:
 * 1. Crear interface DispositivoVisitor con:
 *    - void visit(Bombillo b)
 *    - void visit(Termostato t)
 *    - void visit(Cerradura c)
 *    - void visit(SensorPuerta s)
 *
 * 2. Crear clase abstracta Dispositivo con:
 *    - id, nombre, encendido (boolean), consumoWatts
 *    - accept(DispositivoVisitor v)
 *    - Método abstracto String getTipoDispositivo()
 *
 * 3. Crear subclases:
 *    - Bombillo: intensidad (%), getTipoDispositivo() "Bombillo"
 *    - Termostato: temperaturaActual, getTipoDispositivo() "Termostato"
 *    - Cerradura: cerrada (boolean), getTipoDispositivo() "Cerradura"
 *    - SensorPuerta: abierta (boolean), getTipoDispositivo() "Sensor"
 *
 * 4. Crear VisitorConsumoTotal: suma consumoWatts de encendidos
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorDispositivosEncendidos: lista encendido==true
 * 7. Crear VisitorDispositivoMayorConsumo
 *
 * 8. En el main:
 *    - Lista con 3 bombillos, 1 termostato, 2 cerraduras, 1 sensor
 *
 * SALIDA ESPERADA:
 * === CASA INTELIGENTE ===
 * Consumo total: 45 W
 * Encendidos: 4
 * Por tipo: Bombillo 3 | Termostato 1 | Cerradura 2 | Sensor 1
 * Mayor consumo: Termostato (20 W)
 */

public class Ejercicio129_DispositivoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface DispositivoVisitor y clase abstracta Dispositivo + subclases

// TODO: Crear VisitorConsumoTotal, VisitorConteoPorTipo, VisitorDispositivosEncendidos, VisitorDispositivoMayorConsumo
