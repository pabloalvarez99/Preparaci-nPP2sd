package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 228: FILTROS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes filtros sobre listas de enteros.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Filtro con:
 *    - ArrayList<Integer> filtrar(ArrayList<Integer> lista)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - FiltroPares: solo números pares
 *    - FiltroMayoresQue: solo > N (N en constructor)
 *    - FiltroRango: solo entre min y max (constructor)
 *    - FiltroUnicos: sin repetidos (orden no obligatorio)
 *
 * 3. Crear clase PipelineFiltros con:
 *    - ArrayList<Filtro> filtros
 *    - agregarFiltro(Filtro f)
 *    - aplicar(ArrayList<Integer> lista): aplicar filtros en orden
 *
 * 4. En el main:
 *    - Lista 1,2,3,4,5,4,3 -> pares -> mayores que 2 -> [4, 4]
 *
 * SALIDA ESPERADA:
 * Original: [1, 2, 3, 4, 5, 4, 3]
 * Tras filtros: [4, 4]
 */

public class Ejercicio228_Filtro {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Filtro e implementaciones

// TODO: Crear clase PipelineFiltros
