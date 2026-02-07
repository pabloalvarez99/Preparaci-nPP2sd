package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 139: INTERFACE RENDERIZABLE
 * ============================================
 *
 * OBJETIVO: Interface para elementos que se pueden "renderizar" a texto/HTML.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Renderizable con:
 *    - String renderizarTexto()
 *    - String renderizarHTML()
 *    - int getNivelAnidacion()
 *
 * 2. Crear clases que implementan Renderizable:
 *    - Parrafo: texto, renderizarTexto() = texto, renderizarHTML() = "<p>texto</p>"
 *    - Titulo: texto, nivel (1-6), renderizarHTML() = "<hN>texto</hN>"
 *    - Lista: items (ArrayList<String>), renderizarHTML() = "<ul><li>...</li></ul>"
 *    - Tabla: filas (ArrayList<String[]>), renderizarHTML() = "<table>..."
 *    - Imagen: src, alt, renderizarHTML() = "<img src=... alt=...>"
 *
 * 3. Crear clase Documento con:
 *    - ArrayList<Renderizable> elementos
 *    - agregar(Renderizable r)
 *    - renderizarCompletoTexto(): concatena renderizarTexto() con saltos de línea
 *    - renderizarCompletoHTML(): envuelve en "<html><body>...</body></html>"
 *    - getCantidadElementos(): elementos.size()
 *
 * 4. En el main:
 *    - Crear documento con título, párrafo, lista
 *    - Mostrar HTML generado
 *
 * SALIDA ESPERADA:
 * <html><body>
 * <h1>Título</h1>
 * <p>Contenido...</p>
 * <ul><li>Item 1</li></ul>
 * </body></html>
 */

public class Ejercicio139_InterfaceRenderizable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Renderizable e implementaciones

// TODO: Crear clase Documento
