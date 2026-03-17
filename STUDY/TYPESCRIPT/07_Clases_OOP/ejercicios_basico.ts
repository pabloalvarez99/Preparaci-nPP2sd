// ============================================================
// 07_Clases_OOP - Ejercicios Basicos
// Tema: Clases simples, propiedades, constructores
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Clase Persona
// ------------------------------------------------------------
/**
 * Crea una clase Persona con:
 * - Propiedades publicas: nombre (string) y edad (number)
 * - Constructor que reciba nombre y edad
 * - Metodo presentarse(): string que retorne "Me llamo {nombre} y tengo {edad} anios"
 *
 * @example
 * const p = new Persona("Juan", 25);
 * p.presentarse(); // "Me llamo Juan y tengo 25 anios"
 */
export class Persona {
  public nombre: string;
  public edad: number;

  constructor(nombre: string, edad: number) {
    this.nombre = nombre;
    this.edad = edad;
    // TODO: Implementar
  }

  presentarse(): string {
    // TODO: Implementar
    return "";
  }
}

// ------------------------------------------------------------
// Ejercicio 2: Clase Libro
// ------------------------------------------------------------
/**
 * Crea una clase Libro con:
 * - Propiedades: titulo (string), autor (string), paginas (number)
 * - Constructor con parametros abreviados (public en constructor)
 * - Metodo resumen(): string que retorne "{titulo} por {autor} ({paginas} paginas)"
 * - Metodo esLargo(): boolean (true si tiene mas de 300 paginas)
 *
 * @example
 * const libro = new Libro("El Quijote", "Cervantes", 863);
 * libro.resumen();   // "El Quijote por Cervantes (863 paginas)"
 * libro.esLargo();   // true
 */
export class Libro {
  constructor(
    public titulo: string,
    public autor: string,
    public paginas: number
  ) {
    // TODO: Implementar
  }

  resumen(): string {
    // TODO: Implementar
    return "";
  }

  esLargo(): boolean {
    // TODO: Implementar
    return false;
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Clase Contador
// ------------------------------------------------------------
/**
 * Crea una clase Contador con:
 * - Propiedad privada: valor (number, inicia en 0)
 * - Metodo incrementar(): void (suma 1 al valor)
 * - Metodo decrementar(): void (resta 1 al valor, minimo 0)
 * - Metodo obtenerValor(): number
 * - Metodo reiniciar(): void (pone el valor en 0)
 *
 * @example
 * const c = new Contador();
 * c.incrementar();
 * c.incrementar();
 * c.obtenerValor();  // 2
 * c.decrementar();
 * c.obtenerValor();  // 1
 * c.decrementar();
 * c.decrementar();
 * c.obtenerValor();  // 0  (no baja de 0)
 */
export class Contador {
  private valor: number;

  constructor() {
    this.valor = 0;
    // TODO: Implementar
  }

  incrementar(): void {
    // TODO: Implementar
  }

  decrementar(): void {
    // TODO: Implementar
  }

  obtenerValor(): number {
    // TODO: Implementar
    return 0;
  }

  reiniciar(): void {
    // TODO: Implementar
  }
}

// ------------------------------------------------------------
// Ejercicio 4: Clase Temperatura
// ------------------------------------------------------------
/**
 * Crea una clase Temperatura con:
 * - Propiedad privada: celsius (number)
 * - Constructor que reciba grados en celsius
 * - Metodo obtenerCelsius(): number
 * - Metodo obtenerFahrenheit(): number (formula: celsius * 9/5 + 32)
 * - Metodo obtenerKelvin(): number (formula: celsius + 273.15)
 * - Metodo toString(): string ("XX.X °C")
 *
 * @example
 * const temp = new Temperatura(100);
 * temp.obtenerCelsius();     // 100
 * temp.obtenerFahrenheit();  // 212
 * temp.obtenerKelvin();      // 373.15
 * temp.toString();           // "100.0 °C"
 */
export class Temperatura {
  private celsius: number;

  constructor(celsius: number) {
    this.celsius = celsius;
    // TODO: Implementar
  }

  obtenerCelsius(): number {
    // TODO: Implementar
    return 0;
  }

  obtenerFahrenheit(): number {
    // TODO: Implementar
    return 0;
  }

  obtenerKelvin(): number {
    // TODO: Implementar
    return 0;
  }

  toString(): string {
    // TODO: Implementar
    return "";
  }
}

// ------------------------------------------------------------
// Ejercicio 5: Clase ListaTareas
// ------------------------------------------------------------
/**
 * Crea una interfaz Tarea y una clase ListaTareas:
 *
 * Interfaz Tarea: { id: number, descripcion: string, completada: boolean }
 *
 * Clase ListaTareas:
 * - Propiedad privada: tareas (Tarea[])
 * - Metodo agregar(descripcion: string): void (id autoincremental, completada=false)
 * - Metodo completar(id: number): boolean (true si se encontro y marco, false si no existe)
 * - Metodo obtenerPendientes(): Tarea[]
 * - Metodo obtenerTodas(): Tarea[]
 *
 * @example
 * const lista = new ListaTareas();
 * lista.agregar("Estudiar TypeScript");
 * lista.agregar("Hacer ejercicios");
 * lista.completar(1);               // true
 * lista.obtenerPendientes().length;  // 1
 * lista.obtenerTodas().length;       // 2
 */
export interface Tarea {
  id: number;
  descripcion: string;
  completada: boolean;
}

export class ListaTareas {
  private tareas: Tarea[];
  private siguienteId: number;

  constructor() {
    this.tareas = [];
    this.siguienteId = 1;
    // TODO: Implementar
  }

  agregar(descripcion: string): void {
    // TODO: Implementar
  }

  completar(id: number): boolean {
    // TODO: Implementar
    return false;
  }

  obtenerPendientes(): Tarea[] {
    // TODO: Implementar
    return [];
  }

  obtenerTodas(): Tarea[] {
    // TODO: Implementar
    return [];
  }
}
