/**
 * Ejercicios basico - Funciones
 * Tema 04: Funciones simples con tipos de parametros y retorno.
 */

/**
 * Recibe dos numeros y retorna su suma.
 * @param a - Primer numero
 * @param b - Segundo numero
 * @returns La suma de a y b
 */
export function sumar(a: number, b: number): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Recibe un nombre y un saludo opcional (por defecto "Hola").
 * Retorna el saludo completo.
 * Ejemplo: saludar("Ana") => "Hola, Ana!"
 * Ejemplo: saludar("Ana", "Buenos dias") => "Buenos dias, Ana!"
 * @param nombre - El nombre de la persona
 * @param saludo - El saludo a usar (por defecto "Hola")
 * @returns El mensaje de saludo
 */
export function saludar(nombre: string, saludo: string = "Hola"): string {
  // TODO: implementa la logica
  return "";
}

/**
 * Recibe un numero y retorna true si es par, false si es impar.
 * @param n - El numero a evaluar
 * @returns true si es par, false si es impar
 */
export function esPar(n: number): boolean {
  // TODO: implementa la logica
  return false;
}

/**
 * Recibe un array de numeros y retorna el mayor.
 * Si el array esta vacio, retorna 0.
 * @param nums - Array de numeros
 * @returns El numero mayor del array
 */
export function encontrarMayor(nums: number[]): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Funcion void que imprime por consola "Hola, TypeScript!" seguido
 * del mensaje recibido. No retorna nada.
 * @param mensaje - Mensaje adicional a imprimir
 */
export function imprimirMensaje(mensaje: string): void {
  // TODO: implementa la logica (usa console.log)
}

function main(): void {
  console.log("sumar:", sumar(3, 5));
  console.log("saludar:", saludar("Ana"));
  console.log("saludar2:", saludar("Ana", "Buenos dias"));
  console.log("esPar:", esPar(4));
  console.log("mayor:", encontrarMayor([1, 5, 3, 9, 2]));
  imprimirMensaje("Empezamos!");
}

main();
