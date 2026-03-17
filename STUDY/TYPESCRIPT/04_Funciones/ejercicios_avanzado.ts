/**
 * Ejercicios avanzado - Funciones
 * Tema 04: Overloads, generics basicos en funciones, closures, recursion tipada.
 */

/**
 * Implementa una funcion con sobrecarga (overload):
 * - Si recibe un string, retorna su longitud (number).
 * - Si recibe un number, retorna su representacion como string.
 * Debes declarar las firmas de sobrecarga y luego la implementacion.
 */
export function convertir(valor: string): number;
export function convertir(valor: number): string;
export function convertir(valor: string | number): number | string {
  // TODO: implementa la logica segun el tipo de valor
  return "" as any;
}

/**
 * Recibe un numero n y retorna el n-esimo numero de Fibonacci
 * usando recursion con memoizacion.
 * fib(0)=0, fib(1)=1, fib(n)=fib(n-1)+fib(n-2)
 * @param n - Posicion en la secuencia de Fibonacci
 * @param memo - Objeto de cache (no lo pasa el usuario)
 * @returns El n-esimo numero de Fibonacci
 */
export function fibonacci(n: number, memo: { [k: number]: number } = {}): number {
  // TODO: implementa fibonacci con memoizacion
  return 0;
}

/**
 * Retorna una funcion contador. Cada vez que se llama la funcion retornada,
 * incrementa y retorna el valor actual del contador.
 * Ejemplo: const c = crearContador(); c() => 1; c() => 2; c() => 3;
 * @returns Funcion que incrementa y retorna el contador
 */
export function crearContador(): () => number {
  // TODO: usa closure para mantener el estado
  return () => 0;
}

/**
 * Recibe una funcion y un valor por defecto. Retorna una nueva funcion
 * que ejecuta la original dentro de un try-catch: si falla, retorna el default.
 * @param fn - La funcion a envolver
 * @param valorDefecto - Valor a retornar si fn lanza un error
 * @returns Funcion segura que nunca lanza excepciones
 */
export function envolverSeguro<T>(
  fn: (...args: any[]) => T,
  valorDefecto: T
): (...args: any[]) => T {
  // TODO: implementa la logica
  return (...args: any[]) => valorDefecto;
}

/**
 * Recibe un array de funciones y las compone de izquierda a derecha.
 * Ejemplo: pipeline([f, g, h])(x) equivale a h(g(f(x)))
 * @param funciones - Array de funciones a componer
 * @returns Funcion que aplica todas las funciones en orden
 */
export function pipeline(
  funciones: Array<(x: number) => number>
): (x: number) => number {
  // TODO: implementa la logica
  return (x: number) => x;
}

function main(): void {
  console.log("convertir string:", convertir("hola"));
  console.log("convertir number:", convertir(42));
  console.log("fibonacci:", fibonacci(10));
  const contador = crearContador();
  console.log("contador:", contador(), contador(), contador());
  const segura = envolverSeguro(() => JSON.parse("invalid"), {});
  console.log("segura:", segura());
  const tuberia = pipeline([(x) => x + 1, (x) => x * 2, (x) => x - 3]);
  console.log("pipeline:", tuberia(5));
}

main();
