package Nivel3_Factory;

/**
 * ============================================
 * EJERCICIO 26: ANIMAL FACTORY (BÁSICO)
 * ============================================
 *
 * OBJETIVO: Entender el patrón Factory básico.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Animal con:
 *    - Atributos: nombre, edad
 *    - Método abstracto hacerSonido(): String
 *    - Método abstracto getTipo(): String
 *    - toString()
 *
 * 2. Crear subclases:
 *    - Perro: hacerSonido() -> "Guau!", getTipo() -> "Mamífero"
 *    - Gato: hacerSonido() -> "Miau!", getTipo() -> "Mamífero"
 *    - Pajaro: hacerSonido() -> "Pío!", getTipo() -> "Ave"
 *    - Pez: hacerSonido() -> "Blub!", getTipo() -> "Pez"
 *    - Serpiente: hacerSonido() -> "Ssss!", getTipo() -> "Reptil"
 *
 * 3. Crear clase AnimalFactory con método:
 *
 *    public static Animal crearAnimal(String tipo, String nombre, int edad) {
 *        switch(tipo.toLowerCase()) {
 *            case "perro": return new Perro(nombre, edad);
 *            case "gato": return new Gato(nombre, edad);
 *            case "pajaro": return new Pajaro(nombre, edad);
 *            case "pez": return new Pez(nombre, edad);
 *            case "serpiente": return new Serpiente(nombre, edad);
 *            default: return null; // o lanzar excepción
 *        }
 *    }
 *
 * 4. En el main:
 *    - Usar la factory para crear animales:
 *
 *    Animal perro = AnimalFactory.crearAnimal("perro", "Firulais", 3);
 *    Animal gato = AnimalFactory.crearAnimal("gato", "Michi", 2);
 *
 *    - Crear array de tipos: {"perro", "gato", "pajaro", "pez", "serpiente"}
 *    - Usar loop para crear un animal de cada tipo
 *    - Mostrar cada animal y su sonido
 *
 * SALIDA ESPERADA:
 * === CREANDO ANIMALES CON FACTORY ===
 *
 * Creando: perro
 * Animal creado: Perro "Firulais" (3 años)
 * Sonido: Guau!
 * Tipo: Mamífero
 *
 * Creando: gato
 * Animal creado: Gato "Michi" (2 años)
 * Sonido: Miau!
 * Tipo: Mamífero
 *
 * Creando: pajaro
 * Animal creado: Pájaro "Piolín" (1 año)
 * Sonido: Pío!
 * Tipo: Ave
 *
 * ...
 *
 * === RESUMEN ===
 * Total animales creados: 5
 * Mamíferos: 2
 * Aves: 1
 * Peces: 1
 * Reptiles: 1
 */

public class Ejercicio26_AnimalFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Animal

// TODO: Crear subclases Perro, Gato, Pajaro, Pez, Serpiente

// TODO: Crear clase AnimalFactory
