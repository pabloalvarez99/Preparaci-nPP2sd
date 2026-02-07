package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 67: INTERFACE REPARABLE
 * ============================================
 *
 * OBJETIVO: Interfaces como contrato y múltiples implementaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Reparable con:
 *    - double getCostoReparacion()
 *    - int getTiempoEstimadoHoras()
 *    - String getEstadoReparacion() // "Pendiente", "En curso", "Completado"
 *    - void iniciarReparacion()
 *    - void finalizarReparacion()
 *    - String getTipoEquipo()
 *
 * 2. Crear clases que implementan Reparable:
 *
 *    Celular: marca, modelo, falla (pantalla/batería/software)
 *    - Costo: pantalla 150, batería 50, software 30
 *    - Tiempo: 2, 1, 1 horas
 *
 *    Laptop: marca, año, falla (disco/ram/pantalla)
 *    - Costo: disco 80, ram 60, pantalla 200
 *    - Tiempo: 3, 2, 4 horas
 *
 *    Bicicleta: tipo (urbana/montaña), falla (frenos/ruedas/cambio)
 *    - Costo: frenos 25, ruedas 40, cambio 55
 *    - Tiempo: 1, 2, 2 horas
 *
 * 3. Crear clase Taller con:
 *    - ArrayList<Reparable> reparaciones
 *    - agregar(Reparable r)
 *    - iniciarTodas(): llama iniciarReparacion a cada uno
 *    - getCostoTotal(): suma de getCostoReparacion
 *    - getTiempoTotalHoras(): suma de getTiempoEstimadoHoras
 *    - getPorTipo(String tipo): filtra por getTipoEquipo
 *    - listarPendientes(): solo estado "Pendiente"
 *
 * 4. En el main:
 *    - Crear taller con 2 celulares, 1 laptop, 2 bicicletas
 *    - Iniciar todas las reparaciones
 *    - Mostrar costo y tiempo total
 *    - Listar por tipo "Celular"
 *
 * SALIDA ESPERADA:
 * === TALLER ===
 * Reparaciones en curso: 5
 * Costo total: $555.00
 * Tiempo total: 12 horas
 *
 * === CELULARES ===
 * Samsung Galaxy - Fallas: pantalla - $150.0 - 2h
 * iPhone 12 - Fallas: batería - $50.0 - 1h
 */

public class Ejercicio67_InterfaceReparable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Reparable

// TODO: Crear clases Celular, Laptop, Bicicleta

// TODO: Crear clase Taller
