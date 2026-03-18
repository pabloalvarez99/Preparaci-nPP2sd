/**
 * Ejercicios extra - Arrays, Tuplas y Enums (SOLUCION)
 * Tema 05: Practica adicional con arrays, tuplas y enums.
 */

/**
 * Recibe un array de numeros y retorna la mediana.
 * La mediana es el valor central del array ordenado.
 * Si tiene longitud par, es el promedio de los dos centrales.
 * Si esta vacio, retorna 0.
 * @param nums - Array de numeros
 * @returns La mediana
 */
export function mediana(nums: number[]): number {
  if (nums.length === 0) return 0;
  const sorted = [...nums].sort((a, b) => a - b);
  const mid = Math.floor(sorted.length / 2);
  if (sorted.length % 2 === 0) {
    return (sorted[mid - 1] + sorted[mid]) / 2;
  }
  return sorted[mid];
}

/**
 * Recibe un array de numeros y retorna un array de tuplas [indice, valor]
 * similar a enumerate en Python.
 * Ejemplo: enumerar([10, 20, 30]) => [[0, 10], [1, 20], [2, 30]]
 * @param arr - Array de numeros
 * @returns Array de tuplas [indice, valor]
 */
export function enumerar(arr: number[]): [number, number][] {
  return arr.map((val, idx) => [idx, val]);
}

/**
 * Recibe dos arrays de numeros y retorna un array con los elementos
 * que estan en ambos arrays (interseccion), sin duplicados.
 * Ejemplo: interseccion([1, 2, 3, 2], [2, 3, 4]) => [2, 3]
 * @param a - Primer array
 * @param b - Segundo array
 * @returns Array con elementos comunes
 */
export function interseccion(a: number[], b: number[]): number[] {
  const setB = new Set(b);
  return [...new Set(a)].filter((n) => setB.has(n));
}

/**
 * Recibe un array de numeros y retorna un array de tuplas agrupando
 * elementos consecutivos iguales con su cuenta.
 * Ejemplo: agruparConsecutivos([1, 1, 2, 2, 2, 3]) => [[1, 2], [2, 3], [3, 1]]
 * @param nums - Array de numeros
 * @returns Array de tuplas [valor, cuenta]
 */
export function agruparConsecutivos(nums: number[]): [number, number][] {
  if (nums.length === 0) return [];
  const resultado: [number, number][] = [];
  let actual = nums[0];
  let cuenta = 1;
  for (let i = 1; i < nums.length; i++) {
    if (nums[i] === actual) {
      cuenta++;
    } else {
      resultado.push([actual, cuenta]);
      actual = nums[i];
      cuenta = 1;
    }
  }
  resultado.push([actual, cuenta]);
  return resultado;
}

/**
 * Dado un enum de permisos (definido abajo), recibe un array de permisos
 * y retorna true si el array contiene Permiso.Admin o si contiene
 * tanto Permiso.Leer como Permiso.Escribir.
 */
export enum Permiso {
  Leer = "LEER",
  Escribir = "ESCRIBIR",
  Eliminar = "ELIMINAR",
  Admin = "ADMIN",
}

export function tieneAccesoCompleto(permisos: Permiso[]): boolean {
  if (permisos.includes(Permiso.Admin)) return true;
  return permisos.includes(Permiso.Leer) && permisos.includes(Permiso.Escribir);
}

function main(): void {
  console.log("mediana:", mediana([3, 1, 4, 1, 5]));
  console.log("enumerar:", enumerar([10, 20, 30]));
  console.log("interseccion:", interseccion([1, 2, 3, 2], [2, 3, 4]));
  console.log("consecutivos:", agruparConsecutivos([1, 1, 2, 2, 2, 3]));
  console.log("acceso:", tieneAccesoCompleto([Permiso.Leer, Permiso.Escribir]));
}

main();
