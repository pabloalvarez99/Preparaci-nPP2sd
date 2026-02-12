package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 227: COMANDOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes comandos ejecutables (sin Factory, solo polimorfismo).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Comando con:
 *    - void ejecutar(String[] argumentos)
 *    - String getNombre()
 *    - String getAyuda()
 *
 * 2. Crear implementaciones:
 *    - ComandoEcho: imprime argumentos unidos
 *    - ComandoSuma: suma los argumentos numéricos
 *    - ComandoListar: imprime "Listando N elementos"
 *    - ComandoSalir: imprime "Saliendo..." (no termina realmente)
 *
 * 3. Crear clase Intérprete con:
 *    - ArrayList<Comando> comandos
 *    - registrar(Comando c)
 *    - ejecutar(String linea): split por espacios, primera palabra = comando
 *    - getComandosDisponibles(): nombres
 *
 * 4. En el main:
 *    - Registrar echo y suma, ejecutar "echo Hola" y "suma 1 2 3"
 *
 * SALIDA ESPERADA:
 * echo Hola -> Hola
 * suma 1 2 3 -> 6
 */

public class Ejercicio227_Comando {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Comando e implementaciones

// TODO: Crear clase Intérprete
