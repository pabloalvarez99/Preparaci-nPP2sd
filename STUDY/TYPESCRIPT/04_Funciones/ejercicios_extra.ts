/**
 * Ejercicios extra - Funciones
 * Tema 04: Practica adicional con funciones tipadas en TypeScript.
 */

/**
 * Recibe una funcion y un valor, aplica la funcion dos veces sobre el valor.
 * Ejemplo: aplicarDosVeces((x) => x + 1, 5) => 7
 * @param fn - Funcion a aplicar
 * @param valor - Valor inicial
 * @returns Resultado de aplicar fn dos veces
 */
export function aplicarDosVeces(fn: (x: number) => number, valor: number): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Implementa curry para suma: recibe un numero y retorna una funcion
 * que espera otro numero para sumarlos.
 * Ejemplo: const suma5 = currySuma(5); suma5(3) => 8
 * @param a - Primer sumando
 * @returns Funcion que recibe el segundo sumando y retorna la suma
 */
export function currySuma(a: number): (b: number) => number {
  // TODO: implementa la logica
  return (b: number) => 0;
}

/**
 * Recibe una funcion fn, un valor inicial x, y un predicado.
 * Aplica fn repetidamente sobre x hasta que el predicado retorne true
 * o se alcancen maxIter iteraciones.
 * @param fn - Funcion a aplicar iterativamente
 * @param x - Valor inicial
 * @param predicado - Condicion de parada
 * @param maxIter - Maximo de iteraciones (por defecto 100)
 * @returns El valor final despues de las aplicaciones
 */
export function aplicarHasta(
  fn: (x: number) => number,
  x: number,
  predicado: (x: number) => boolean,
  maxIter: number = 100
): number {
  // TODO: implementa la logica
  return x;
}

/**
 * Recibe un numero n y calcula su factorial de forma recursiva.
 * Usa memoizacion para optimizar llamadas repetidas.
 * @param n - Numero para calcular factorial
 * @param memo - Cache de resultados (no lo pasa el usuario)
 * @returns El factorial de n
 */
export function factorialMemo(n: number, memo: { [k: number]: number } = {}): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Recibe un array de strings y una funcion de transformacion.
 * Retorna un nuevo array donde cada string ha sido transformado
 * y los resultados vacios han sido eliminados.
 * @param textos - Array de strings
 * @param transformar - Funcion que transforma cada string
 * @returns Array filtrado y transformado
 */
export function transformarYFiltrar(
  textos: string[],
  transformar: (s: string) => string
): string[] {
  // TODO: implementa la logica
  return [];
}

function main(): void {
  console.log("aplicarDosVeces:", aplicarDosVeces((x) => x * 2, 3));
  const suma10 = currySuma(10);
  console.log("currySuma:", suma10(5));
  console.log("aplicarHasta:", aplicarHasta((x) => x * 2, 1, (x) => x > 100));
  console.log("factorial:", factorialMemo(6));
  console.log("transformar:", transformarYFiltrar(
    ["  hola  ", "", "  mundo  ", ""],
    (s) => s.trim()
  ));
}

main();
