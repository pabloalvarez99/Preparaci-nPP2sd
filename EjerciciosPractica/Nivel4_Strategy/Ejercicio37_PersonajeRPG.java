package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 37: PERSONAJE RPG CON STRATEGIES
 * ============================================
 *
 * OBJETIVO: Strategy con cambio dinámico durante ejecución.
 *
 * INSTRUCCIONES:
 * 1. Crear interface AtaqueStrategy con:
 *    - int ejecutar(int fuerzaBase, int nivel)
 *    - String getNombre()
 *    - String getAnimacion() // descripción del ataque
 *    - int getCostoMana()
 *    - String getTipo() // "físico", "mágico", "mixto"
 *
 * 2. Crear implementaciones:
 *
 *    AtaqueEspada:
 *    - daño: fuerzaBase * 1.2 + nivel * 5
 *    - "Golpe con espada", costoMana: 0, tipo: físico
 *
 *    AtaqueArco:
 *    - daño: fuerzaBase * 0.8 + nivel * 8
 *    - "Disparo de flecha", costoMana: 0, tipo: físico
 *
 *    BolaDeFuego:
 *    - daño: fuerzaBase * 0.5 + nivel * 15
 *    - "Lanza bola de fuego", costoMana: 20, tipo: mágico
 *
 *    RayoElectrico:
 *    - daño: fuerzaBase * 0.3 + nivel * 20
 *    - "Invoca rayo", costoMana: 35, tipo: mágico
 *
 *    GolpeCritico:
 *    - daño: fuerzaBase * 2.5 + nivel * 10
 *    - "Ataque crítico devastador", costoMana: 50, tipo: mixto
 *
 * 3. Crear interface DefensaStrategy con:
 *    - int reducirDanio(int danioRecibido, int defensaBase)
 *    - String getNombre()
 *
 * 4. Crear implementaciones:
 *    - Bloqueo: reduce 50% del daño
 *    - Esquivar: 30% de evitar todo el daño, sino 10% reducción
 *    - Escudo: reduce daño por defensaBase
 *    - Contraataque: reduce 20% pero refleja 30%
 *
 * 5. Crear clase Personaje con:
 *    - Atributos: nombre, clase, nivel, hp, mana, fuerza, defensa
 *    - AtaqueStrategy ataqueActual
 *    - DefensaStrategy defensaActual
 *    - ArrayList<AtaqueStrategy> habilidadesAprendidas
 *
 *    Métodos:
 *    - atacar(Personaje enemigo)
 *    - recibirAtaque(int daño)
 *    - cambiarAtaque(AtaqueStrategy a)
 *    - cambiarDefensa(DefensaStrategy d)
 *    - aprenderHabilidad(AtaqueStrategy a)
 *    - estaVivo(): hp > 0
 *    - mostrarEstado()
 *
 * 6. Crear clase Combate con:
 *    - turno(Personaje atacante, Personaje defensor)
 *    - combateCompleto(Personaje p1, Personaje p2)
 *
 * 7. En el main:
 *    - Crear guerrero (físico) y mago (mágico)
 *    - Simular combate con cambios de estrategia
 *
 * SALIDA ESPERADA:
 * === COMBATE RPG ===
 *
 * [Guerrero Arthas] Nivel 10
 * HP: 150/150 | Mana: 50/50
 * Ataque: Espada | Defensa: Bloqueo
 *
 * [Mago Jaina] Nivel 10
 * HP: 100/100 | Mana: 150/150
 * Ataque: Bola de Fuego | Defensa: Escudo
 *
 * --- TURNO 1 ---
 * Arthas usa Golpe con Espada
 * > Daño base: 65
 * Jaina activa Escudo
 * > Daño reducido: 45
 * Jaina HP: 100 -> 55
 *
 * --- TURNO 2 ---
 * Jaina cambia a Rayo Eléctrico (-35 mana)
 * > Daño base: 85
 * Arthas activa Bloqueo
 * > Daño reducido: 42
 * Arthas HP: 150 -> 108
 *
 * --- TURNO 3 ---
 * Arthas cambia a Golpe Crítico (-50 mana)
 * ¡CRÍTICO!
 * > Daño: 120
 * Jaina HP: 55 -> 0
 *
 * ¡Arthas gana el combate!
 */

public class Ejercicio37_PersonajeRPG {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface AtaqueStrategy e implementaciones

// TODO: Crear interface DefensaStrategy e implementaciones

// TODO: Crear clase Personaje

// TODO: Crear clase Combate
