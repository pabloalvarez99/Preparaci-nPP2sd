package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 161: STRATEGY DE COMPARACIÓN
 * ============================================
 *
 * OBJETIVO: Strategy para comparar objetos (ej. Persona) por distintos criterios.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Persona con: nombre, edad, salario.
 *
 * 2. Crear interface ComparacionPersonaStrategy (o Comparator-like):
 *    - int comparar(Persona a, Persona b)
 *
 * 3. Crear implementaciones:
 *    - CompararPorNombre: alfabético
 *    - CompararPorEdad: menor a mayor
 *    - CompararPorSalario: mayor a menor
 *    - CompararPorEdadYNombre: primero edad, luego nombre
 *
 * 4. Crear clase ListaPersonas (Contexto):
 *    - ArrayList<Persona> personas
 *    - ComparacionPersonaStrategy estrategia
 *    - ordenar(): ordena la lista según estrategia (usar estrategia.comparar)
 *    - listar(): imprime en orden
 *
 * 5. En el main:
 *    - 4 personas, ordenar por nombre y por salario
 *
 * SALIDA ESPERADA:
 * Por nombre: Ana, Juan, María, Pedro
 * Por salario: Pedro, María, Juan, Ana
 */

public class Ejercicio161_ComparacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Persona e interface ComparacionPersonaStrategy

// TODO: Crear implementaciones y ListaPersonas (Contexto)
