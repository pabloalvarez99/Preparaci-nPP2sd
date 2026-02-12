package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 245: TRANSFORMADORES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes transformaciones sobre listas de strings.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Transformador con:
 *    - String transformar(String entrada)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - MayusculasTransformador
 *    - MinusculasTransformador
 *    - InvertirTransformador
 *    - PrimeraMayusculaTransformador: solo primera letra mayúscula
 *
 * 3. Crear clase Pipeline con:
 *    - ArrayList<Transformador> transformadores
 *    - agregar(Transformador t)
 *    - aplicar(String entrada): aplicar en orden
 *
 * 4. En el main:
 *    - "hola" -> Mayúsculas -> PrimeraMayúscula (solo una) -> "Hola"
 *
 * SALIDA ESPERADA:
 * Original: hola
 * Tras pipeline: HOLA (o según orden definido)
 */

public class Ejercicio245_Transformador {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Transformador e implementaciones

// TODO: Crear clase Pipeline
