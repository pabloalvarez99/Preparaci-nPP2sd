package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 24: INTERFACE ORDENABLE
 * ============================================
 *
 * OBJETIVO: Implementar ordenamiento personalizado con interfaces.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Ordenable con:
 *    - int compararCon(Ordenable otro)
 *      * Retorna -1 si this < otro
 *      * Retorna 0 si this == otro
 *      * Retorna 1 si this > otro
 *    - String getCriterioOrden() // "precio", "nombre", "fecha", etc.
 *
 * 2. Crear clase Libro implementa Ordenable:
 *    - Atributos: isbn, titulo, autor, anioPublicacion, precio
 *    - Por defecto ordena por título (alfabéticamente)
 *    - Atributo estático criterioActual (puede cambiar)
 *    - compararCon(): compara según criterioActual
 *      * "titulo": comparación alfabética
 *      * "precio": comparación numérica
 *      * "anio": comparación por año
 *      * "autor": comparación por autor
 *
 * 3. Crear clase Pelicula implementa Ordenable:
 *    - Atributos: id, titulo, director, duracionMinutos, calificacion, anio
 *    - Criterios: "titulo", "duracion", "calificacion", "anio"
 *
 * 4. Crear clase Cancion implementa Ordenable:
 *    - Atributos: id, titulo, artista, album, duracionSegundos, reproducciones
 *    - Criterios: "titulo", "artista", "duracion", "popularidad"
 *
 * 5. Crear clase Ordenador con métodos ESTÁTICOS:
 *    - ordenar(ArrayList<Ordenable> lista): ordena usando burbuja
 *    - ordenarDescendente(ArrayList<Ordenable> lista): orden inverso
 *    - imprimirOrdenado(ArrayList<Ordenable> lista)
 *
 * 6. En el main:
 *    - Crear lista de 5 libros
 *    - Ordenar por título, mostrar
 *    - Cambiar criterio a precio, ordenar, mostrar
 *    - Cambiar criterio a año, ordenar, mostrar
 *    - Repetir con películas y canciones
 *
 * SALIDA ESPERADA:
 * === LIBROS ===
 *
 * Ordenados por TÍTULO:
 * 1. Cien años de soledad - García Márquez - $25.00
 * 2. Don Quijote - Cervantes - $30.00
 * 3. El principito - Saint-Exupéry - $15.00
 * ...
 *
 * Ordenados por PRECIO:
 * 1. El principito - $15.00
 * 2. Cien años de soledad - $25.00
 * 3. Don Quijote - $30.00
 * ...
 *
 * Ordenados por AÑO (descendente):
 * 1. Harry Potter (1997)
 * 2. Cien años de soledad (1967)
 * 3. El principito (1943)
 * ...
 *
 * === PELÍCULAS ===
 * (similar para películas por diferentes criterios)
 *
 * === CANCIONES ===
 * (similar para canciones)
 */

public class Ejercicio24_InterfaceOrdenable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Ordenable

// TODO: Crear clase Libro implements Ordenable

// TODO: Crear clase Pelicula implements Ordenable

// TODO: Crear clase Cancion implements Ordenable

// TODO: Crear clase Ordenador con métodos estáticos
