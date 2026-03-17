package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 137: ENEMIGOS (POLIMORFISMO - JUEGO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de enemigo con vida y daño.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Enemigo con:
 *    - nombre, vida, vidaMaxima, ataque
 *    - Método abstracto int getExperienciaAlMorir()
 *    - Método abstracto String getTipoEnemigo()
 *    - recibirDanio(int d): vida -= d, no menor que 0
 *    - estaVivo(): vida > 0
 *
 * 2. Crear subclases:
 *    - Slime: getExperienciaAlMorir() 10, getTipoEnemigo() "Slime"
 *    - Orco: getExperienciaAlMorir() 50, getTipoEnemigo() "Orco"
 *    - Dragon: escamas, getExperienciaAlMorir() 500
 *    - Jefe: fase (1-3), getExperienciaAlMorir() 1000 * fase
 *
 * 3. Crear clase Oleada con:
 *    - ArrayList<Enemigo> enemigos
 *    - agregar(Enemigo e)
 *    - getVivos(): no estaVivo() false
 *    - getExperienciaTotal(): suma getExperienciaAlMorir() de los muertos
 *    - getPorTipo(String tipo): ArrayList
 *    - getEnemigoMasFuerte(): mayor vidaMaxima o ataque
 *
 * 4. En el main:
 *    - Crear oleada con 3 slimes, 2 orcos, 1 dragón
 *    - Simular daño a algunos
 *    - Mostrar vivos y experiencia total si mueren
 *
 * SALIDA ESPERADA:
 * === OLEADA ===
 * Enemigos: 6 | Vivos: 4
 * Experiencia (muertos): 70
 * Más fuerte: Dragon (vida 500)
 */

public class Ejercicio137_Enemigo {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Enemigo y subclases

// TODO: Crear clase Oleada
