package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 09: JERARQUÍA DE VEHÍCULOS
 * ============================================
 *
 * OBJETIVO: Practicar herencia con múltiples niveles de atributos.
 *
 * INSTRUCCIONES:
 * 1. Crear clase base Vehiculo con:
 *    - Atributos protegidos: marca, modelo, año, kilometraje
 *    - Constructor con parámetros
 *    - Getters y Setters
 *    - Método recorrer(double km): aumenta kilometraje
 *    - Método abstracto calcularConsumo(double km): retorna litros
 *    - Método describir(): info básica del vehículo
 *
 * 2. Crear clase Moto extends Vehiculo:
 *    - Atributos: cilindrada (int), tipoMotor (String: "2T" o "4T")
 *    - calcularConsumo: km / 30 (30 km por litro)
 *    - Método hacerWheely(): imprime "[marca] hace wheelie!"
 *
 * 3. Crear clase Auto extends Vehiculo:
 *    - Atributos: numPuertas (int), tipoCombustible (String)
 *    - calcularConsumo: km / 15 (15 km por litro)
 *    - Método activarAireAcondicionado()
 *
 * 4. Crear clase Camion extends Vehiculo:
 *    - Atributos: capacidadCarga (double toneladas), numEjes (int)
 *    - calcularConsumo: km / 5 (5 km por litro, consume más)
 *    - Método cargar(double toneladas): valida no exceder capacidad
 *
 * 5. En el main:
 *    - Crear Moto Honda CBR 2023, 0 km, 600cc, 4T
 *    - Crear Auto Toyota Corolla 2022, 15000 km, 4 puertas, gasolina
 *    - Crear Camion Volvo FH 2021, 80000 km, 25 ton, 3 ejes
 *    - Simular viaje de 500 km para cada uno
 *    - Mostrar consumo de cada vehículo
 *
 * SALIDA ESPERADA:
 * === MOTO ===
 * Honda CBR 2023 - 0 km
 * Cilindrada: 600cc | Motor: 4T
 * Viaje 500 km...
 * Consumo: 16.67 litros
 * Kilometraje actual: 500 km
 *
 * === AUTO ===
 * Toyota Corolla 2022 - 15000 km
 * Puertas: 4 | Combustible: Gasolina
 * Viaje 500 km...
 * Consumo: 33.33 litros
 * Kilometraje actual: 15500 km
 *
 * === CAMIÓN ===
 * Volvo FH 2021 - 80000 km
 * Capacidad: 25.0 ton | Ejes: 3
 * Viaje 500 km...
 * Consumo: 100.0 litros
 * Kilometraje actual: 80500 km
 */

public class Ejercicio09_Vehiculos {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Vehiculo

// TODO: Crear clase Moto extends Vehiculo

// TODO: Crear clase Auto extends Vehiculo

// TODO: Crear clase Camion extends Vehiculo
