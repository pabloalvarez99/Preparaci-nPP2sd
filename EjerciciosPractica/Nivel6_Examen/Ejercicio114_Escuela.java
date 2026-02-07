package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 114: SISTEMA ESCUELA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Gestión de alumnos, cursos y calificaciones en una escuela.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Alumno con:
 *     - id, nombre, nivel (basico/medio/avanzado)
 *     - accept(AlumnoVisitor v)
 *     - Método abstracto double getMensualidad()
 *     - Método abstracto String getTipoAlumno()
 *
 * 1.2 Subclases:
 *     AlumnoRegular: mensualidad fija 80000
 *     AlumnoBecado: porcentajeBeca, getMensualidad() = base * (1 - beca/100)
 *     AlumnoAdulto: getMensualidad() 60000 (nocturno)
 *     AlumnoIntercambio: paisOrigen, getMensualidad() 100000
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 AlumnoFactory:
 *     Formato: "tipo|id|nombre|nivel|extras"
 *     tipo: REGULAR, BECADO, ADULTO, INTERCAMBIO
 *
 * ========================================
 * PARTE 3: STRATEGY (PAGO)
 * ========================================
 *
 * 3.1 Interface FormaPagoEscuelaStrategy:
 *     - double getMontoFinal(double mensualidad)
 *     - String getNombre()
 *
 * 3.2 Contado (1.0), Cuotas2 (0.52), Cuotas3 (0.35)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosMensuales: suma getMensualidad()
 * 4.2 VisitorConteoPorTipo: Regular, Becado, Adulto, Intercambio
 * 4.3 VisitorAlumnosPorNivel: agrupa por nivel
 * 4.4 VisitorAlumnoMayorMensualidad
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaEscuela: cargar alumnos, setFormaPago, ejecutarVisitor.
 * App: ingresos mensuales, conteos, alumno mayor mensualidad.
 *
 * SALIDA ESPERADA:
 * === ESCUELA ===
 * Alumnos: 120
 * Ingresos mensuales: $8,450,000
 * Por tipo: Regular 80 | Becado 25 | Adulto 10 | Intercambio 5
 * Por nivel: Básico 40 | Medio 50 | Avanzado 30
 * Mayor mensualidad: Alumno Intercambio - $100,000
 */

public class Ejercicio114_Escuela {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Alumno + subclases
// TODO: AlumnoFactory
// TODO: FormaPagoEscuelaStrategy + implementaciones
// TODO: AlumnoVisitor + visitors
// TODO: SistemaEscuela y App
