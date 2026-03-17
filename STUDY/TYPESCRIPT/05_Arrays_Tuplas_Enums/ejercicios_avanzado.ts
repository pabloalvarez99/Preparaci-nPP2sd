/**
 * Ejercicios avanzado - Arrays, Tuplas y Enums
 * Tema 05: Operaciones complejas con arrays, tuplas con tipos variados, enums avanzados.
 */

/**
 * Implementa una funcion que agrupe elementos de un array por una clave.
 * Recibe un array de strings y retorna un objeto donde cada clave es la primera
 * letra y el valor es un array de strings que empiezan con esa letra.
 * Ejemplo: agruparPorInicial(["ana", "alberto", "ben"]) => { a: ["ana", "alberto"], b: ["ben"] }
 * @param palabras - Array de strings
 * @returns Objeto agrupado por inicial
 */
export function agruparPorInicial(palabras: string[]): { [clave: string]: string[] } {
  // TODO: implementa la logica
  return {};
}

/**
 * Recibe un array de numeros y retorna el array rotado n posiciones a la derecha.
 * Ejemplo: rotar([1, 2, 3, 4, 5], 2) => [4, 5, 1, 2, 3]
 * @param arr - Array a rotar
 * @param n - Numero de posiciones a rotar
 * @returns Array rotado
 */
export function rotar(arr: number[], n: number): number[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Recibe dos arrays de numeros (ya ordenados) y los fusiona en un unico
 * array ordenado (merge sort step).
 * Ejemplo: fusionarOrdenados([1, 3, 5], [2, 4, 6]) => [1, 2, 3, 4, 5, 6]
 * @param a - Primer array ordenado
 * @param b - Segundo array ordenado
 * @returns Array fusionado y ordenado
 */
export function fusionarOrdenados(a: number[], b: number[]): number[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Recibe un array de tuplas [string, number, boolean] representando
 * [nombre, calificacion, aprobado] de estudiantes.
 * Retorna un array con los nombres de los estudiantes aprobados
 * que tengan calificacion >= 7, ordenados por calificacion descendente.
 * @param estudiantes - Array de tuplas de estudiantes
 * @returns Nombres de aprobados con nota >= 7, ordenados
 */
export function mejoresEstudiantes(
  estudiantes: [string, number, boolean][]
): string[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Implementa una funcion que convierta un enum numerico a un array de
 * tuplas [nombre, valor].
 * NOTA: En enums numericos, Object.keys incluye tanto los nombres como los valores.
 * Ejemplo: enumATuplas(Prioridad) => [["Baja", 0], ["Media", 1], ["Alta", 2], ["Critica", 3]]
 */
export enum Prioridad {
  Baja,
  Media,
  Alta,
  Critica,
}

export function enumATuplas(enumObj: any): [string, number][] {
  // TODO: implementa la logica
  return [];
}

function main(): void {
  console.log("agrupar:", agruparPorInicial(["ana", "alberto", "ben", "beatriz"]));
  console.log("rotar:", rotar([1, 2, 3, 4, 5], 2));
  console.log("fusionar:", fusionarOrdenados([1, 3, 5], [2, 4, 6]));
  console.log("mejores:", mejoresEstudiantes([
    ["Ana", 9, true], ["Luis", 5, false], ["Maria", 8, true], ["Pedro", 6, true]
  ]));
  console.log("enumTuplas:", enumATuplas(Prioridad));
}

main();
