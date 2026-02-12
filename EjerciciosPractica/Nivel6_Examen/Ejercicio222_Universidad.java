package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 222: UNIVERSIDAD (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Alumnos, materias, inscripciones y aranceles.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Alumno con:
 *     - id, nombre, carrera, activo, arancelBase
 *     - accept(AlumnoVisitor v)
 *     - Método abstracto double getArancel()
 *     - Método abstracto String getTipoAlumno()
 *
 * 1.2 Subclases: Regular, Becado, Posgrado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 AlumnoFactory: "tipo|id|nombre|carrera|activo|arancelBase"
 *
 * ========================================
 * PARTE 3: STRATEGY (Beca/descuento)
 * ========================================
 *
 * 3.1 Interface BecaStrategy: double aplicar(Alumno a)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosTotales
 * 4.2 VisitorAlumnosActivosPorCarrera
 * 4.3 VisitorConteoPorTipo
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaUniversidad: cargar alumnos, setBecaStrategy, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === UNIVERSIDAD ===
 * Alumnos: 5000
 * Ingresos aranceles: $X
 * Activos: 4500
 * Por tipo: Regular 4000 | Becado 500 | Posgrado 500
 */

public class Ejercicio222_Universidad {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Alumno + subclases, Factory, BecaStrategy, Visitor, SistemaUniversidad
