package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 11: POLIMORFISMO CON ANIMALES
 * ============================================
 *
 * OBJETIVO: Usar ArrayList con tipos polimórficos.
 *
 * INSTRUCCIONES:
 * 1. Reutilizar/crear las clases del ejercicio 6 (Animal, Perro, Gato, Vaca)
 *
 * 2. Crear clase Zoologico con:
 *    - Atributo: ArrayList<Animal> animales
 *    - Método agregarAnimal(Animal a)
 *    - Método hacerSonarTodos(): itera y llama hacerSonido() de cada uno
 *    - Método contarPorTipo(): retorna cuántos hay de cada tipo
 *    - Método buscarPorNombre(String nombre): retorna el animal o null
 *
 * 3. En el main:
 *    - Crear un Zoologico
 *    - Agregar: 2 perros, 3 gatos, 2 vacas
 *    - Llamar hacerSonarTodos() - debe imprimir sonido correcto de cada uno
 *    - Mostrar conteo por tipo
 *    - Buscar un animal por nombre
 *
 * SALIDA ESPERADA:
 * === Todos los animales haciendo sonido ===
 * Firulais: ¡Guau guau!
 * Rex: ¡Guau guau!
 * Michi: ¡Miau!
 * Luna: ¡Miau!
 * Pelusa: ¡Miau!
 * Lola: ¡Muuu!
 * Clarabella: ¡Muuu!
 *
 * === Conteo por tipo ===
 * Perros: 2
 * Gatos: 3
 * Vacas: 2
 *
 * Buscando "Luna"... Encontrado: Gato Luna, 2 años
 */

public class Ejercicio11_PolimorfismoAnimales {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clases Animal, Perro, Gato, Vaca (o reutilizar de ejercicio 6)

// TODO: Crear clase Zoologico
