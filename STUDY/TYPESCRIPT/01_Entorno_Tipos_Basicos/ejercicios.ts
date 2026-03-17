/**
 * Ejercicios - Entorno y Tipos Basicos
 * Completa los TODOs y ejecuta este archivo con: ts-node ejercicios.ts
 */

/**
 * Devuelve un saludo con el nombre recibido.
 * El resultado debe ser un string con el formato: "Hola, {nombre}!"
 * Ejemplo: saludar("Ana") => "Hola, Ana!"
 */
function saludar(nombre: string): string {
  // TODO: retorna el saludo con el nombre
  return "";
}

/**
 * Recibe dos numeros y retorna su suma.
 * Ambos parametros y el retorno deben ser de tipo number.
 * Ejemplo: sumar(3, 5) => 8
 */
function sumar(a: number, b: number): number {
  // TODO: retorna la suma de a y b
  return 0;
}

/**
 * Recibe una edad (number) y retorna true si es mayor o igual a 18.
 * El retorno debe ser de tipo boolean.
 * Ejemplo: esMayorDeEdad(20) => true, esMayorDeEdad(15) => false
 */
function esMayorDeEdad(edad: number): boolean {
  // TODO: retorna true si edad >= 18
  return false;
}

/**
 * Retorna el tipo de dato del valor recibido como string.
 * Usa el operador typeof de JavaScript.
 * Ejemplo: obtenerTipo("hola") => "string", obtenerTipo(42) => "number"
 */
function obtenerTipo(valor: any): string {
  // TODO: retorna typeof del valor
  return "";
}

/**
 * Funcion que no retorna nada (void).
 * Debe imprimir por consola el mensaje recibido.
 * Ejemplo: imprimirMensaje("test") => imprime "test" en consola
 */
function imprimirMensaje(mensaje: string): void {
  // TODO: imprime el mensaje por consola
}

// --- Main ---
function main(): void {
  console.log(saludar("Mundo"));
  console.log("Suma:", sumar(3, 5));
  console.log("Mayor de edad (20):", esMayorDeEdad(20));
  console.log("Tipo de 'hola':", obtenerTipo("hola"));
  imprimirMensaje("Este es un mensaje de prueba");
}

main();
