package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 05: ESTUDIANTE CON NOTAS
 * ============================================
 *
 * OBJETIVO: Practicar manejo de arrays y cálculos sobre colecciones.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Estudiante con atributos PRIVADOS:
 *    - nombre (String)
 *    - matricula (String)
 *    - notas (double[]) - array de tamaño fijo 5
 *    - cantidadNotas (int) - cuántas notas se han registrado
 *
 * 2. Implementar:
 *    - Constructor con nombre y matrícula (array inicia vacío)
 *    - Getters
 *
 *    - agregarNota(double nota):
 *      * Agrega nota al array si hay espacio y nota está entre 0-10
 *      * Retorna true si se agregó, false si no
 *
 *    - calcularPromedio():
 *      * Retorna el promedio de las notas registradas
 *      * Si no hay notas, retorna 0
 *
 *    - getNotaMayor(): retorna la nota más alta
 *    - getNotaMenor(): retorna la nota más baja
 *
 *    - aprobo():
 *      * Retorna true si promedio >= 6.0
 *
 *    - getEstado():
 *      * "Excelente" si promedio >= 9
 *      * "Bueno" si promedio >= 7
 *      * "Regular" si promedio >= 6
 *      * "Reprobado" si promedio < 6
 *
 *    - toString(): muestra nombre, matrícula, notas y promedio
 *
 * 3. En el main:
 *    - Crear estudiante "Carlos" con matrícula "2024001"
 *    - Agregar notas: 8.5, 7.0, 9.5, 6.0, 8.0
 *    - Mostrar promedio, nota mayor, nota menor
 *    - Verificar si aprobó y mostrar estado
 *    - Crear estudiante "Ana" con notas: 5.0, 4.5, 5.5, 6.0, 5.0
 *    - Comparar ambos estudiantes
 *
 * SALIDA ESPERADA:
 * Estudiante: Carlos (2024001)
 * Notas: [8.5, 7.0, 9.5, 6.0, 8.0]
 * Promedio: 7.8
 * Nota mayor: 9.5 | Nota menor: 6.0
 * ¿Aprobó? true
 * Estado: Bueno
 *
 * Estudiante: Ana (2024002)
 * Notas: [5.0, 4.5, 5.5, 6.0, 5.0]
 * Promedio: 5.2
 * ¿Aprobó? false
 * Estado: Reprobado
 */

public class Ejercicio05_Estudiante {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Estudiante
