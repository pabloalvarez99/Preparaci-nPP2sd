package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 71: STRATEGY DE TRADUCCIÓN
 * ============================================
 *
 * OBJETIVO: Strategy para distintos idiomas/formato de salida.
 *
 * INSTRUCCIONES:
 * 1. Crear interface TraduccionStrategy con:
 *    - String traducir(String texto)
 *    - String getIdiomaDestino()
 *    - String saludar()
 *    - String despedir()
 *
 * 2. Crear implementaciones (traducción simulada con mapas o condicionales):
 *
 *    EspanolStrategy:
 *    - traducir: devuelve igual (o mapa español -> español)
 *    - getIdiomaDestino(): "Español"
 *    - saludar(): "Hola"
 *    - despedir(): "Adiós"
 *
 *    InglesStrategy:
 *    - Palabras clave: Hola->Hello, Adiós->Goodbye, Gracias->Thank you, Sí->Yes, No->No
 *    - Para otras: "[EN] texto"
 *    - getIdiomaDestino(): "Inglés"
 *
 *    FrancesStrategy:
 *    - Hola->Bonjour, Adiós->Au revoir, Gracias->Merci
 *    - getIdiomaDestino(): "Francés"
 *
 *    FormalStrategy (español formal):
 *    - Hola->Buenos días/tardes, Gracias->Le agradezco
 *    - getIdiomaDestino(): "Español formal"
 *
 * 3. Crear clase Traductor (Contexto):
 *    - TraduccionStrategy estrategia
 *    - setIdioma(TraduccionStrategy e)
 *    - traducir(String texto)
 *    - saludar() / despedir() delegando
 *
 * 4. En el main:
 *    - Crear Traductor
 *    - Probar con español, inglés, francés
 *    - Mostrar saludo y despedida en cada idioma
 *    - Traducir una frase en cada uno
 *
 * SALIDA ESPERADA:
 * === TRADUCTOR ===
 * Idioma: Inglés
 * Saludo: Hello
 * "Gracias por todo" -> "Thank you por todo"
 * Despedida: Goodbye
 *
 * Cambiando a Francés...
 * Saludo: Bonjour
 * Despedida: Au revoir
 */

public class Ejercicio71_TraductorStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface TraduccionStrategy e implementaciones

// TODO: Crear clase Traductor (Contexto)
