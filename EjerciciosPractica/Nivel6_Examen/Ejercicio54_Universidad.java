package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 54: SISTEMA UNIVERSITARIO
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Universidad con estudiantes, profesores, cursos y calificaciones.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Persona (abstracta):
 * - id, nombre, email
 *
 * Estudiante extends Persona:
 * - matricula, carrera, semestre, promedio
 * - ArrayList<Inscripcion> inscripciones
 * - getTipo(): abstracto
 *
 * Subclases Estudiante:
 * - EstudianteRegular: creditosAprobados
 * - EstudianteBecado: tipoBeca, porcentajeBeca
 * - EstudianteIntercambio: universidadOrigen, paisOrigen
 *
 * Profesor extends Persona:
 * - numEmpleado, departamento, tipo ("titular", "adjunto", "visitante")
 * - ArrayList<Curso> cursosImpartidos
 *
 * Curso:
 * - codigo, nombre, creditos, profesor
 * - ArrayList<Estudiante> inscritos
 * - horario, salon
 *
 * Inscripcion:
 * - estudiante, curso, calificacion, estado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * Cargar desde archivos CSV:
 * - estudiantes.csv
 * - profesores.csv
 * - cursos.csv
 *
 * ========================================
 * PARTE 3: STRATEGY (CALIFICACIÓN)
 * ========================================
 *
 * Interface CalificacionStrategy:
 * - calcularFinal(double parcial1, parcial2, parcial3, proyecto, examen): double
 * - getDescripcion(): String
 *
 * Implementaciones:
 * - CalificacionTradicional: promedio simple
 * - CalificacionPonderada: pesos diferentes (20%, 20%, 20%, 15%, 25%)
 * - CalificacionProyecto: proyecto vale 40%
 * - CalificacionContinua: elimina peor nota, promedia resto
 *
 * ========================================
 * PARTE 4: STRATEGY (INSCRIPCIÓN)
 * ========================================
 *
 * Interface InscripcionStrategy:
 * - puedeInscribir(Estudiante e, Curso c): boolean
 * - getPrioridad(Estudiante e): int
 *
 * - InscripcionNormal: sin restricciones
 * - InscripcionPorPromedio: mínimo 7.0
 * - InscripcionPorCreditos: requiere prerrequisitos
 * - InscripcionPrioritaria: becados primero
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorRendimientoAcademico:
 * - Promedio por carrera
 * - Mejor/peor estudiante
 * - Distribución de calificaciones
 *
 * VisitorCargaDocente:
 * - Cursos por profesor
 * - Estudiantes por profesor
 * - Horas clase semanales
 *
 * VisitorEstadisticasCarrera:
 * - Estudiantes por carrera
 * - Tasa de aprobación
 * - Deserción
 *
 * VisitorBecas:
 * - Monto total becas
 * - Estudiantes por tipo beca
 * - Rendimiento de becados vs regulares
 */

public class Ejercicio54_Universidad {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === UNIVERSIDAD ===
         *
         * Estudiantes: 500
         * - Regulares: 350
         * - Becados: 100
         * - Intercambio: 50
         *
         * Profesores: 40
         * Cursos: 80
         *
         * Promedio general: 7.8
         * Tasa de aprobación: 85%
         */
    }
}
