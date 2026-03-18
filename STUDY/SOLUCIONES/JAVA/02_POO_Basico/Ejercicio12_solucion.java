/*
 * ========================================
 * EJERCICIO 12: Multiples Objetos Interactuando (Aula con Estudiantes)
 * DIFICULTAD: (Medio-Alto)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a trabajar con multiples objetos que interactuan entre si
 * y practicar el manejo de colecciones de objetos (arrays de objetos)
 *
 * CONCEPTO CLAVE:
 * En el mundo real, los objetos no existen aislados - interactuan entre si.
 * Por ejemplo, un Aula contiene multiples Estudiantes. Esta es una relacion
 * de "contencion" - un objeto contiene una coleccion de otros objetos.
 *
 * INSTRUCCIONES:
 * 1. REUTILIZA la clase "Estudiante" del ejercicio anterior
 * 2. Crea una clase "Aula" con:
 *    - Atributo privado: nombre (String)
 *    - Atributo privado: estudiantes (Estudiante[]) - array de maximo 30 estudiantes
 *    - Atributo privado: cantidadEstudiantes (int) - cuantos hay actualmente
 *    - Constructor que reciba el nombre del aula (inicializa array vacio)
 *    - Metodo "agregarEstudiante(Estudiante est)" - agrega un estudiante al aula
 *    - Metodo "mostrarEstudiantes()" - muestra todos los estudiantes y sus promedios
 *    - Metodo "calcularPromedioAula()" - calcula el promedio general del aula
 *    - Metodo "contarAprobados()" - retorna cuantos estudiantes aprobaron
 *
 * 3. En el main:
 *    - Crea un aula
 *    - Crea 4 estudiantes con diferentes notas
 *    - Agregalos al aula
 *    - Muestra todos los estudiantes
 *    - Muestra estadisticas del aula
 *
 * SALIDA ESPERADA:
 * ====== Aula: Programacion Java 101 ======
 *
 * Estudiante: Juan Perez
 *   Promedio: 5.33 - Aprobo: true
 *
 * Estudiante: Maria Gonzalez
 *   Promedio: 6.20 - Aprobo: true
 *
 * Estudiante: Pedro Lopez
 *   Promedio: 3.50 - Aprobo: false
 *
 * Estudiante: Ana Martinez
 *   Promedio: 5.80 - Aprobo: true
 *
 * ====== Estadisticas del Aula ======
 * Promedio General: 5.21
 * Estudiantes Aprobados: 3 de 4
 * Porcentaje de Aprobacion: 75.00%
 */

// Clase Estudiante reutilizada del Ejercicio 11
class Estudiante {
    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;

    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
        this.nota3 = 0.0;
    }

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

    public void setNota1(double nota) {
        if (nota >= 1.0 && nota <= 7.0) {
            this.nota1 = nota;
        } else {
            System.out.println("Error: nota debe estar entre 1.0 y 7.0");
        }
    }

    public void setNota2(double nota) {
        if (nota >= 1.0 && nota <= 7.0) {
            this.nota2 = nota;
        } else {
            System.out.println("Error: nota debe estar entre 1.0 y 7.0");
        }
    }

    public void setNota3(double nota) {
        if (nota >= 1.0 && nota <= 7.0) {
            this.nota3 = nota;
        } else {
            System.out.println("Error: nota debe estar entre 1.0 y 7.0");
        }
    }

    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    public boolean aprobo() {
        return calcularPromedio() >= 4.0;
    }
}

// Clase Aula: contiene un array de Estudiantes (COMPOSICION)
class Aula {
    private String nombre;
    private Estudiante[] estudiantes;
    private int cantidadEstudiantes;

