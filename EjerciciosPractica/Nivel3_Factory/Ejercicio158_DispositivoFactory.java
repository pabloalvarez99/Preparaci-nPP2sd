package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 158: DISPOSITIVO FACTORY (IoT)
 * ============================================
 *
 * OBJETIVO: Factory que crea dispositivos desde línea.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Dispositivo con:
 *    - id, nombre, encendido (boolean)
 *    - Método abstracto double getConsumoWatts()
 *    - Método abstracto String getTipoDispositivo()
 *
 * 2. Crear subclases:
 *    - Bombillo: intensidad (%), getConsumoWatts() según intensidad
 *    - Termostato: getConsumoWatts() 5
 *    - Sensor: tipo (temperatura/humedad), getConsumoWatts() 0.5
 *    - Actuador: getConsumoWatts() 10
 *
 * 3. Crear DispositivoFactory:
 *    public static Dispositivo crearDesdeLinea(String linea)
 *    Formato: "tipo|id|nombre|encendido|extras"
 *
 * 4. Crear clase RedIoT con:
 *    - ArrayList<Dispositivo> dispositivos
 *    - cargarDesdeLineas(String[])
 *    - getConsumoTotal(): suma getConsumoWatts() de encendidos
 *    - getPorTipo(String tipo): ArrayList
 *
 * 5. En el main:
 *    - Cargar 6-8 dispositivos
 *
 * SALIDA ESPERADA:
 * === RED IoT ===
 * Dispositivos: 8
 * Consumo total: 45.5 W
 */

public class Ejercicio158_DispositivoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Dispositivo y subclases

// TODO: Crear DispositivoFactory y RedIoT
