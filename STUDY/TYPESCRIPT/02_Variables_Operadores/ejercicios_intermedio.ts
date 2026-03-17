/**
 * Ejercicios intermedio - Variables y Operadores
 * Nivel: Intermedio
 * Practica con inferencia de tipos, typeof, operadores logicos y narrowing.
 */

/**
 * Recibe un valor de tipo string | number.
 * Si es string, retorna su longitud. Si es number, retorna el doble.
 * Usa typeof para el narrowing (estrechamiento de tipo).
 * Ejemplo: procesarValor("hola") => 4, procesarValor(5) => 10
 */
function procesarValor(valor: string | number): number {
  // TODO: usa typeof para determinar el tipo y actuar en consecuencia
  return 0;
}

/**
 * Recibe tres booleanos (a, b, c) y retorna true si al menos dos son true.
 * Usa operadores logicos (&& y ||).
 * Ejemplo: alMenosDos(true, false, true) => true, alMenosDos(true, false, false) => false
 */
function alMenosDos(a: boolean, b: boolean, c: boolean): boolean {
  // TODO: usa operadores logicos para verificar la condicion
  return false;
}

/**
 * Recibe un valor que puede ser string, number, boolean o null.
 * Retorna una descripcion con typeof y manejo del caso null.
 * Formato: "{valor} es de tipo {tipo}"
 * Para null: "null es de tipo null" (typeof null es "object", pero queremos "null")
 * Ejemplo: tipoDetallado(42) => "42 es de tipo number"
 * Ejemplo: tipoDetallado(null) => "null es de tipo null"
 */
function tipoDetallado(valor: string | number | boolean | null): string {
  // TODO: maneja el caso especial de null y usa typeof para el resto
  return "";
}

/**
 * Recibe un string con un operador (+, -, *, /) y dos numeros.
 * Retorna el resultado de aplicar el operador a los dos numeros.
 * Si el operador no es valido, retorna NaN.
 * Ejemplo: calcular("+", 10, 5) => 15, calcular("/", 10, 2) => 5
 */
function calcular(operador: string, a: number, b: number): number {
  // TODO: usa comparaciones para determinar el operador y calcular
  return NaN;
}

/**
 * Recibe un numero y retorna un string con su representacion en diferentes bases.
 * Formato: "decimal: {d}, binario: {b}, hexadecimal: {h}"
 * Usa .toString(base) para convertir.
 * Ejemplo: representarBases(255) => "decimal: 255, binario: 11111111, hexadecimal: ff"
 */
function representarBases(num: number): string {
  // TODO: usa toString con diferentes bases y template literals
  return "";
}

// --- Main ---
function main(): void {
  console.log("Procesar 'hola':", procesarValor("hola"));
  console.log("Procesar 5:", procesarValor(5));
  console.log("Al menos dos (T, F, T):", alMenosDos(true, false, true));
  console.log("Al menos dos (T, F, F):", alMenosDos(true, false, false));
  console.log("Tipo detallado (42):", tipoDetallado(42));
  console.log("Tipo detallado (null):", tipoDetallado(null));
  console.log("Calcular ('+', 10, 5):", calcular("+", 10, 5));
  console.log("Calcular ('/', 10, 2):", calcular("/", 10, 2));
  console.log("Representar bases (255):", representarBases(255));
}

main();
