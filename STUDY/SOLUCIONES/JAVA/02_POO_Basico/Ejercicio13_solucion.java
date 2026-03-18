/*
 * ========================================
 * EJERCICIO 13: Relaciones entre Objetos (Composicion)
 * DIFICULTAD: (Medio-Alto)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a crear relaciones mas complejas entre objetos donde un objeto
 * contiene referencias a otros objetos y pueden comunicarse entre si.
 *
 * CONCEPTO CLAVE:
 * COMPOSICION: "tiene un" (has-a relationship)
 * - Un Libro TIENE UN Autor
 * - Una Biblioteca TIENE MUCHOS Libros
 * - Un Autor puede escribir MUCHOS Libros
 *
 * INSTRUCCIONES:
 * 1. Crea una clase "Autor" con:
 *    - Atributos privados: nombre (String), nacionalidad (String)
 *    - Constructor que reciba nombre y nacionalidad
 *    - Getters para ambos atributos
 *    - Metodo "toString()" que retorne: "Nombre (Nacionalidad)"
 *
 * 2. Crea una clase "Libro" con:
 *    - Atributos privados: titulo (String), autor (Autor), anio (int), paginas (int)
 *    - Constructor que reciba todos los parametros
 *    - Getters para todos los atributos
 *    - Metodo "esLargo()" - retorna true si tiene mas de 300 paginas
 *    - Metodo "mostrarInfo()" - muestra toda la informacion del libro
 *
 * 3. Crea una clase "Biblioteca" con:
 *    - Atributo privado: libros (Libro[]) - maximo 100 libros
 *    - Atributo privado: cantidadLibros (int)
 *    - Constructor sin parametros
 *    - Metodo "agregarLibro(Libro libro)"
 *    - Metodo "buscarPorAutor(String nombreAutor)" - imprime libros de ese autor
 *    - Metodo "contarLibrosLargos()" - cuenta cuantos libros son largos
 *    - Metodo "libroMasAntiguo()" - retorna el libro con menor anio
 *
 * 4. En el main:
 *    - Crea 3 autores
 *    - Crea 5 libros de diferentes autores
 *    - Crea una biblioteca
 *    - Agrega todos los libros
 *    - Busca libros por autor
 *    - Muestra estadisticas
 *
 * SALIDA ESPERADA:
 * ====== Biblioteca Digital ======
 * Se agregaron 5 libros a la biblioteca.
 *
 * ====== Libros de Gabriel Garcia Marquez ======
 * Cien anios de soledad (1967) - 417 paginas
 *   Autor: Gabriel Garcia Marquez (Colombiana)
 *
 * El amor en los tiempos del colera (1985) - 368 paginas
 *   Autor: Gabriel Garcia Marquez (Colombiana)
 *
 * ====== Estadisticas ======
 * Libros largos (>300 pag): 3 de 5
 * Libro mas antiguo: Don Quijote de la Mancha (1605)
 */

class Autor {
    private String nombre;
    private String nacionalidad;

    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    // toString() se llama automaticamente cuando imprimes el objeto
    @Override
    public String toString() {
        return nombre + " (" + nacionalidad + ")";
    }
}

class Libro {
    private String titulo;
    private Autor autor;
    private int anio;
    private int paginas;

    public Libro(String titulo, Autor autor, int anio, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.paginas = paginas;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public int getPaginas() {
        return paginas;
    }

    // Retorna true si tiene mas de 300 paginas
    public boolean esLargo() {
        return paginas > 300;
    }

    // Muestra toda la info del libro (imprime directamente)
    public void mostrarInfo() {
        System.out.println(titulo + " (" + anio + ") - " + paginas + " paginas");
        System.out.println("  Autor: " + autor.getNombre() + " (" + autor.getNacionalidad() + ")");
    }
}

class Biblioteca {
    private Libro[] libros;
    private int cantidadLibros;

    public Biblioteca() {
        this.libros = new Libro[100];
        this.cantidadLibros = 0;  // CLAVE: usar this, no declarar variable local
    }

    public int getCantidadLibros() {
        return cantidadLibros;
    }

    public void agregarLibro(Libro libro) {
        if (cantidadLibros < libros.length) {
            libros[cantidadLibros] = libro;
            cantidadLibros++;
        } else {
            System.out.println("Error: Biblioteca llena");
        }
    }

