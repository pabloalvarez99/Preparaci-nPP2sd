package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 102: EVENTOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de evento con capacidad y costo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Evento con:
 *    - String getNombre()
 *    - String getFecha()
 *    - int getCapacidadMaxima()
 *    - double getCostoOrganizacion()
 *    - String getTipoEvento()
 *    - double getPrecioEntradaSugerido()
 *
 * 2. Crear implementaciones:
 *    - Conferencia: tema, expositores, costo alto, precio entrada medio
 *    - Fiesta: tipo (cumpleaños/corporativa), precio variable
 *    - Deportivo: deporte, numeroParticipantes, costo según participantes
 *    - Cultural: tipo (teatro/música), aforo, precio entrada
 *    - Webinar: plataforma, capacidad ilimitada (simular 10000), costo bajo
 *
 * 3. Crear clase Calendario con:
 *    - ArrayList<Evento> eventos
 *    - agregar(Evento e)
 *    - getEventosPorFecha(String fecha): ArrayList
 *    - getPorTipo(String tipo): ArrayList
 *    - getCostoTotalOrganizacion(): suma getCostoOrganizacion()
 *    - getIngresosPotenciales(): suma capacidad * precioEntradaSugerido
 *    - getEventoMayorCapacidad(): el de mayor getCapacidadMaxima()
 *    - listarProximos(String fechaHoy): eventos con fecha >= fechaHoy
 *
 * 4. En el main:
 *    - Crear calendario con 1 conferencia, 1 fiesta, 1 deportivo, 1 webinar
 *    - Mostrar costo total e ingresos potenciales
 *    - Evento mayor capacidad
 *
 * SALIDA ESPERADA:
 * === CALENDARIO ===
 * Eventos: 4
 * Costo organización: $850,000
 * Ingresos potenciales: $1,200,000
 * Mayor capacidad: Webinar "Java 21" (10,000 personas)
 */

public class Ejercicio102_Evento {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Evento e implementaciones

// TODO: Crear clase Calendario