    // Constructor: inicializa el array con capacidad 30 y contador en 0
    public Aula(String nombre) {
        this.nombre = nombre;
        this.estudiantes = new Estudiante[30];
        this.cantidadEstudiantes = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadEstudiantes() {
        return cantidadEstudiantes;
    }

    // Agrega un estudiante al aula si hay espacio
    public void agregarEstudiante(Estudiante est) {
        if (cantidadEstudiantes < estudiantes.length) {
            estudiantes[cantidadEstudiantes] = est;
            cantidadEstudiantes++;
        } else {
            System.out.println("Error: El aula esta llena (maximo " + estudiantes.length + ")");
        }
    }

    // Muestra cada estudiante con su promedio y estado de aprobacion
    public void mostrarEstudiantes() {
        System.out.println("====== Aula: " + nombre + " ======");
        for (int i = 0; i < cantidadEstudiantes; i++) {
            System.out.println();
            System.out.println("Estudiante: " + estudiantes[i].getNombre());
            System.out.printf("  Promedio: %.2f - Aprobo: %s%n",
                    estudiantes[i].calcularPromedio(),
                    estudiantes[i].aprobo());
        }
    }

    // Calcula el promedio de todos los promedios individuales
    public double calcularPromedioAula() {
        if (cantidadEstudiantes == 0) {
            return 0.0;  // Evitar division por cero
        }
        double suma = 0;
        for (int i = 0; i < cantidadEstudiantes; i++) {
            suma += estudiantes[i].calcularPromedio();
        }
        return suma / cantidadEstudiantes;
    }

    // Cuenta cuantos estudiantes tienen promedio >= 4.0
    public int contarAprobados() {
        int aprobados = 0;
        for (int i = 0; i < cantidadEstudiantes; i++) {
            if (estudiantes[i].aprobo()) {  // No necesitas "== true"
                aprobados++;
            }
        }
        return aprobados;
    }
}

public class Ejercicio12_solucion {
    public static void main(String[] args) {
        // 1. Crear el aula
        Aula aula = new Aula("Programacion Java 101");

        // 2. Crear 4 estudiantes con notas que produzcan la salida esperada
        Estudiante est1 = new Estudiante("Juan Perez");
        est1.setNota1(5.5);
        est1.setNota2(6.0);
        est1.setNota3(4.5);
        // Promedio: (5.5 + 6.0 + 4.5) / 3 = 5.33

        Estudiante est2 = new Estudiante("Maria Gonzalez");
        est2.setNota1(6.5);
        est2.setNota2(5.6);
        est2.setNota3(6.5);
        // Promedio: (6.5 + 5.6 + 6.5) / 3 = 6.20

        Estudiante est3 = new Estudiante("Pedro Lopez");
        est3.setNota1(3.0);
        est3.setNota2(4.0);
        est3.setNota3(3.5);
        // Promedio: (3.0 + 4.0 + 3.5) / 3 = 3.50

        Estudiante est4 = new Estudiante("Ana Martinez");
        est4.setNota1(5.5);
        est4.setNota2(6.4);
        est4.setNota3(5.5);
        // Promedio: (5.5 + 6.4 + 5.5) / 3 = 5.80

        // 3. Agregar estudiantes al aula
        aula.agregarEstudiante(est1);
        aula.agregarEstudiante(est2);
        aula.agregarEstudiante(est3);
        aula.agregarEstudiante(est4);

        // 4. Mostrar todos los estudiantes
        aula.mostrarEstudiantes();

        // 5. Mostrar estadisticas del aula
        System.out.println();
        System.out.println("====== Estadisticas del Aula ======");
        System.out.printf("Promedio General: %.2f%n", aula.calcularPromedioAula());
        System.out.println("Estudiantes Aprobados: " + aula.contarAprobados()
                + " de " + aula.getCantidadEstudiantes());

        double porcentaje = (aula.getCantidadEstudiantes() == 0)
                ? 0.0
                : ((double) aula.contarAprobados() / aula.getCantidadEstudiantes()) * 100;
        System.out.printf("Porcentaje de Aprobacion: %.2f%%%n", porcentaje);
    }
}

/*
 * DIFERENCIAS CON EL EJERCICIO ORIGINAL:
 *
 * 1. mostrarEstudiantes() ahora incluye el encabezado "====== Aula: ... ======"
 *    y usa printf con "%.2f" para formatear promedios a 2 decimales.
 *
 * 2. Se usa estudiantes[i].aprobo() en vez de estudiantes[i].aprobo() == true.
 *    Un boolean ya ES true o false, no necesitas compararlo.
 *
 * 3. El metodo mostrarEstudiantes() tenia un error: faltaba un espacio
 *    antes de "- Aprobo:".
 *
 * 4. calcularPromedioAula() protege contra division por cero.
 *
 * 5. Los setters ahora validan el rango (1.0 a 7.0) como pide el Ejercicio 11.
 */
