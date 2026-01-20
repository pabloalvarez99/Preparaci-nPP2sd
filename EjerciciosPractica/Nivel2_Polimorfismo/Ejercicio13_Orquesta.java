package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 13: ORQUESTA DE INSTRUMENTOS
 * ============================================
 *
 * OBJETIVO: Practicar colecciones polimórficas con comportamientos variados.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Instrumento con:
 *    - Atributos: nombre, marca, precio
 *    - Método abstracto tocar(): String (retorna el sonido)
 *    - Método abstracto getTipo(): String (retorna "Cuerda", "Viento", "Percusión")
 *    - Método afinar(): imprime "Afinando [nombre]..."
 *
 * 2. Crear subclases:
 *
 *    Guitarra:
 *    - Atributo: numCuerdas
 *    - tocar(): "🎸 Rasgueo de guitarra: tran tran tran"
 *    - getTipo(): "Cuerda"
 *
 *    Piano:
 *    - Atributo: numTeclas
 *    - tocar(): "🎹 Melodía de piano: do re mi fa sol"
 *    - getTipo(): "Cuerda" (es de cuerdas percutidas)
 *
 *    Bateria:
 *    - Atributo: numPiezas
 *    - tocar(): "🥁 Ritmo de batería: pum pum tss"
 *    - getTipo(): "Percusión"
 *
 *    Trompeta:
 *    - Atributo: tipoValvulas
 *    - tocar(): "🎺 Sonido de trompeta: ta ta taaa"
 *    - getTipo(): "Viento"
 *
 *    Violin:
 *    - Atributo: tamaño (String: "1/4", "1/2", "3/4", "4/4")
 *    - tocar(): "🎻 Melodía de violín: ñiiii ñiiii"
 *    - getTipo(): "Cuerda"
 *
 * 3. Crear clase Orquesta con:
 *    - ArrayList<Instrumento> instrumentos
 *    - agregarInstrumento(Instrumento i)
 *    - tocarTodos(): hace que todos toquen
 *    - afinarTodos(): afina todos
 *    - contarPorTipo(): cuenta instrumentos por tipo
 *    - getValorTotal(): suma de precios
 *    - getInstrumentosPorTipo(String tipo): ArrayList filtrado
 *
 * 4. En el main:
 *    - Crear orquesta con al menos 7 instrumentos variados
 *    - Afinar todos
 *    - Hacer concierto (tocar todos)
 *    - Mostrar estadísticas
 *
 * SALIDA ESPERADA:
 * === AFINANDO ORQUESTA ===
 * Afinando Guitarra Fender...
 * Afinando Piano Yamaha...
 * (etc.)
 *
 * === CONCIERTO ===
 * 🎸 Rasgueo de guitarra: tran tran tran
 * 🎹 Melodía de piano: do re mi fa sol
 * 🥁 Ritmo de batería: pum pum tss
 * (etc.)
 *
 * === ESTADÍSTICAS ===
 * Total instrumentos: 7
 * Valor total: $15,500.00
 *
 * Por tipo:
 * - Cuerda: 4
 * - Viento: 1
 * - Percusión: 2
 */

public class Ejercicio13_Orquesta {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Instrumento

// TODO: Crear clases Guitarra, Piano, Bateria, Trompeta, Violin

// TODO: Crear clase Orquesta
