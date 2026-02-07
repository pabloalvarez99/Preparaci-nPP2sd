package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 140: CURSO FACTORY
 * ============================================
 *
 * OBJETIVO: Factory que crea cursos desde línea (presencial/online/híbrido).
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Curso con:
 *    - id, nombre, duracionHoras, precio
 *    - Método abstracto String getModalidad()
 *    - Método abstracto double getCostoFinal()
 *
 * 2. Crear subclases:
 *    - CursoPresencial: sala, getModalidad() "Presencial", getCostoFinal() = precio
 *    - CursoOnline: plataforma, getModalidad() "Online", getCostoFinal() = precio * 0.9
 *    - CursoHibrido: sesionesPresenciales, getModalidad() "Híbrido", getCostoFinal() = precio * 0.95
 *
 * 3. Crear CursoFactory:
 *    public static Curso crearDesdeLinea(String linea)
 *    Formato: "modalidad|id|nombre|duracion|precio|extras"
 *    modalidad: PRESENCIAL, ONLINE, HIBRIDO
 *
 * 4. Crear clase CatalogoCursos con:
 *    - ArrayList<Curso> cursos
 *    - cargarDesdeLineas(String[])
 *    - getPorModalidad(String m): ArrayList
 *    - getPrecioTotalCatalogo(): suma getCostoFinal()
 *    - getCursoMasCaro(): mayor getCostoFinal()
 *
 * 5. En el main:
 *    - Cargar 5-6 cursos desde líneas
 *
 * SALIDA ESPERADA:
 * === CATÁLOGO ===
 * Cursos: 6
 * Precio total: $450,000
 * Por modalidad: Presencial 2 | Online 3 | Híbrido 1
 */

public class Ejercicio140_CursoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Curso y subclases

// TODO: Crear CursoFactory y CatalogoCursos
