package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 61: CLASE LIBRO
 * ============================================
 *
 * OBJETIVO: Practicar encapsulación, validaciones y métodos de dominio.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Libro con los siguientes atributos PRIVADOS:
 *    - titulo (String)
 *    - autor (String)
 *    - isbn (String)
 *    - anioPublicacion (int)
 *    - numeroPaginas (int)
 *    - prestado (boolean)
 *
 * 2. Implementar:
 *    - Constructor con titulo, autor, isbn, anio, paginas
 *    - Validar en constructor: anio entre 1000 y 2025, paginas > 0
 *    - Getters y setters (setPrestado solo para prestado)
 *    - getDescripcionCorta(): "Título (Autor, Año)"
 *    - esAntiguo(): true si anio < 1950
 *    - prestar(): pone prestado = true, retorna false si ya estaba prestado
 *    - devolver(): pone prestado = false, retorna false si no estaba prestado
 *    - toString(): incluye todos los datos y estado de préstamo
 *
 * 3. En el main:
 *    - Crear 3 libros (uno antiguo, uno actual, uno prestado)
 *    - Mostrar descripción corta de cada uno
 *    - Prestar y devolver donde corresponda
 *    - Indicar cuáles son antiguos
 *
 * SALIDA ESPERADA:
 * Libro: Cien años de soledad (García Márquez, 1967)
 * ¿Antiguo? false
 * Estado: Disponible
 *
 * Libro: Don Quijote (Cervantes, 1605)
 * ¿Antiguo? true
 * Prestando... ✓ Prestado
 * Estado: Prestado
 */

public class Ejercicio61_Libro {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Libro
