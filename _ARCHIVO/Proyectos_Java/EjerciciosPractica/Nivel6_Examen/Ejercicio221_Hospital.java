package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 221: HOSPITAL (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Pacientes, turnos, especialidades y facturación.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Paciente con:
 *     - id, nombre, obraSocial, activo
 *     - accept(PacienteVisitor v)
 *     - Método abstracto double getCostoConsulta()
 *     - Método abstracto String getTipoPaciente()
 *
 * 1.2 Subclases: Particular, ObraSocial, Emergencia
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PacienteFactory: "tipo|id|nombre|obraSocial|activo|costo"
 *
 * ========================================
 * PARTE 3: STRATEGY (Descuento por antigüedad)
 * ========================================
 *
 * 3.1 Interface DescuentoPacienteStrategy: double aplicar(Paciente p, int anios)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosPorTipo
 * 4.2 VisitorPacientesActivos
 * 4.3 VisitorConteoPorObraSocial
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaHospital: cargar pacientes, setDescuento, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === HOSPITAL ===
 * Pacientes: 500
 * Ingresos: $X
 * Activos: 450
 * Por obra social: OSDE 200 | Swiss 150 | ...
 */

public class Ejercicio221_Hospital {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Paciente + subclases, Factory, DescuentoPacienteStrategy, Visitor, SistemaHospital
