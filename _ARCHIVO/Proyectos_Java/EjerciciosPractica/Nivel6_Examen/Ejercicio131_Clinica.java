package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 131: CLÍNICA MÉDICA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Pacientes, consultas, especialidades y cobros.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Paciente con:
 *     - id, nombre, prevision (Fonasa/Isapre), edad
 *     - accept(PacienteVisitor v)
 *     - Método abstracto double getCostoConsultaBase()
 *     - Método abstracto String getTipoPaciente()
 *
 * 1.2 Subclases:
 *     PacienteFonasa: tramo (A/B/C/D), getCostoConsultaBase() según tramo
 *     PacienteIsapre: plan, getCostoConsultaBase() según plan
 *     PacienteParticular: getCostoConsultaBase() valor completo
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PacienteFactory:
 *     Formato: "tipo|id|nombre|prevision|edad|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (BONO)
 * ========================================
 *
 * 3.1 Interface BonoConsultaStrategy:
 *     - double aplicar(double costoBase, Paciente p)
 *     - String getNombre()
 *
 * 3.2 SinBono, BonoTerceraEdad (20%), BonoConvenio (15%)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosConsultas: suma getCostoConsultaBase()
 * 4.2 VisitorConteoPorTipo: Fonasa, Isapre, Particular
 * 4.3 VisitorPacientesPorEdad: agrupa menores/adultos/mayores
 * 4.4 VisitorPacienteMayorCosto
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaClinica: cargar pacientes, setBono, ejecutarVisitor.
 * App: ingresos, conteos, paciente mayor costo.
 *
 * SALIDA ESPERADA:
 * === CLÍNICA ===
 * Pacientes: 50
 * Ingresos consultas: $2,850,000
 * Por tipo: Fonasa 30 | Isapre 15 | Particular 5
 */

public class Ejercicio131_Clinica {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Paciente + subclases
// TODO: PacienteFactory
// TODO: BonoConsultaStrategy + implementaciones
// TODO: PacienteVisitor + visitors
// TODO: SistemaClinica y App
