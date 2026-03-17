package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 111: VISITOR DE RECURSOS (BIBLIOTECA DIGITAL)
 * ============================================
 *
 * OBJETIVO: Visitor para recursos digitales (libros, videos, cursos).
 *
 * INSTRUCCIONES:
 * 1. Crear interface RecursoVisitor con:
 *    - void visit(LibroDigital l)
 *    - void visit(VideoCurso v)
 *    - void visit(Podcast p)
 *    - void visit(Articulo a)
 *
 * 2. Crear clase abstracta Recurso con:
 *    - id, titulo, autor, duracionMinutos (0 si no aplica)
 *    - accept(RecursoVisitor v)
 *    - Método abstracto String getTipoRecurso()
 *    - Método abstracto double getPrecio()
 *
 * 3. Crear subclases:
 *    - LibroDigital: paginas, getPrecio() 5000, getTipoRecurso() "Libro"
 *    - VideoCurso: duracionMinutos, getPrecio() 10000, getTipoRecurso() "Video"
 *    - Podcast: episodios, getPrecio() 0 (gratis), getTipoRecurso() "Podcast"
 *    - Articulo: revista, getPrecio() 2000, getTipoRecurso() "Artículo"
 *
 * 4. Crear VisitorDuracionTotal:
 *    - Suma duracionMinutos (solo recursos con duración)
 *
 * 5. Crear VisitorValorTotal:
 *    - Suma getPrecio()
 *
 * 6. Crear VisitorConteoPorTipo:
 *    - Libro, Video, Podcast, Artículo
 *
 * 7. Crear VisitorRecursoMasLargo:
 *    - El de mayor duracionMinutos
 *
 * 8. Crear VisitorRecursosGratis:
 *    - getRecursosGratis(): ArrayList (precio 0)
 *
 * 9. En el main:
 *    - Lista con 2 libros, 1 video, 2 podcasts, 1 artículo
 *    - Aplicar visitors
 *
 * SALIDA ESPERADA:
 * === BIBLIOTECA DIGITAL ===
 * Duración total: 320 min
 * Valor total: $22,000
 * Gratis: 2 (Podcast x2)
 * Por tipo: Libro 2 | Video 1 | Podcast 2 | Artículo 1
 * Recurso más largo: VideoCurso "Java Avanzado" (120 min)
 */

public class Ejercicio111_RecursoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface RecursoVisitor y clase abstracta Recurso + subclases

// TODO: Crear VisitorDuracionTotal, VisitorValorTotal, VisitorConteoPorTipo, VisitorRecursoMasLargo, VisitorRecursosGratis
