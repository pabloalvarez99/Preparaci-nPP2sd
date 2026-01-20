package Nivel4_Strategy;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 40: TITÁN CON STRATEGY (TIPO EXAMEN)
 * ============================================
 *
 * OBJETIVO: Integrar Factory + Strategy como en tus exámenes.
 *
 * Este ejercicio simula exactamente la estructura de tus parciales.
 *
 * INSTRUCCIONES:
 * 1. Crear interface PoderStrategy con:
 *    - double calcularPoder(double poderBase, double modificador)
 *    - String getNombre()
 *    - String getDescripcion()
 *
 * 2. Crear implementaciones (SINGLETON):
 *
 *    PoderOfensivoStrategy:
 *    - Instancia única: getInstance()
 *    - calcular: poderBase * 1.5 + modificador
 *    - "Modo ofensivo - maximiza daño"
 *
 *    PoderDefensivoStrategy:
 *    - Instancia única
 *    - calcular: poderBase * 0.8 + modificador * 2
 *    - "Modo defensivo - prioriza resistencia"
 *
 *    PoderEquilibradoStrategy:
 *    - Instancia única
 *    - calcular: poderBase * 1.0 + modificador * 1.5
 *    - "Modo equilibrado"
 *
 *    PoderBerserkStrategy:
 *    - Instancia única
 *    - calcular: poderBase * 2.5 (ignora defensa)
 *    - "Modo berserk - todo al ataque"
 *
 * 3. Crear clase abstracta Titan con:
 *    - Atributos: nombre, altura, peso, poderBase, resistencia, alianza
 *    - PoderStrategy estrategiaPoder
 *
 *    Métodos:
 *    - calcularPoderTotal(): usa estrategia
 *    - setEstrategia(PoderStrategy e)
 *    - getDescripcion(): String abstracto
 *    - getHabilidadEspecial(): String abstracto
 *
 * 4. Crear subclases de Titan:
 *
 *    TitanFundador:
 *    - Atributo extra: nivelControl (0-100)
 *    - Modificador para estrategia: nivelControl
 *    - Habilidad: "Control de otros titanes"
 *
 *    TitanColosal:
 *    - Atributo extra: temperaturaExplosion
 *    - Modificador: temperaturaExplosion / 100
 *    - Habilidad: "Explosión nuclear"
 *
 *    TitanAcorazado:
 *    - Atributo extra: grosorArmadura
 *    - Modificador: grosorArmadura * 2
 *    - Habilidad: "Armadura impenetrable"
 *
 *    TitanBestia:
 *    - Atributo extra: precisionLanzamiento
 *    - Modificador: precisionLanzamiento
 *    - Habilidad: "Lanzamiento de rocas"
 *
 *    TitanHembra:
 *    - Atributo extra: velocidadCombate
 *    - Modificador: velocidadCombate * 1.5
 *    - Habilidad: "Endurecimiento selectivo"
 *
 * 5. Crear TitanFactory con:
 *    - crearTitan(String[] datos): Titan
 *    - cargarDesdeArchivo(String ruta): ArrayList<Titan>
 *
 * 6. Crear clase Sistema con:
 *    - ArrayList<Titan> titanes
 *    - cargarTitanes(String ruta)
 *    - getTitanMasPoderoso(): considera estrategia actual
 *    - getTitanesPorAlianza(String alianza): ArrayList
 *    - cambiarEstrategiaTodos(PoderStrategy e)
 *    - getPoderTotalAlianza(String alianza): suma poderes
 *    - simularBatalla(String alianza1, String alianza2)
 *
 * 7. Crear archivo titanes.txt:
 *    tipo,nombre,altura,peso,poderBase,resistencia,alianza,atributoExtra
 *
 * 8. En el main:
 *    - Cargar titanes
 *    - Mostrar poder con diferentes estrategias
 *    - Simular batalla entre alianzas
 *
 * SALIDA ESPERADA:
 * === SISTEMA DE TITANES ===
 *
 * Cargando desde titanes.txt...
 * [1] Titan Fundador - Eren (Eldia) - Poder base: 100
 * [2] Titan Colosal - Armin (Eldia) - Poder base: 85
 * [3] Titan Acorazado - Reiner (Marley) - Poder base: 75
 * [4] Titan Bestia - Zeke (Marley) - Poder base: 80
 *
 * === COMPARACIÓN DE ESTRATEGIAS ===
 *
 * Titan: Eren (Fundador)
 * | Estrategia   | Poder Total |
 * |--------------|-------------|
 * | Ofensivo     | 250         |
 * | Defensivo    | 260         |
 * | Equilibrado  | 235         |
 * | Berserk      | 250         |
 *
 * === BATALLA: Eldia vs Marley ===
 *
 * Eldia usando estrategia: Ofensivo
 * - Eren: 250
 * - Armin: 180
 * Total Eldia: 430
 *
 * Marley usando estrategia: Defensivo
 * - Reiner: 195
 * - Zeke: 200
 * Total Marley: 395
 *
 * ¡Victoria para Eldia!
 */

public class Ejercicio40_TitanStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface PoderStrategy

// TODO: Crear estrategias Singleton

// TODO: Crear clase abstracta Titan y subclases

// TODO: Crear TitanFactory

// TODO: Crear clase Sistema
