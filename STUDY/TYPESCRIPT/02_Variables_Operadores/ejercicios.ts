/**
 * Ejercicios - Variables y Operadores
 * Completa los TODOs y ejecuta este archivo con: ts-node ejercicios.ts
 */

/**
 * Recibe un precio y un porcentaje de descuento.
 * Retorna el precio final despues de aplicar el descuento.
 * Ejemplo: aplicarDescuento(100, 20) => 80  (20% de descuento sobre 100)
 */
function aplicarDescuento(precio: number, porcentaje: number): number {
  // TODO: calcula el precio con el descuento aplicado
  return 0;
}

/**
 * Recibe nombre y apellido, y retorna un saludo usando template literals.
 * Formato: "Bienvenido/a, {nombre} {apellido}!"
 * Ejemplo: crearSaludo("Ana", "Garcia") => "Bienvenido/a, Ana Garcia!"
 */
function crearSaludo(nombre: string, apellido: string): string {
  // TODO: usa template literals (backticks) para crear el saludo
  return "";
}

/**
 * Recibe dos numeros y retorna true si el primero es divisible por el segundo.
 * Usa el operador modulo (%).
 * Ejemplo: esDivisible(10, 5) => true, esDivisible(10, 3) => false
 */
function esDivisible(a: number, b: number): boolean {
  // TODO: usa el operador % para verificar divisibilidad
  return false;
}

/**
 * Recibe un valor de cualquier tipo y retorna un string describiendo
 * su tipo y valor usando typeof y template literals.
 * Formato: "Tipo: {typeof}, Valor: {valor}"
 * Ejemplo: describirVariable(42) => "Tipo: number, Valor: 42"
 */
function describirVariable(valor: any): string {
  // TODO: usa typeof y template literals
  return "";
}

/**
 * Recibe tres numeros y retorna el mayor de los tres.
 * Usa operadores de comparacion (no uses Math.max).
 * Ejemplo: mayorDeTres(3, 7, 5) => 7
 */
function mayorDeTres(a: number, b: number, c: number): number {
  // TODO: compara los tres numeros y retorna el mayor
  return 0;
}

// --- Main ---
function main(): void {
  console.log("Descuento:", aplicarDescuento(100, 20));
  console.log("Saludo:", crearSaludo("Ana", "Garcia"));
  console.log("10 divisible por 5:", esDivisible(10, 5));
  console.log("10 divisible por 3:", esDivisible(10, 3));
  console.log("Describir 42:", describirVariable(42));
  console.log("Mayor de (3, 7, 5):", mayorDeTres(3, 7, 5));
}

main();
