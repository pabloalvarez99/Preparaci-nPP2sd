package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 138: PUBLICACIONES (RED SOCIAL)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de publicación con likes y comentarios.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Publicacion con:
 *    - id, autor, fecha, likes (int), comentarios (ArrayList<String>)
 *    - Método abstracto String getTipoPublicacion()
 *    - darLike(): likes++
 *    - agregarComentario(String c)
 *    - getCantidadComentarios(): comentarios.size()
 *
 * 2. Crear subclases:
 *    - Texto: contenido (String), getTipoPublicacion() "Texto"
 *    - Imagen: url, pieFoto, getTipoPublicacion() "Imagen"
 *    - Video: url, duracionSegundos, getTipoPublicacion() "Video"
 *    - Encuesta: opciones (ArrayList<String>), votos (int[]), getTipoPublicacion() "Encuesta"
 *
 * 3. Crear clase Muro con:
 *    - ArrayList<Publicacion> publicaciones
 *    - agregar(Publicacion p)
 *    - getTotalLikes(): suma likes
 *    - getPorTipo(String tipo): ArrayList
 *    - getPublicacionMasPopular(): mayor likes
 *    - getPublicacionesConComentarios(): getCantidadComentarios() > 0
 *
 * 4. En el main:
 *    - Crear muro con 2 texto, 1 imagen, 1 video
 *    - Dar likes y agregar comentarios
 *    - Mostrar total likes y más popular
 *
 * SALIDA ESPERADA:
 * === MURO ===
 * Publicaciones: 4
 * Total likes: 42
 * Más popular: Video "Tutorial Java" (15 likes)
 */

public class Ejercicio138_Publicacion {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Publicacion y subclases

// TODO: Crear clase Muro
