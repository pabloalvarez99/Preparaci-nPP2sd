package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 220: BIBLIOTECA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Libros, préstamos, multas y reportes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Recurso con:
 *     - id, titulo, disponible
 *     - accept(RecursoVisitor v)
 *     - Método abstracto int getDiasPrestamo()
 *     - Método abstracto String getTipoRecurso()
 *
 * 1.2 Subclases: Libro, Revista, DVD
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 RecursoFactory: "tipo|id|titulo|disponible|extra"
 *
 * ========================================
 * PARTE 3: STRATEGY (Cálculo multa)
 * ========================================
 *
 * 3.1 Interface MultaStrategy: double calcular(int diasAtraso, Recurso r)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorRecursosDisponibles
 * 4.2 VisitorRecursosPorTipo
 * 4.3 VisitorPrestamosVencidos (simulado con fecha)
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaBiblioteca: cargar recursos, setMultaStrategy, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === BIBLIOTECA ===
 * Recursos: 200
 * Disponibles: 150
 * Por tipo: Libro 120 | Revista 50 | DVD 30
 */

public class Ejercicio220_Biblioteca {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Recurso + subclases, Factory, MultaStrategy, Visitor, SistemaBiblioteca
