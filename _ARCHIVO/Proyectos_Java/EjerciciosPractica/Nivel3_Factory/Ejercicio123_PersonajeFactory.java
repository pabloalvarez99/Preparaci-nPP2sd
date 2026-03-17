package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 123: PERSONAJE FACTORY (JUEGO)
 * ============================================
 *
 * OBJETIVO: Factory que crea personajes desde archivo/líneas.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Personaje con:
 *    - nombre, nivel, vida, ataque, defensa
 *    - Método abstracto String getClase()
 *    - Método abstracto double getDañoBase()
 *
 * 2. Crear subclases:
 *    - Guerrero: getClase() "Guerrero", getDañoBase() = ataque * 1.2
 *    - Mago: mana, getClase() "Mago", getDañoBase() = ataque + mana/10
 *    - Arquero: precision, getClase() "Arquero", getDañoBase() = ataque * (1 + precision/100)
 *    - Sanador: getClase() "Sanador", getDañoBase() 0, getCuracion() = defensa * 2
 *
 * 3. Crear PersonajeFactory:
 *    public static Personaje crearDesdeLinea(String linea)
 *    Formato: "clase|nombre|nivel|vida|ataque|defensa|extras"
 *    clase: GUERRERO, MAGO, ARQUERO, SANADOR
 *
 * 4. Crear clase Grupo con:
 *    - ArrayList<Personaje> personajes
 *    - cargarDesdeLineas(String[])
 *    - getPorClase(String clase): ArrayList
 *    - getDañoTotalGrupo(): suma getDañoBase()
 *    - getPersonajeMasFuerte(): mayor getDañoBase() o ataque
 *
 * 5. En el main:
 *    - Cargar grupo desde 5-6 líneas
 *    - Mostrar por clase y daño total
 *
 * SALIDA ESPERADA:
 * === GRUPO ===
 * Personajes: 6
 * Por clase: Guerrero 2 | Mago 1 | Arquero 2 | Sanador 1
 * Daño total grupo: 450
 * Más fuerte: Guerrero Conan (daño 120)
 */

public class Ejercicio123_PersonajeFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Personaje y subclases

// TODO: Crear PersonajeFactory y Grupo
