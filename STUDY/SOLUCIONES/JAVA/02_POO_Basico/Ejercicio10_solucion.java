/*
 * ========================================
 * EJERCICIO 10: Primera Clase - Persona
 * DIFICULTAD: (Medio-Alto)
 * ========================================
 *
 * OBJETIVO:
 * Crear tu primera clase con atributos y metodos
 *
 * INSTRUCCIONES:
 * 1. Crea una clase llamada "Persona" con:
 *    - Atributos privados: nombre (String), edad (int), altura (double)
 *    - Constructor que reciba nombre, edad y altura
 *    - Metodo "presentarse()" que imprima la informacion de la persona
 *    - Metodo "esMayorDeEdad()" que retorne true si la edad >= 18
 *
 * 2. En el main:
 *    - Crea 3 objetos Persona con diferentes datos
 *    - Llama al metodo presentarse() de cada uno
 *    - Verifica si cada persona es mayor de edad
 *
 * SALIDA ESPERADA:
 * Hola, soy Ana, tengo 25 anios y mido 1.65m
 * Es mayor de edad? true
 *
 * Hola, soy Luis, tengo 16 anios y mido 1.7m
 * Es mayor de edad? false
 *
 * Hola, soy Maria, tengo 30 anios y mido 1.6m
 * Es mayor de edad? true
 */

// Clase Persona definida ANTES de la clase principal (mismo archivo, sin public)
class Persona {
    // 1. Atributos privados (encapsulacion)
    private String nombre;
    private int edad;
    private double altura;

    // 2. Constructor: inicializa los atributos al crear el objeto
    public Persona(String nombre, int edad, double altura) {
        this.nombre = nombre;   // "this" distingue el atributo del parametro
        this.edad = edad;
        this.altura = altura;
    }

    // 3. Metodo presentarse(): imprime la info de la persona
    //    NOTA: El ejercicio pide que "imprima", asi que usamos void + println.
    //    Tambien se puede hacer que retorne un String y luego imprimir en main.
    public void presentarse() {
        System.out.println("Hola, soy " + nombre + ", tengo " + edad + " anios y mido " + altura + "m");
    }

    // 4. Metodo esMayorDeEdad(): retorna boolean
    //    NOTA: edad >= 18 ya es una expresion booleana, no necesitas if/else.
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
}

public class Ejercicio10_solucion {
    // NOTA: main DEBE tener "String[] args" para que Java lo reconozca como punto de entrada
    public static void main(String[] args) {
        // Crear 3 objetos Persona con los datos de la salida esperada
        Persona p1 = new Persona("Ana", 25, 1.65);
        Persona p2 = new Persona("Luis", 16, 1.70);
        Persona p3 = new Persona("Maria", 30, 1.60);

        // Llamar a presentarse() e imprimir si es mayor de edad
        p1.presentarse();
        System.out.println("Es mayor de edad? " + p1.esMayorDeEdad());

        System.out.println();  // Linea en blanco para separar

        p2.presentarse();
        System.out.println("Es mayor de edad? " + p2.esMayorDeEdad());

        System.out.println();

        p3.presentarse();
        System.out.println("Es mayor de edad? " + p3.esMayorDeEdad());
    }
}

/*
 * ERRORES COMUNES QUE TENIA EL EJERCICIO ORIGINAL:
 *
 * 1. main() sin "String[] args" -> Java no lo reconoce como punto de entrada.
 *    Correcto: public static void main(String[] args)
 *
 * 2. esMayorDeEDad() con "D" mayuscula -> typo en el nombre del metodo.
 *    Convencion Java: camelCase -> esMayorDeEdad()
 *
 * 3. presentarse() retornaba String pero el enunciado dice "imprima".
 *    Ambas formas funcionan, pero si retorna String hay que hacer println() en main.
 *    Si es void, el metodo mismo imprime.
 *
 * 4. Faltaba un espacio en " anios" en el String concatenado.
 *
 * 5. if (edad > 17) { return true; } else { return false; }
 *    Se simplifica a: return edad >= 18;
 *    La expresion ya es booleana, no necesitas el if.
 */
