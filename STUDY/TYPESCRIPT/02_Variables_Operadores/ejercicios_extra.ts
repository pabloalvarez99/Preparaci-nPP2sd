/**
 * Ejercicios extra - Variables y Operadores
 * Ejercicios adicionales para reforzar variables y operadores.
 */

/**
 * Recibe un numero de anio y retorna true si es bisiesto.
 * Un anio es bisiesto si: es divisible por 4 Y (no es divisible por 100 O es divisible por 400).
 * Usa operadores logicos y aritmeticos.
 * Ejemplo: esBisiesto(2024) => true, esBisiesto(1900) => false, esBisiesto(2000) => true
 */
function esBisiesto(anio: number): boolean {
  // TODO: aplica las reglas de anio bisiesto con operadores logicos
  return false;
}

/**
 * Recibe una nota numerica (0-100) y retorna la calificacion como string.
 * - 90-100: "Sobresaliente"
 * - 70-89: "Notable"
 * - 50-69: "Aprobado"
 * - 0-49: "Suspenso"
 * Usa el operador ternario o comparaciones.
 * Ejemplo: calificar(95) => "Sobresaliente", calificar(45) => "Suspenso"
 */
function calificar(nota: number): string {
  // TODO: determina la calificacion segun el rango
  return "";
}

/**
 * Recibe dos strings y retorna true si uno es el reverso del otro.
 * Ejemplo: esReverso("hola", "aloh") => true, esReverso("abc", "xyz") => false
 */
function esReverso(a: string, b: string): boolean {
  // TODO: invierte uno de los strings y compara
  return false;
}

/**
 * Recibe un string y retorna un objeto con estadisticas basicas:
 * - longitud: numero de caracteres
 * - palabras: numero de palabras (separadas por espacios)
 * - mayusculas: numero de letras mayusculas
 * - minusculas: numero de letras minusculas
 * Ejemplo: estadisticasTexto("Hola Mundo") =>
 *   { longitud: 10, palabras: 2, mayusculas: 2, minusculas: 8 }
 */
function estadisticasTexto(texto: string): {
  longitud: number;
  palabras: number;
  mayusculas: number;
  minusculas: number;
} {
  // TODO: calcula las estadisticas del texto
  return { longitud: 0, palabras: 0, mayusculas: 0, minusculas: 0 };
}

/**
 * Recibe tres longitudes de lados y retorna el tipo de triangulo:
 * - "equilatero" si los 3 lados son iguales
 * - "isosceles" si exactamente 2 lados son iguales
 * - "escaleno" si todos los lados son diferentes
 * - "no valido" si algun lado es <= 0 o no cumple la desigualdad triangular
 *   (cada lado debe ser menor que la suma de los otros dos)
 * Ejemplo: tipoTriangulo(3, 3, 3) => "equilatero"
 */
function tipoTriangulo(a: number, b: number, c: number): string {
  // TODO: verifica validez y determina el tipo de triangulo
  return "";
}

// --- Main ---
function main(): void {
  console.log("Bisiesto 2024:", esBisiesto(2024));
  console.log("Bisiesto 1900:", esBisiesto(1900));
  console.log("Bisiesto 2000:", esBisiesto(2000));
  console.log("Calificar 95:", calificar(95));
  console.log("Calificar 45:", calificar(45));
  console.log("Es reverso ('hola', 'aloh'):", esReverso("hola", "aloh"));
  console.log("Estadisticas 'Hola Mundo':", estadisticasTexto("Hola Mundo"));
  console.log("Triangulo (3,3,3):", tipoTriangulo(3, 3, 3));
  console.log("Triangulo (3,3,5):", tipoTriangulo(3, 3, 5));
  console.log("Triangulo (3,4,5):", tipoTriangulo(3, 4, 5));
}

main();
