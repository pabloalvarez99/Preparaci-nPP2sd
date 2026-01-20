package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 57: JUEGO RPG (SIMILAR A TITANES)
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Juego de rol con personajes, habilidades y combates.
 * Similar en estructura a tu examen de Titanes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Personaje (abstracta):
 * - id, nombre, nivel, hp, mana
 * - fuerza, agilidad, inteligencia, resistencia
 * - faccion ("Heroes", "Villanos", "Neutral")
 * - CombateStrategy estrategia
 *
 * Subclases:
 *
 * Guerrero:
 * - armaduraBonus, rabia (aumenta daño)
 * - calcularAtaque(): fuerza * 1.5 + rabia
 *
 * Mago:
 * - poderMagico, elementoMaestria
 * - calcularAtaque(): inteligencia * 2 + poderMagico
 *
 * Arquero:
 * - precision, tipoArco
 * - calcularAtaque(): agilidad * 1.3 * precision
 *
 * Paladin:
 * - fe, auraSanadora
 * - calcularAtaque(): (fuerza + inteligencia) * fe
 *
 * Asesino:
 * - critico, sigilo
 * - calcularAtaque(): agilidad * 2 (x3 si crítico)
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * PersonajeFactory:
 * - Cargar desde personajes.txt
 * - Formato: clase,nombre,nivel,stats...,faccion,extra
 *
 * ========================================
 * PARTE 3: STRATEGY (COMBATE)
 * ========================================
 *
 * Interface CombateStrategy:
 * - int calcularDanio(Personaje atacante, Personaje defensor)
 * - String getEstilo()
 * - double getModificador()
 *
 * Implementaciones (SINGLETON):
 *
 * EstrategiaAgresiva:
 * - danio = ataque * 1.5, defensa -20%
 *
 * EstrategiaDefensiva:
 * - danio = ataque * 0.7, defensa +50%
 *
 * EstrategiaBalanceada:
 * - danio = ataque * 1.0, defensa normal
 *
 * EstrategiaBerserk:
 * - danio = ataque * 2.5, ignora defensa propia
 *
 * EstrategiaTactica:
 * - analiza debilidades, danio variable
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * VisitorPoderFaccion:
 * - Suma poder por facción
 * - Compara Heroes vs Villanos
 * - Facción dominante
 *
 * VisitorMejorGuerrero:
 * - Personaje más fuerte por clase
 * - Considerando estrategia actual
 *
 * VisitorBalanceEquipos:
 * - Sugiere equipos equilibrados
 * - 5 vs 5 balanceado
 *
 * VisitorEstadisticas:
 * - Promedio stats por clase
 * - Distribución de niveles
 * - Clase más/menos jugada
 */

public class Ejercicio57_RPG {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === RPG BATTLE SYSTEM ===
         *
         * Personajes cargados: 20
         *
         * HÉROES (10):
         * - Guerreros: 3
         * - Magos: 2
         * - Arqueros: 2
         * - Paladines: 2
         * - Asesinos: 1
         * Poder total: 4,500
         *
         * VILLANOS (8):
         * Poder total: 3,800
         *
         * NEUTRAL (2):
         * Poder total: 900
         *
         * === SIMULACIÓN BATALLA ===
         * Héroes (Agresivo) vs Villanos (Defensivo)
         * ...
         * ¡Victoria para los Héroes!
         */
    }
}