    // Busca e imprime todos los libros de un autor dado
    // NOTA: Usar .equals() para comparar Strings, NO ==
    public void buscarPorAutor(String nombreAutor) {
        System.out.println("====== Libros de " + nombreAutor + " ======");
        boolean encontrado = false;
        for (int i = 0; i < cantidadLibros; i++) {
            if (libros[i].getAutor().getNombre().equals(nombreAutor)) {
                libros[i].mostrarInfo();
                System.out.println();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron libros de " + nombreAutor);
        }
    }

    // Cuenta libros con mas de 300 paginas
    public int contarLibrosLargos() {
        int cont = 0;
        for (int i = 0; i < cantidadLibros; i++) {
            if (libros[i].esLargo()) {  // Reutiliza el metodo del Libro
                cont++;
            }
        }
        return cont;
    }

    // Retorna el libro con el menor anio de publicacion
    public Libro libroMasAntiguo() {
        if (cantidadLibros == 0) {
            return null;
        }
        Libro masAntiguo = libros[0];
        for (int i = 1; i < cantidadLibros; i++) {
            if (libros[i].getAnio() < masAntiguo.getAnio()) {
                masAntiguo = libros[i];
            }
        }
        return masAntiguo;
    }
}

public class Ejercicio13_solucion {
    public static void main(String[] args) {
        // 1. Crear autores
        Autor autor1 = new Autor("Gabriel Garcia Marquez", "Colombiana");
        Autor autor2 = new Autor("Miguel de Cervantes", "Espanola");
        Autor autor3 = new Autor("Isabel Allende", "Chilena");

        // 2. Crear libros (notar que un autor puede tener varios libros)
        Libro libro1 = new Libro("Cien anios de soledad", autor1, 1967, 417);
        Libro libro2 = new Libro("El amor en los tiempos del colera", autor1, 1985, 368);
        Libro libro3 = new Libro("Don Quijote de la Mancha", autor2, 1605, 863);
        Libro libro4 = new Libro("La casa de los espiritus", autor3, 1982, 433);
        Libro libro5 = new Libro("Eva Luna", autor3, 1987, 270);

        // 3. Crear biblioteca y agregar libros
        Biblioteca biblioteca = new Biblioteca();
        System.out.println("====== Biblioteca Digital ======");

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        biblioteca.agregarLibro(libro4);
        biblioteca.agregarLibro(libro5);
        System.out.println("Se agregaron " + biblioteca.getCantidadLibros() + " libros a la biblioteca.");
        System.out.println();

        // 4. Buscar libros por autor
        biblioteca.buscarPorAutor("Gabriel Garcia Marquez");

        // 5. Mostrar estadisticas
        System.out.println("====== Estadisticas ======");
        System.out.println("Libros largos (>300 pag): " + biblioteca.contarLibrosLargos()
                + " de " + biblioteca.getCantidadLibros());

        Libro antiguo = biblioteca.libroMasAntiguo();
        if (antiguo != null) {
            System.out.println("Libro mas antiguo: " + antiguo.getTitulo()
                    + " (" + antiguo.getAnio() + ")");
        }
    }
}

/*
 * ERRORES CORREGIDOS DEL EJERCICIO ORIGINAL:
 *
 * 1. CRITICO: En el constructor de Biblioteca, se declaraba una VARIABLE LOCAL:
 *       int cantidadLibros = 0;
 *    Esto crea una nueva variable que oculta el atributo de la clase (shadowing).
 *    El atributo cantidadLibros de la clase queda en 0 (valor por defecto de int),
 *    pero el constructor no lo asigna correctamente.
 *    Correcto: this.cantidadLibros = 0;  (sin "int" delante)
 *
 * 2. CRITICO: buscarPorAutor() usaba == para comparar Strings:
 *       if (libros[i].getAutor().getNombre() == nombreAutor)
 *    El == compara REFERENCIAS (direcciones de memoria), no contenido.
 *    Correcto: .equals() compara el CONTENIDO del String.
 *
 * 3. mostrarInfo() del Libro retornaba String pero no incluia salto de linea
 *    entre titulo y autor. Ademas, si retorna String, hay que hacer println()
 *    en quien lo llama. Mejor hacerlo void e imprimir directamente.
 *
 * 4. buscarPorAutor() era void pero en main se hacia println(buscarPorAutor(...))
 *    -> esto imprimiria "null" ya que void no retorna nada.
 *
 * 5. libroMasAntiguo() inicializaba masAntiguo como null y usaba anio 3000
 *    como centinela. Mejor inicializar con libros[0] y comparar desde i=1.
 *
 * 6. El uso de "anio" como nombre de variable en vez de unicode es mas
 *    portable y seguro para compilar en cualquier sistema.
 */
