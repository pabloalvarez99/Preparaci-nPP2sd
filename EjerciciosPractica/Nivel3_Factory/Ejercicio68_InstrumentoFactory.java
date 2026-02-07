package Nivel3_Factory;

/**
 * ============================================
 * EJERCICIO 68: INSTRUMENTO FACTORY
 * ============================================
 *
 * OBJETIVO: Patrón Factory para crear objetos según código/tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Instrumento con:
 *    - String getNombre()
 *    - String getFamilia() // "Cuerda", "Viento", "Percusión", "Teclado"
 *    - void tocar()
 *    - String getSonido()
 *
 * 2. Crear clases que implementan Instrumento:
 *    - Guitarra: cuerdas (6), tocar() imprime "Rasgueando..."
 *    - Piano: teclas (88), tocar() imprime "Tocando teclas..."
 *    - Flauta: material, tocar() imprime "Soplando..."
 *    - Bateria: tambores, tocar() imprime "Golpeando..."
 *    - Violin: tocar() imprime "Frotando arco..."
 *
 * 3. Crear InstrumentoFactory con método estático:
 *
 *    public static Instrumento crear(String codigo, String nombre, String... extras)
 *
 *    Códigos: "GTR" -> Guitarra, "PNO" -> Piano, "FLT" -> Flauta,
 *             "BAT" -> Bateria, "VLN" -> Violin
 *    extras: parámetros adicionales según instrumento (número de cuerdas, etc.)
 *
 * 4. En el main:
 *    - Crear instrumentos usando la factory con códigos
 *    - Crear array de códigos y nombres, loop para instanciar
 *    - Llamar tocar() en cada uno
 *    - Agrupar por familia y mostrar conteo
 *
 * SALIDA ESPERADA:
 * === CREANDO INSTRUMENTOS ===
 * Creando GTR -> Guitarra Clásica (Cuerda)
 * Rasgueando... Sonido: ¡Strum!
 *
 * Creando PNO -> Yamaha C3 (Teclado)
 * Tocando teclas... Sonido: ¡Plink!
 *
 * === POR FAMILIA ===
 * Cuerda: 2
 * Teclado: 1
 * Viento: 1
 * Percusión: 1
 */

public class Ejercicio68_InstrumentoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Instrumento e implementaciones

// TODO: Crear InstrumentoFactory
