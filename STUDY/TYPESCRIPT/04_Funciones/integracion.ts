/**
 * Integracion - Funciones
 * Tema 04: Ejercicio integrador que combina multiples conceptos de funciones.
 *
 * Escenario: Crea un mini-sistema de procesamiento de datos que use
 * funciones tipadas, callbacks, closures y rest parameters.
 */

/**
 * Recibe un valor y un array de funciones de transformacion.
 * Aplica las funciones en secuencia (pipeline) y retorna el resultado final.
 * Ejemplo: procesarPipeline(5, [(x) => x + 1, (x) => x * 2]) => 12
 * @param valor - Valor inicial
 * @param transformaciones - Array de funciones a aplicar en orden
 * @returns El valor despues de todas las transformaciones
 */
export function procesarPipeline(
  valor: number,
  transformaciones: Array<(x: number) => number>
): number {
  // TODO: implementa la logica
  return valor;
}

/**
 * Crea un "acumulador" que mantiene un registro de operaciones.
 * Retorna un objeto con dos metodos:
 * - aplicar(fn): aplica la funcion al valor actual y lo almacena
 * - obtenerValor(): retorna el valor actual
 * @param valorInicial - El valor con el que empieza el acumulador
 * @returns Objeto con metodos aplicar y obtenerValor
 */
export function crearAcumulador(valorInicial: number): {
  aplicar: (fn: (x: number) => number) => void;
  obtenerValor: () => number;
} {
  // TODO: implementa la logica usando closure
  return {
    aplicar: (fn: (x: number) => number) => {},
    obtenerValor: () => 0,
  };
}

function main(): void {
  console.log("pipeline:", procesarPipeline(5, [(x) => x + 1, (x) => x * 2]));
  const acum = crearAcumulador(10);
  acum.aplicar((x) => x + 5);
  acum.aplicar((x) => x * 2);
  console.log("acumulador:", acum.obtenerValor());
}

main();
