/*
 * ========================================
 * EJERCICIO 11: Clase Estudiante con Getters/Setters
 * DIFICULTAD: (Medio-Alto)
 * ========================================
 *
 * OBJETIVO:
 * Practicar ENCAPSULACION con getters y setters
 *
 * INSTRUCCIONES:
 * 1. Crea una clase "Estudiante" con:
 *    - Atributos privados: nombre (String), nota1 (double), nota2 (double), nota3 (double)
 *    - Constructor que reciba el nombre (las notas empiezan en 0.0)
 *    - Getters para todos los atributos
 *    - Setters para las 3 notas (valida que sean entre 1.0 y 7.0)
 *    - Metodo "calcularPromedio()" que retorne el promedio de las 3 notas
 *    - Metodo "aprobo()" que retorne true si el promedio >= 4.0
 *
 * 2. En el main:
 *    - Crea un estudiante
 *    - Asigna las 3 notas usando setters
 *    - Muestra el promedio y si aprobo
 *
 * SALIDA ESPERADA:
 * Estudiante: Juan Perez
 * Nota 1: 5.5
 * Nota 2: 6.0
 * Nota 3: 4.5
 * Promedio: 5.33
 * Aprobo? true
 */

class Estudiante {
    // Atributos privados -> solo se acceden via getters/setters
    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;

    // Constructor: recibe solo el nombre, notas inician en 0.0
    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
        this.nota3 = 0.0;
    }

    // --- GETTERS ---
    public String getNombre() {
        return nombre;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getNota3() {
        return nota3;
    }

    // --- SETTERS con VALIDACION ---
    // IMPORTANTE: El enunciado pide validar que las notas esten entre 1.0 y 7.0.
    // Si el valor no es valido, no se asigna y se muestra un mensaje de error.
    public void setNota1(double nota) {
        if (nota >= 1.0 && nota <= 7.0) {
            this.nota1 = nota;
        } else {
            System.out.println("Error: La nota debe estar entre 1.0 y 7.0. Valor recibido: " + nota);
        }
    }

    public void setNota2(double nota) {
        if (nota >= 1.0 && nota <= 7.0) {
            this.nota2 = nota;
        } else {
            System.out.println("Error: La nota debe estar entre 1.0 y 7.0. Valor recibido: " + nota);
        }
    }

    public void setNota3(double nota) {
        if (nota >= 1.0 && nota <= 7.0) {
            this.nota3 = nota;
        } else {
            System.out.println("Error: La nota debe estar entre 1.0 y 7.0. Valor recibido: " + nota);
        }
    }

    // Calcula y retorna el promedio de las 3 notas
    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    // Retorna true si el promedio es >= 4.0
    // NOTA: No necesitas if/else, la comparacion ya es booleana
    public boolean aprobo() {
        return calcularPromedio() >= 4.0;
    }
}

public class Ejercicio11_solucion {
    public static void main(String[] args) {
        // Crear estudiante con los datos de la salida esperada
        Estudiante est1 = new Estudiante("Juan Perez");

        // Asignar notas usando setters (con validacion)
        est1.setNota1(5.5);
        est1.setNota2(6.0);
        est1.setNota3(4.5);

        // Mostrar informacion
        System.out.println("Estudiante: " + est1.getNombre());
        System.out.println("Nota 1: " + est1.getNota1());
        System.out.println("Nota 2: " + est1.getNota2());
        System.out.println("Nota 3: " + est1.getNota3());

        // Formatear promedio a 2 decimales con printf
        System.out.printf("Promedio: %.2f%n", est1.calcularPromedio());
        System.out.println("Aprobo? " + est1.aprobo());

        // Demostrar que la validacion funciona
        System.out.println("\n--- Probando validacion ---");
        est1.setNota1(8.0);   // Debe mostrar error
        est1.setNota2(0.5);   // Debe mostrar error
        System.out.println("Nota 1 sigue siendo: " + est1.getNota1());  // No cambio
    }
}

/*
 * DIFERENCIAS CON EL EJERCICIO ORIGINAL:
 *
 * 1. Los setters ahora VALIDAN que la nota este entre 1.0 y 7.0.
 *    El original no tenia validacion, lo cual elimina el proposito
 *    principal de usar setters (controlar el acceso a los datos).
 *
 * 2. aprobo() simplificado: return calcularPromedio() >= 4.0;
 *    En vez de if/else que retorna true o false.
 *
 * 3. Se usa printf("%.2f") para formatear el promedio a 2 decimales,
 *    que coincide con la salida esperada "5.33".
 */
