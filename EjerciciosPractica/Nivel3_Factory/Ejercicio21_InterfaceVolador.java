package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 21: INTERFACE VOLADOR
 * ============================================
 *
 * OBJETIVO: Entender interfaces como contratos de comportamiento.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Volador con:
 *    - void despegar()
 *    - void volar(int alturaMetros)
 *    - void aterrizar()
 *    - int getAltitudMaxima()
 *    - String getTipoVuelo() // "Planear", "Propulsión", "Aleteo"
 *
 * 2. Crear clase Avion que implementa Volador:
 *    - Atributos: modelo, aerolinea, capacidadPasajeros
 *    - despegar(): "Avión [modelo] despegando..."
 *    - volar(): "Volando a [altura] metros"
 *    - aterrizar(): "Avión aterrizando..."
 *    - getAltitudMaxima(): 12000
 *    - getTipoVuelo(): "Propulsión"
 *
 * 3. Crear clase Pajaro que implementa Volador:
 *    - Atributos: especie, envergaduraAlas
 *    - Implementar métodos apropiadamente
 *    - getAltitudMaxima(): depende de especie (águila 3000, gorrión 500)
 *    - getTipoVuelo(): "Aleteo"
 *
 * 4. Crear clase Dron que implementa Volador:
 *    - Atributos: marca, modelo, duracionBateria
 *    - Implementar métodos
 *    - getAltitudMaxima(): 500
 *    - getTipoVuelo(): "Propulsión"
 *
 * 5. Crear clase Helicoptero que implementa Volador:
 *    - Similar a avión pero:
 *    - getAltitudMaxima(): 6000
 *    - despegar(): despegue vertical
 *
 * 6. Crear clase Parapente que implementa Volador:
 *    - Atributos: marca, tamaño
 *    - getTipoVuelo(): "Planear"
 *    - getAltitudMaxima(): 3000
 *
 * 7. Crear clase Torre de Control con:
 *    - ArrayList<Volador> enVuelo
 *    - autorizarDespegue(Volador v): agrega a lista y llama despegar()
 *    - autorizarAterrizaje(Volador v): llama aterrizar() y remueve de lista
 *    - getVoladoresPorTipo(String tipo): filtra por tipoVuelo
 *    - getMayorAltitud(): retorna el que puede volar más alto
 *
 * 8. En el main:
 *    - Crear varios objetos de cada tipo
 *    - Usar torre de control para gestionar vuelos
 *    - Mostrar estadísticas
 *
 * SALIDA ESPERADA:
 * === TORRE DE CONTROL ===
 *
 * Autorizando despegue: Avión Boeing 737
 * Avión Boeing 737 despegando...
 * Volando a 10000 metros
 *
 * Autorizando despegue: Dron DJI Mavic
 * Dron DJI Mavic despegando...
 * Volando a 200 metros
 *
 * Actualmente en vuelo: 5 objetos
 *
 * Por tipo de vuelo:
 * - Propulsión: 3 (Avión, Dron, Helicóptero)
 * - Aleteo: 1 (Águila)
 * - Planear: 1 (Parapente)
 *
 * Mayor altitud posible: Avión Boeing 737 (12000m)
 */

public class Ejercicio21_InterfaceVolador {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Volador

// TODO: Crear clases Avion, Pajaro, Dron, Helicoptero, Parapente

// TODO: Crear clase TorreDeControl
