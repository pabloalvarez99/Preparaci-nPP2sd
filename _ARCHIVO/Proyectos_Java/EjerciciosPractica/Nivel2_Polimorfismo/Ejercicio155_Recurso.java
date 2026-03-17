package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 155: RECURSOS (POLIMORFISMO - PROYECTO)
 * ============================================
 *
 * OBJETIVO: Humanos, equipos y materiales con costo y disponibilidad.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Recurso con:
 *    - String getNombre()
 *    - double getCostoHora()
 *    - boolean estaDisponible()
 *    - String getTipoRecurso()
 *
 * 2. Crear implementaciones:
 *    - RecursoHumano: rol, tarifaHora, disponible
 *    - RecursoEquipo: tipo (laptop/vehículo), costoHoraAlquiler
 *    - RecursoMaterial: unidad (kg/metro), costoPorUnidad, cantidadUsada
 *
 * 3. Crear clase Proyecto con:
 *    - ArrayList<Recurso> recursos
 *    - asignar(Recurso r)
 *    - getCostoEstimado(int horasProyecto): suma getCostoHora()*horas (para humanos/equipo) y materiales
 *    - getRecursosDisponibles(): estaDisponible() true
 *    - getPorTipo(String tipo): ArrayList
 *
 * 4. En el main:
 *    - Proyecto con 2 humanos, 1 equipo, 2 materiales
 *    - Costo estimado 40 horas
 *
 * SALIDA ESPERADA:
 * === PROYECTO ===
 * Recursos: 5
 * Costo estimado (40h): $1,250,000
 * Disponibles: 4
 */

public class Ejercicio155_Recurso {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Recurso e implementaciones

// TODO: Crear clase Proyecto
