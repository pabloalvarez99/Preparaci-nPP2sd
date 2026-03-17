package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 36: PATO CON MÚLTIPLES STRATEGIES
 * ============================================
 *
 * OBJETIVO: Objeto con múltiples comportamientos intercambiables.
 * (Ejemplo clásico del libro "Head First Design Patterns")
 *
 * INSTRUCCIONES:
 * 1. Crear interface VolarStrategy con:
 *    - String volar()
 *    - boolean puedeVolar()
 *    - int getAlturaMaxima()
 *
 * 2. Crear implementaciones de VolarStrategy:
 *    - VueloConAlas: "Volando con alas", true, 100m
 *    - VueloConPropulsor: "Volando con propulsor", true, 500m (pato robot)
 *    - NoVuela: "No puedo volar", false, 0
 *
 * 3. Crear interface GraznarStrategy con:
 *    - String graznar()
 *    - int getVolumen() // decibelios
 *
 * 4. Crear implementaciones de GraznarStrategy:
 *    - GraznidoNormal: "¡Cuac cuac!", 60db
 *    - GraznidoChillon: "¡¡CUAAAC!!", 90db
 *    - Silencioso: "...", 0db
 *    - Chirrido: "Squeak squeak" (pato de goma), 40db
 *
 * 5. Crear interface NadarStrategy con:
 *    - String nadar()
 *    - double getVelocidad() // km/h
 *    - boolean flota()
 *
 * 6. Crear implementaciones de NadarStrategy:
 *    - NadoNormal: "Nadando tranquilamente", 5 km/h, flota
 *    - NadoRapido: "Nadando a toda velocidad", 15 km/h, flota
 *    - Flotando: "Solo flotando...", 0 km/h, flota
 *    - SeHunde: "Hundiéndose...", 0, no flota (pato de madera mojado)
 *
 * 7. Crear clase abstracta Pato con:
 *    - Atributos: nombre, VolarStrategy, GraznarStrategy, NadarStrategy
 *    - Métodos: realizarVuelo(), realizarGraznido(), realizarNado()
 *    - Setters para cambiar comportamientos dinámicamente
 *    - Método abstracto: mostrar() (apariencia)
 *
 * 8. Crear subclases de Pato:
 *
 *    PatoReal:
 *    - VueloConAlas, GraznidoNormal, NadoNormal
 *    - mostrar(): "Pato con plumas verdes y marrones"
 *
 *    PatoDeGoma:
 *    - NoVuela, Chirrido, Flotando
 *    - mostrar(): "Patito amarillo de goma"
 *
 *    PatoMadera:
 *    - NoVuela, Silencioso, Flotando (puede cambiar a SeHunde)
 *    - mostrar(): "Pato tallado en madera"
 *
 *    PatoRobot:
 *    - VueloConPropulsor, GraznidoChillon, NadoRapido
 *    - mostrar(): "Pato metálico con luces LED"
 *
 *    PatoSalvaje:
 *    - VueloConAlas, GraznidoChillon, NadoRapido
 *    - mostrar(): "Pato salvaje de lago"
 *
 * 9. En el main:
 *    - Crear diferentes tipos de patos
 *    - Hacer que realicen sus acciones
 *    - Cambiar comportamiento dinámicamente
 *
 * SALIDA ESPERADA:
 * === SIMULADOR DE PATOS ===
 *
 * [Pato Real - Donald]
 * Apariencia: Pato con plumas verdes y marrones
 * > Volando con alas (altura máx: 100m)
 * > ¡Cuac cuac! (60db)
 * > Nadando tranquilamente (5 km/h)
 *
 * [Pato de Goma - Patito]
 * Apariencia: Patito amarillo de goma
 * > No puedo volar
 * > Squeak squeak (40db)
 * > Solo flotando...
 *
 * [Pato Robot - RoboDuck 3000]
 * Apariencia: Pato metálico con luces LED
 * > Volando con propulsor (altura máx: 500m)
 * > ¡¡CUAAAC!! (90db)
 * > Nadando a toda velocidad (15 km/h)
 *
 * --- Cambio de comportamiento ---
 * El pato de madera se mojó demasiado...
 * Antes: Solo flotando...
 * Después: Hundiéndose...
 *
 * --- Competencia de vuelo ---
 * 1. RoboDuck 3000: 500m
 * 2. Pato Salvaje: 100m
 * 3. Donald: 100m
 * 4. Patito: No participa (no vuela)
 * 5. Pato Madera: No participa (no vuela)
 */

public class Ejercicio36_PatoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface VolarStrategy y sus implementaciones

// TODO: Crear interface GraznarStrategy y sus implementaciones

// TODO: Crear interface NadarStrategy y sus implementaciones

// TODO: Crear clase abstracta Pato

// TODO: Crear PatoReal, PatoDeGoma, PatoMadera, PatoRobot, PatoSalvaje
