package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 240: CLÍNICA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Pacientes, turnos, especialidades y cobros.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Turno con:
 *     - id, paciente, medico, especialidad, costoBase
 *     - accept(TurnoVisitor v)
 *     - Método abstracto double getCostoFinal()
 *     - Método abstracto String getTipoTurno()
 *
 * 1.2 Subclases: Consulta, Laboratorio, Imagen, Urgencia
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 TurnoFactory: "tipo|id|paciente|medico|especialidad|costo"
 *
 * ========================================
 * PARTE 3: STRATEGY (Bonificación por fidelidad)
 * ========================================
 *
 * 3.1 Interface BonificacionStrategy: double aplicar(Turno t)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosPorEspecialidad
 * 4.2 VisitorTurnosPorTipo
 * 4.3 VisitorTotalRecaudado
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaClinica: cargar turnos, setBonificacion, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === CLÍNICA ===
 * Turnos: 200
 * Recaudado: $X
 * Por especialidad: General 80 | Lab 50 | Imagen 40 | Urgencia 30
 */

public class Ejercicio240_Clinica {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Turno + subclases, Factory, BonificacionStrategy, Visitor, SistemaClinica
