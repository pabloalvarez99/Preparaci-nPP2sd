// ============================================================
// 08_Generics - Ejercicios Generales
// Tema: Funciones genericas, clases genericas, interfaces genericas
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Funcion generica - envolverEnArray
// ------------------------------------------------------------
/**
 * Crea una funcion generica que envuelva cualquier valor en un array:
 * - Si el valor ya es un array, lo retorna tal cual
 * - Si no es un array, lo envuelve en uno
 *
 * @param valor - Un valor de tipo T o un array de T
 * @returns Un array de T
 *
 * @example
 * envolverEnArray(5);         // [5]
 * envolverEnArray("hola");    // ["hola"]
 * envolverEnArray([1, 2, 3]); // [1, 2, 3]
 */
export function envolverEnArray<T>(valor: T | T[]): T[] {
  // TODO: Implementar
  return [];
}

// ------------------------------------------------------------
// Ejercicio 2: Clase generica - Par
// ------------------------------------------------------------
/**
 * Crea una clase generica Par que almacene dos valores de tipos diferentes:
 * - Constructor: recibe primero (T) y segundo (U)
 * - Metodo obtenerPrimero(): T
 * - Metodo obtenerSegundo(): U
 * - Metodo intercambiar(): Par<U, T> (retorna nuevo Par con los valores intercambiados)
 * - Metodo toString(): string => "({primero}, {segundo})"
 *
 * @example
 * const par = new Par<string, number>("edad", 25);
 * par.obtenerPrimero();    // "edad"
 * par.obtenerSegundo();    // 25
 * const inv = par.intercambiar();  // Par<number, string>(25, "edad")
 */
export class Par<T, U> {
  constructor(private primero: T, private segundo: U) {
    // TODO: Implementar
  }

  obtenerPrimero(): T {
    // TODO: Implementar
    return this.primero;
  }

  obtenerSegundo(): U {
    // TODO: Implementar
    return this.segundo;
  }

  intercambiar(): Par<U, T> {
    // TODO: Implementar
    return new Par(this.segundo, this.primero);
  }

  toString(): string {
    // TODO: Implementar
    return "";
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Funcion generica con restriccion - buscarMaximo
// ------------------------------------------------------------
/**
 * Crea una funcion generica que encuentre el elemento maximo en un array.
 * El tipo T debe tener un metodo o propiedad que permita comparacion.
 * Usa una restriccion: T debe tener una propiedad 'valor' de tipo number.
 *
 * Interfaz ConValor: { valor: number }
 *
 * @param items - Array de elementos que tengan propiedad 'valor'
 * @returns El elemento con el mayor 'valor', o undefined si el array esta vacio
 *
 * @example
 * const productos = [
 *   { nombre: "A", valor: 10 },
 *   { nombre: "B", valor: 30 },
 *   { nombre: "C", valor: 20 }
 * ];
 * buscarMaximo(productos); // { nombre: "B", valor: 30 }
 */
export interface ConValor {
  valor: number;
}

export function buscarMaximo<T extends ConValor>(items: T[]): T | undefined {
  // TODO: Implementar
  return undefined;
}

// ------------------------------------------------------------
// Ejercicio 4: Interfaz generica - Resultado
// ------------------------------------------------------------
/**
 * Crea una interfaz generica Resultado que represente el resultado de una operacion
 * que puede tener exito o fallar, y funciones auxiliares:
 *
 * Interfaz Resultado<T, E = string>:
 * - exito: boolean
 * - datos?: T (presente si exito es true)
 * - error?: E (presente si exito es false)
 *
 * Funcion crearExito<T>(datos: T): Resultado<T>
 * Funcion crearError<T, E = string>(error: E): Resultado<T, E>
 * Funcion esExito<T>(resultado: Resultado<T>): boolean
 *
 * @example
 * const ok = crearExito<number>(42);
 * ok.exito;   // true
 * ok.datos;   // 42
 *
 * const err = crearError<number>("No encontrado");
 * err.exito;  // false
 * err.error;  // "No encontrado"
 */
export interface Resultado<T, E = string> {
  exito: boolean;
  datos?: T;
  error?: E;
}

export function crearExito<T>(datos: T): Resultado<T> {
  // TODO: Implementar
  return { exito: false };
}

export function crearError<T, E = string>(error: E): Resultado<T, E> {
  // TODO: Implementar
  return { exito: false };
}

export function esExito<T>(resultado: Resultado<T>): boolean {
  // TODO: Implementar
  return false;
}

// ------------------------------------------------------------
// Ejercicio 5: Clase generica - Cola (Queue)
// ------------------------------------------------------------
/**
 * Implementa una cola generica (FIFO - First In, First Out):
 *
 * Clase Cola<T>:
 * - Propiedad privada: elementos (T[])
 * - Metodo encolar(elemento: T): void (agrega al final)
 * - Metodo desencolar(): T | undefined (retira y retorna el primero)
 * - Metodo frente(): T | undefined (ve el primero sin retirarlo)
 * - Getter tamanio: number
 * - Getter estaVacia: boolean
 * - Metodo toArray(): T[] (retorna copia del array)
 *
 * @example
 * const cola = new Cola<string>();
 * cola.encolar("A");
 * cola.encolar("B");
 * cola.encolar("C");
 * cola.desencolar();   // "A"
 * cola.frente();       // "B"
 * cola.tamanio;        // 2
 */
export class Cola<T> {
  private elementos: T[];

  constructor() {
    this.elementos = [];
    // TODO: Implementar
  }

  encolar(elemento: T): void {
    // TODO: Implementar
  }

  desencolar(): T | undefined {
    // TODO: Implementar
    return undefined;
  }

  frente(): T | undefined {
    // TODO: Implementar
    return undefined;
  }

  get tamanio(): number {
    // TODO: Implementar
    return 0;
  }

  get estaVacia(): boolean {
    // TODO: Implementar
    return true;
  }

  toArray(): T[] {
    // TODO: Implementar
    return [];
  }
}
