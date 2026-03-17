/**
 * Ejercicios - Arrays, Tuplas y Enums
 * Tema 05: Manipulacion de arrays tipados, tuplas y enums.
 */

/**
 * Recibe un array de numeros y retorna un nuevo array solo con los numeros pares.
 * Usa el metodo .filter().
 * @param nums - Array de numeros
 * @returns Array con solo los numeros pares
 */
export function filtrarPares(nums: number[]): number[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Recibe un array de strings y retorna un nuevo array con cada string
 * convertido a mayusculas. Usa el metodo .map().
 * @param textos - Array de strings
 * @returns Array con strings en mayusculas
 */
export function aMayusculas(textos: string[]): string[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Recibe un array de numeros y retorna su suma usando .reduce().
 * @param nums - Array de numeros
 * @returns La suma total
 */
export function sumarConReduce(nums: number[]): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Define un enum llamado DiaSemana con los 7 dias (Lunes=1...Domingo=7).
 * Recibe un valor del enum y retorna true si es fin de semana (Sabado o Domingo).
 * NOTA: El enum ya esta definido abajo, implementa la funcion.
 * @param dia - Un dia de la semana
 * @returns true si es fin de semana
 */
export enum DiaSemana {
  Lunes = 1,
  Martes,
  Miercoles,
  Jueves,
  Viernes,
  Sabado,
  Domingo,
}

export function esFinDeSemana(dia: DiaSemana): boolean {
  // TODO: implementa la logica
  return false;
}

/**
 * Recibe un array de numeros y retorna una tupla [minimo, maximo].
 * Si el array esta vacio, retorna [0, 0].
 * @param nums - Array de numeros
 * @returns Tupla con [minimo, maximo]
 */
export function minimoMaximo(nums: number[]): [number, number] {
  // TODO: implementa la logica
  return [0, 0];
}

function main(): void {
  console.log("pares:", filtrarPares([1, 2, 3, 4, 5, 6]));
  console.log("mayusculas:", aMayusculas(["hola", "mundo"]));
  console.log("suma:", sumarConReduce([1, 2, 3, 4, 5]));
  console.log("finDeSemana:", esFinDeSemana(DiaSemana.Sabado));
  console.log("minMax:", minimoMaximo([3, 1, 4, 1, 5, 9]));
}

main();
