package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 195: COMANDO FACTORY (CLI)
 * ============================================
 *
 * OBJETIVO: Factory que crea comandos ejecutables desde string.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Comando con:
 *    - void ejecutar()
 *    - String getNombre()
 *    - String getDescripcion()
 *
 * 2. Crear clases que implementan Comando:
 *    - ComandoAyuda: imprime lista de comandos
 *    - ComandoSalir: pone flag salir = true
 *    - ComandoListar: imprime elementos (recibe lista en constructor)
 *    - ComandoSumar: recibe dos números, imprime suma
 *    - ComandoEcho: imprime el texto recibido
 *
 * 3. Crear ComandoFactory:
 *    public static Comando crear(String linea)
 *    Formato: "nombre arg1 arg2 ..."
 *    nombre: ayuda, salir, listar, sumar, echo
 *
 * 4. Crear clase Intérprete con:
 *    - ejecutarLinea(String linea): crear comando y ejecutar()
 *    - ejecutarLineas(String[] lineas)
 *
 * 5. En el main:
 *    - ejecutar "echo Hola"
 *    - ejecutar "sumar 5 3"
 *
 * SALIDA ESPERADA:
 * > echo Hola
 * Hola
 * > sumar 5 3
 * 8
 */

public class Ejercicio195_ComandoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Comando e implementaciones

// TODO: Crear ComandoFactory e Intérprete
