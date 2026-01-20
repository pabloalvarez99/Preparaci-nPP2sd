package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 51: SISTEMA POKÉMON (EXAMEN COMPLETO)
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Desarrollar un sistema de gestión de Pokémon para un Centro Pokémon.
 * Incluye captura, entrenamiento, batallas y estadísticas.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS (25 puntos)
 * ========================================
 *
 * 1.1 Crear clase abstracta Pokemon con:
 *     - Atributos: id, nombre, nivel, hp, ataque, defensa, velocidad
 *     - tipo (String), entrenador (String)
 *     - Método abstracto: getTipoElemento()
 *     - Método abstracto: getDebilidades()
 *     - Método abstracto: getFortalezas()
 *     - accept(PokemonVisitor v)
 *
 * 1.2 Crear subclases (mínimo 5 tipos):
 *
 *     PokemonFuego:
 *     - Atributo extra: temperatura
 *     - Debilidades: Agua, Tierra
 *     - Fortalezas: Planta, Hielo
 *
 *     PokemonAgua:
 *     - Atributo extra: profundidadNado
 *     - Debilidades: Electrico, Planta
 *     - Fortalezas: Fuego, Tierra
 *
 *     PokemonPlanta:
 *     - Atributo extra: fotosintesis
 *     - Debilidades: Fuego, Hielo
 *     - Fortalezas: Agua, Tierra
 *
 *     PokemonElectrico:
 *     - Atributo extra: voltaje
 *     - Debilidades: Tierra
 *     - Fortalezas: Agua, Volador
 *
 *     PokemonTierra:
 *     - Atributo extra: dureza
 *     - Debilidades: Agua, Planta
 *     - Fortalezas: Fuego, Electrico
 *
 * ========================================
 * PARTE 2: FACTORY (20 puntos)
 * ========================================
 *
 * 2.1 Crear PokemonFactory que:
 *     - Crea Pokemon desde archivo pokemon.txt
 *     - Formato: tipo,nombre,nivel,hp,ataque,defensa,velocidad,entrenador,extra
 *     - Asigna ID automático
 *
 * 2.2 Archivo pokemon.txt incluido con 15+ pokemon
 *
 * ========================================
 * PARTE 3: STRATEGY (25 puntos)
 * ========================================
 *
 * 3.1 Crear interface AtaqueStrategy con:
 *     - int calcularDanio(Pokemon atacante, Pokemon defensor)
 *     - String getNombreAtaque()
 *     - int getPPCosto() // Power Points
 *     - String getTipo()
 *
 * 3.2 Crear estrategias:
 *
 *     AtaqueFisico:
 *     - danio = atacante.ataque - defensor.defensa/2
 *     - PP: 20
 *
 *     AtaqueEspecial:
 *     - danio = atacante.ataque * 1.5 - defensor.defensa/3
 *     - Considera tipo (x2 si es efectivo, x0.5 si no)
 *     - PP: 10
 *
 *     AtaqueEstado:
 *     - No hace daño directo
 *     - Aplica efectos (paralizar, quemar, etc.)
 *     - PP: 15
 *
 *     AtaqueUltimate:
 *     - danio = atacante.ataque * 2.0
 *     - Solo disponible cada 3 turnos
 *     - PP: 5
 *
 * ========================================
 * PARTE 4: VISITOR (25 puntos)
 * ========================================
 *
 * 4.1 Crear interface PokemonVisitor
 *
 * 4.2 Implementar visitors:
 *
 *     VisitorEstadisticas:
 *     - Cuenta por tipo
 *     - Promedio de stats por tipo
 *     - Pokemon más fuerte/débil
 *
 *     VisitorEquipoOptimo:
 *     - Dado un Pokemon rival, sugiere equipo de 3
 *     - Considera debilidades/fortalezas
 *
 *     VisitorEntrenador:
 *     - Agrupa Pokemon por entrenador
 *     - Calcula poder total de cada entrenador
 *     - Ranking de entrenadores
 *
 *     VisitorEvolucion:
 *     - Identifica Pokemon que pueden evolucionar (nivel >= X)
 *     - Lista evoluciones pendientes
 *
 * ========================================
 * PARTE 5: SISTEMA (5 puntos)
 * ========================================
 *
 * 5.1 Crear clase CentroPokemon con:
 *     - Cargar Pokemon
 *     - Curar Pokemon
 *     - Simular batalla (usar Strategy)
 *     - Generar reportes (usar Visitors)
 *     - Menú interactivo
 *
 * ARCHIVOS A CREAR:
 * - pokemon.txt (datos)
 * - Todas las clases
 *
 * SALIDA ESPERADA:
 * Ver ejemplo detallado en implementación
 */

public class Ejercicio51_Pokemon {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

        /*
         * === CENTRO POKÉMON ===
         *
         * 1. Cargar Pokémon
         * 2. Ver todos los Pokémon
         * 3. Estadísticas por tipo
         * 4. Simular batalla
         * 5. Ver equipo de entrenador
         * 6. Sugerir equipo contra rival
         * 7. Pokémon listos para evolucionar
         * 8. Ranking de entrenadores
         * 0. Salir
         */
    }
}
