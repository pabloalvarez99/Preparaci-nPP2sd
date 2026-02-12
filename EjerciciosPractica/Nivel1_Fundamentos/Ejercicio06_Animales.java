package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 06: JERARQUÍA DE ANIMALES
 * ============================================
 *
 * OBJETIVO: Practicar herencia básica y override de métodos.
 *
 * INSTRUCCIONES:
 * 1. Crear clase base Animal con:
 *    - Atributos protegidos: nombre, edad
 *    - Constructor con parámetros
 *    - Getters
 *    - Método hacerSonido() que imprime "...""
 *    - Método describir() que imprime nombre y edad
 *
 * 2. Crear subclase Perro que:
 *    - Agrega atributo: raza
 *    - Constructor que llama a super() y asigna raza
 *    - Override hacerSonido(): imprime "¡Guau guau!"
 *    - Método ladrar(): imprime "[nombre] está ladrando"
 *    - Override describir(): llama super.describir() y agrega raza
 *
 * 3. Crear subclase Gato que:
 *    - Agrega atributo: color
 *    - Constructor
 *    - Override hacerSonido(): imprime "¡Miau!"
 *    - Método ronronear(): imprime "[nombre] está ronroneando"
 *
 * 4. Crear subclase Vaca que:
 *    - Agrega atributo: litrosLecheDiarios
 *    - Constructor
 *    - Override hacerSonido(): imprime "¡Muuu!"
 *    - Método producirLeche(): retorna litrosLecheDiarios
 *
 * 5. En el main:
 *    - Crear un perro "Firulais", 3 años, raza "Labrador"
 *    - Crear un gato "Michi", 2 años, color "Negro"
 *    - Crear una vaca "Lola", 5 años, 20 litros
 *    - Llamar describir() y hacerSonido() de cada uno
 *    - Llamar métodos específicos de cada subclase
 *
 * SALIDA ESPERADA:
 * --- Perro ---
 * Nombre: Firulais, Edad: 3 años, Raza: Labrador
 * ¡Guau guau!
 * Firulais está ladrando
 *
 * --- Gato ---
 * Nombre: Michi, Edad: 2 años, Color: Negro
 * ¡Miau!
 * Michi está ronroneando
 *
 * --- Vaca ---
 * Nombre: Lola, Edad: 5 años, Produce: 20 litros/día
 * ¡Muuu!
 */

public class Ejercicio06_Animales {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Animal (base)

// TODO: Crear clase Perro extends Animal

// TODO: Crear clase Gato extends Animal

// TODO: Crear clase Vaca extends Animal
