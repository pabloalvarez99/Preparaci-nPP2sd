/*
 * ========================================
 * EJERCICIO 5: if/else y Operador Ternario
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Practicar estructuras condicionales if/else y el operador ternario.
 *
 * INSTRUCCIONES:
 * 1. Declara una variable int nota = 55
 * 2. Usa if/else if/else para clasificar la nota
 * 3. Usa el operador ternario para determinar si aprueba (>= 50)
 *
 * SALIDA ESPERADA:
 * Nota: 55
 * Clasificacion: Suficiente
 * Aprueba: Si
 */

public class Ejercicio05_solucion {
    public static void main(String[] args) {
        int nota = 55;
        String clasificacion;

        // if/else if/else para clasificar
        if (nota >= 90) {
            clasificacion = "Excelente";
        } else if (nota >= 70) {
            clasificacion = "Bueno";
        } else if (nota >= 50) {
            clasificacion = "Suficiente";
        } else {
            clasificacion = "Reprobado";
        }

        // Operador ternario para saber si aprueba
        String aprueba = (nota >= 50) ? "Si" : "No";

        // Imprimir resultados
        System.out.println("Nota: " + nota);
        System.out.println("Clasificacion: " + clasificacion);
        System.out.println("Aprueba: " + aprueba);
    }
}

/*
 * NOTAS:
 * - El orden de los if importa: empieza por el mas alto (90) y baja
 * - El operador ternario es: condicion ? valorSiTrue : valorSiFalse
 * - Es equivalente a un if/else corto para asignar un valor
 * - No abuses del ternario: para logica compleja usa if/else
 */
