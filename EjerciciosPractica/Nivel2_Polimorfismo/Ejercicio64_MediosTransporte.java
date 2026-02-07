package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 64: MEDIOS DE TRANSPORTE (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Usar ArrayList polimórfico con jerarquía de transportes.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta MedioTransporte con:
 *    - nombre, capacidadPasajeros, velocidadMaxima
 *    - Método abstracto getTipo(): String
 *    - Método abstracto getDescripcion(): String
 *    - Método concreto getVelocidadEnKmH(): retorna velocidadMaxima
 *
 * 2. Crear subclases:
 *    - Autobus: tipo "Terrestre", descripción con número de ejes
 *    - Tren: tipo "Ferroviario", descripción con tipo de vía
 *    - Barco: tipo "Acuático", descripción con eslora
 *    - Avion: tipo "Aéreo", descripción con altitud de crucero
 *
 * 3. Crear clase Flota con:
 *    - ArrayList<MedioTransporte> medios
 *    - agregar(MedioTransporte m)
 *    - listarTodos(): imprime descripción de cada uno
 *    - getPorTipo(String tipo): retorna ArrayList de ese tipo
 *    - getMayorCapacidad(): retorna el que tiene más capacidadPasajeros
 *    - getMasRapido(): retorna el de mayor velocidadMaxima
 *    - getTotalCapacidad(): suma de todas las capacidades
 *
 * 4. En el main:
 *    - Crear flota con 2 autobuses, 1 tren, 1 barco, 1 avión
 *    - Listar todos
 *    - Mostrar solo los terrestres
 *    - Mostrar mayor capacidad y más rápido
 *    - Mostrar capacidad total
 *
 * SALIDA ESPERADA:
 * === FLOTA ===
 * Autobús "Urban 45" - 45 pasajeros, 120 km/h (2 ejes)
 * Tren "AVE" - 300 pasajeros, 310 km/h (Alta velocidad)
 * ...
 *
 * === SOLO TERRESTRES ===
 * Autobús Urban 45...
 * Tren AVE...
 *
 * Mayor capacidad: Tren AVE (300)
 * Más rápido: Avión Boeing (900 km/h)
 * Capacidad total: 750
 */

public class Ejercicio64_MediosTransporte {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta MedioTransporte y subclases

// TODO: Crear clase Flota
