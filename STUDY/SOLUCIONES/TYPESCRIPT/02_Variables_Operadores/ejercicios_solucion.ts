/**
 * SOLUCION - Ejercicios - Variables y Operadores
 * Completa los TODOs y ejecuta este archivo con: ts-node ejercicios.ts
 */

/**
 * Recibe un precio y un porcentaje de descuento.
 * Retorna el precio final despues de aplicar el descuento.
 * Ejemplo: aplicarDescuento(100, 20) => 80  (20% de descuento sobre 100)
 */
function aplicarDescuento(precio: number, porcentaje: number): number {
  return precio - (precio * porcentaje) / 100;
}

/**
 * Recibe nombre y apellido, y retorna un saludo usando template literals.
 * Formato: "Bienvenido/a, {nombre} {apellido}!"
 * Ejemplo: crearSaludo("Ana", "Garcia") => "Bienvenido/a, Ana Garcia!"
 */
function crearSaludo(nombre: string, apellido: string): string {
  return `Bienvenido/a, ${nombre} ${apellido}!`;
}

/**
 * Recibe dos numeros y retorna true si el primero es divisible por el segundo.
 * Usa el operador modulo (%).
 * Ejemplo: esDivisible(10, 5) => true, esDivisible(10, 3) => false
 */
function esDivisible(a: number, b: number): boolean {
  return a % b === 0;
}

/**
 * Recibe un valor de cualquier tipo y retorna un string describiendo
 * su tipo y valor usando typeof y template literals.
 * Formato: "Tipo: {typeof}, Valor: {valor}"
 * Ejemplo: describirVariable(42) => "Tipo: number, Valor: 42"
 */
function describirVariable(valor: any): string {
  return `Tipo: ${typeof valor}, Valor: ${valor}`;
}

/**
 * Recibe tres numeros y retorna el mayor de los tres.
 * Usa operadores de comparacion (no uses Math.max).
 * Ejemplo: mayorDeTres(3, 7, 5) => 7
 */
function mayorDeTres(a: number, b: number, c: number): number {
  if (a >= b && a >= c) return a;
  if (b >= a && b >= c) return b;
  return c;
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
