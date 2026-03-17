/**
 * Ejercicios - Funciones
 * Tema 04: Declaraciones de funciones, arrow functions, tipos de parametros y retorno.
 */

/**
 * Recibe un texto y un numero, retorna el texto repetido n veces
 * separado por un espacio.
 * Ejemplo: repetirTexto("hola", 3) => "hola hola hola"
 * @param texto - El texto a repetir
 * @param veces - Cuantas veces repetir
 * @returns El texto repetido separado por espacios
 */
export function repetirTexto(texto: string, veces: number): string {
  // TODO: implementa la logica
  return "";
}

/**
 * Recibe un array de numeros y retorna un objeto con el minimo, maximo y promedio.
 * Si el array esta vacio, retorna { min: 0, max: 0, promedio: 0 }.
 * @param nums - Array de numeros
 * @returns Objeto con min, max y promedio
 */
export function estadisticas(nums: number[]): { min: number; max: number; promedio: number } {
  // TODO: implementa la logica
  return { min: 0, max: 0, promedio: 0 };
}

/**
 * Recibe dos numeros y retorna el resultado de dividirlos.
 * Si el divisor es 0, retorna null.
 * @param a - Dividendo
 * @param b - Divisor
 * @returns Resultado de la division o null
 */
export function dividirSeguro(a: number, b: number): number | null {
  // TODO: implementa la logica
  return null;
}

/**
 * Recibe un texto y retorna true si es un palindromo (ignorando mayusculas y espacios).
 * Ejemplo: esPalindromo("Anita lava la tina") => true
 * @param texto - El texto a verificar
 * @returns true si es palindromo, false en caso contrario
 */
export function esPalindromo(texto: string): boolean {
  // TODO: implementa la logica
  return false;
}

/**
 * Recibe un array de strings y retorna un objeto donde cada clave es una palabra
 * y el valor es cuantas veces aparece.
 * Ejemplo: contarPalabras(["hola", "mundo", "hola"]) => { hola: 2, mundo: 1 }
 * @param palabras - Array de palabras
 * @returns Objeto con el conteo de cada palabra
 */
export function contarPalabras(palabras: string[]): { [clave: string]: number } {
  // TODO: implementa la logica
  return {};
}

function main(): void {
  console.log("repetir:", repetirTexto("hola", 3));
  console.log("stats:", estadisticas([1, 2, 3, 4, 5]));
  console.log("dividir:", dividirSeguro(10, 0));
  console.log("palindromo:", esPalindromo("Anita lava la tina"));
  console.log("contar:", contarPalabras(["hola", "mundo", "hola"]));
}

main();
