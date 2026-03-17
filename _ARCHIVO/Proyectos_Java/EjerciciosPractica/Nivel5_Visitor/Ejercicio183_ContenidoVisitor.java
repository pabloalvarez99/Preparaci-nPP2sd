package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 183: VISITOR DE CONTENIDO (CMS)
 * ============================================
 *
 * OBJETIVO: Visitor para contenido web por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ContenidoVisitor con:
 *    - void visit(Pagina p)
 *    - void visit(Post p)
 *    - void visit(Media m)
 *
 * 2. Crear clase abstracta Contenido con:
 *    - id, titulo, publicado (boolean), fechaPublicacion
 *    - accept(ContenidoVisitor v)
 *    - Método abstracto int getPalabras()
 *    - Método abstracto String getTipoContenido()
 *
 * 3. Crear subclases:
 *    - Pagina: getPalabras() según cuerpo, getTipoContenido() "Página"
 *    - Post: getPalabras(), getTipoContenido() "Post"
 *    - Media: tipo (imagen/video), getPalabras() 0
 *
 * 4. Crear VisitorPalabrasTotales: suma getPalabras()
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorSoloPublicados: filtrar publicado true
 * 7. Crear VisitorContenidoMasLargo: mayor getPalabras()
 *
 * 8. En el main:
 *    - Lista con 2 páginas, 3 posts, 2 media
 *
 * SALIDA ESPERADA:
 * === CMS ===
 * Palabras totales: 2,450
 * Publicados: 5
 * Por tipo: Página 2 | Post 3 | Media 2
 * Más largo: Página "Inicio" (1,200 palabras)
 */

public class Ejercicio183_ContenidoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ContenidoVisitor y clase abstracta Contenido + subclases

// TODO: Crear visitors palabras totales, conteo, publicados, más largo
