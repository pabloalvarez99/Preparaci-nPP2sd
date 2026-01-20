package Nivel0_Ruteo;

/**
 * ============================================
 * EJERCICIO RUTEO 01: HERENCIA BÁSICA
 * ============================================
 *
 * INSTRUCCIONES:
 * Sigue la ejecución del código línea por línea.
 * Escribe qué se imprime en consola en el orden correcto.
 *
 * PREGUNTAS:
 * 1. ¿Qué se imprime en consola? (en orden)
 * 2. ¿En qué orden se ejecutan los constructores?
 * 3. ¿Qué método saludar() se ejecuta para cada objeto?
 */

class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
        System.out.println("Constructor Animal: " + nombre);
    }

    public void saludar() {
        System.out.println("Hola, soy un animal: " + nombre);
    }
}

class Perro extends Animal {
    private String raza;

    public Perro(String nombre, String raza) {
        super(nombre);
        this.raza = raza;
        System.out.println("Constructor Perro: " + raza);
    }

    @Override
    public void saludar() {
        System.out.println("Guau! Soy " + nombre + " (" + raza + ")");
    }
}

class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
        System.out.println("Constructor Gato");
    }

    @Override
    public void saludar() {
        System.out.println("Miau! Soy " + nombre);
    }
}

public class Ruteo01_Herencia {

    public static void main(String[] args) {
        System.out.println("=== INICIO ===");

        Animal a1 = new Animal("Genérico");
        a1.saludar();

        System.out.println("---");

        Animal a2 = new Perro("Firulais", "Labrador");
        a2.saludar();

        System.out.println("---");

        Gato g = new Gato("Michi");
        g.saludar();

        System.out.println("=== FIN ===");
    }
}

/*
 * ESPACIO PARA TU RESPUESTA:
 *
 * Salida en consola:
 * 1. ___________________________
 * 2. ___________________________
 * 3. ___________________________
 * 4. ___________________________
 * 5. ___________________________
 * 6. ___________________________
 * 7. ___________________________
 * 8. ___________________________
 * 9. ___________________________
 * 10. __________________________
 * 11. __________________________
 * 12. __________________________
 *
 *
 * SOLUCIÓN (no ver hasta intentar):
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 * === INICIO ===
 * Constructor Animal: Genérico
 * Hola, soy un animal: Genérico
 * ---
 * Constructor Animal: Firulais
 * Constructor Perro: Labrador
 * Guau! Soy Firulais (Labrador)
 * ---
 * Constructor Animal: Michi
 * Constructor Gato
 * Miau! Soy Michi
 * === FIN ===
 */
