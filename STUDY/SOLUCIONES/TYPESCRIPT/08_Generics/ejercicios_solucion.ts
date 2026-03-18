// ============================================================
// 08_Generics - Ejercicios Generales - SOLUCION
// Tema: Funciones genericas, clases genericas, interfaces genericas
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Funcion generica - envolverEnArray
// ------------------------------------------------------------
export function envolverEnArray<T>(valor: T | T[]): T[] {
  if (Array.isArray(valor)) {
    return valor;
  }
  return [valor];
}

// ------------------------------------------------------------
// Ejercicio 2: Clase generica - Par
// ------------------------------------------------------------
export class Par<T, U> {
  constructor(private primero: T, private segundo: U) {}

  obtenerPrimero(): T {
    return this.primero;
  }

  obtenerSegundo(): U {
    return this.segundo;
  }

  intercambiar(): Par<U, T> {
    return new Par(this.segundo, this.primero);
  }

  toString(): string {
    return `(${this.primero}, ${this.segundo})`;
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Funcion generica con restriccion - buscarMaximo
// ------------------------------------------------------------
export interface ConValor {
  valor: number;
}

export function buscarMaximo<T extends ConValor>(items: T[]): T | undefined {
  if (items.length === 0) return undefined;
  return items.reduce((max, item) => (item.valor > max.valor ? item : max), items[0]);
}

// ------------------------------------------------------------
// Ejercicio 4: Interfaz generica - Resultado
// ------------------------------------------------------------
export interface Resultado<T, E = string> {
  exito: boolean;
  datos?: T;
  error?: E;
}

export function crearExito<T>(datos: T): Resultado<T> {
  return { exito: true, datos };
}

export function crearError<T, E = string>(error: E): Resultado<T, E> {
  return { exito: false, error };
}

export function esExito<T>(resultado: Resultado<T>): boolean {
  return resultado.exito;
}

// ------------------------------------------------------------
// Ejercicio 5: Clase generica - Cola (Queue)
// ------------------------------------------------------------
export class Cola<T> {
  private elementos: T[];

  constructor() {
    this.elementos = [];
  }

  encolar(elemento: T): void {
    this.elementos.push(elemento);
  }

  desencolar(): T | undefined {
    return this.elementos.shift();
  }

  frente(): T | undefined {
    return this.elementos[0];
  }

  get tamanio(): number {
    return this.elementos.length;
  }

  get estaVacia(): boolean {
    return this.elementos.length === 0;
  }

  toArray(): T[] {
    return [...this.elementos];
  }
}
