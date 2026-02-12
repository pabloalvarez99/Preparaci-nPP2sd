package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 258: ESCUELA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Alumnos, cursos, matrícula y becas.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Alumno con:
 *     - id, nombre, curso, matriculaBase
 *     - accept(AlumnoVisitor v)
 *     - Método abstracto double getMatriculaFinal()
 *     - Método abstracto String getNivel()
 *
 * 1.2 Subclases: Inicial, Primaria, Secundaria, Bachillerato
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 AlumnoFactory: "tipo|id|nombre|curso|matriculaBase"
 *
 * ========================================
 * PARTE 3: STRATEGY (Beca por rendimiento)
 * ========================================
 *
 * 3.1 Interface BecaStrategy: double aplicar(Alumno a)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosMatricula
 * 4.2 VisitorAlumnosPorCurso
 * 4.3 VisitorConteoPorNivel
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaEscuela: cargar alumnos, setBeca, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === ESCUELA ===
 * Alumnos: 800
 * Ingresos matrícula: $X
 * Por nivel: Inicial 200 | Primaria 300 | Secundaria 200 | Bachillerato 100
 */

public class Ejercicio258_Escuela {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Alumno + subclases, Factory, BecaStrategy, Visitor, SistemaEscuela
