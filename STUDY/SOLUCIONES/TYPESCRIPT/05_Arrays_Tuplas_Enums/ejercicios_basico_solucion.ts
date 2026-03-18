/**
 * Ejercicios basico - Arrays, Tuplas y Enums (SOLUCION)
 * Tema 05: Operaciones basicas con arrays tipados y tuplas.
 */

/**
 * Recibe un array de numeros y retorna el primer elemento.
 * Si el array esta vacio, retorna 0.
 * @param nums - Array de numeros
 * @returns El primer elemento o 0
 */
export function primerElemento(nums: number[]): number {
  return nums.length > 0 ? nums[0] : 0;
}

/**
 * Recibe un array de strings y retorna la cantidad de elementos.
 * @param items - Array de strings
 * @returns La longitud del array
 */
export function contarElementos(items: string[]): number {
  return items.length;
}

/**
 * Recibe un array de numeros y un numero a buscar.
 * Retorna true si el numero esta en el array, false si no.
 * @param nums - Array de numeros
 * @param buscar - Numero a buscar
 * @returns true si el numero existe en el array
 */
export function contiene(nums: number[], buscar: number): boolean {
  return nums.includes(buscar);
}

/**
 * Recibe un nombre (string) y una edad (number), retorna una tupla
 * con ambos valores en ese orden: [nombre, edad].
 * @param nombre - El nombre de la persona
 * @param edad - La edad de la persona
 * @returns Tupla [nombre, edad]
 */
export function crearTuplaPersona(nombre: string, edad: number): [string, number] {
  return [nombre, edad];
}

/**
 * Recibe dos arrays de numeros y retorna un nuevo array que contenga
 * todos los elementos de ambos (concatenados).
 * @param a - Primer array
 * @param b - Segundo array
 * @returns Array concatenado
 */
export function concatenarArrays(a: number[], b: number[]): number[] {
  return [...a, ...b];
}

function main(): void {
  console.log("primero:", primerElemento([10, 20, 30]));
  console.log("contar:", contarElementos(["a", "b", "c"]));
  console.log("contiene:", contiene([1, 2, 3], 2));
  console.log("tupla:", crearTuplaPersona("Ana", 25));
  console.log("concat:", concatenarArrays([1, 2], [3, 4]));
}

main();
