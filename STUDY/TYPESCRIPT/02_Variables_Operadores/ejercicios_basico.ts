/**
 * Ejercicios basico - Variables y Operadores
 * Nivel: Basico
 * Practica con let, const, operadores aritmeticos y template literals.
 */

/**
 * Recibe dos numeros y retorna su producto (multiplicacion).
 * Ejemplo: multiplicar(4, 5) => 20
 */
function multiplicar(a: number, b: number): number {
  // TODO: retorna a multiplicado por b
  return 0;
}

/**
 * Recibe un nombre y una edad, retorna una presentacion con template literals.
 * Formato: "Me llamo {nombre} y tengo {edad} anios"
 * Ejemplo: presentarse("Carlos", 30) => "Me llamo Carlos y tengo 30 anios"
 */
function presentarse(nombre: string, edad: number): string {
  // TODO: usa template literals para construir el string
  return "";
}

/**
 * Recibe un numero y retorna true si es par (divisible por 2).
 * Ejemplo: esPar(4) => true, esPar(7) => false
 */
function esPar(num: number): boolean {
  // TODO: usa el operador modulo % para verificar si es par
  return false;
}

/**
 * Recibe grados Celsius y retorna la temperatura en Fahrenheit.
 * Formula: F = C * 9/5 + 32
 * Ejemplo: celsiusAFahrenheit(0) => 32, celsiusAFahrenheit(100) => 212
 */
function celsiusAFahrenheit(celsius: number): number {
  // TODO: aplica la formula de conversion
  return 0;
}

/**
 * Recibe un numero de segundos totales y retorna un string con el formato
 * "{minutos} minutos y {segundos} segundos".
 * Ejemplo: formatearTiempo(125) => "2 minutos y 5 segundos"
 */
function formatearTiempo(totalSegundos: number): string {
  // TODO: calcula minutos y segundos restantes, usa template literals
  return "";
}

// --- Main ---
function main(): void {
  console.log("Multiplicar (4, 5):", multiplicar(4, 5));
  console.log("Presentarse:", presentarse("Carlos", 30));
  console.log("Es par (4):", esPar(4));
  console.log("Es par (7):", esPar(7));
  console.log("0 C en F:", celsiusAFahrenheit(0));
  console.log("100 C en F:", celsiusAFahrenheit(100));
  console.log("Formatear 125s:", formatearTiempo(125));
}

main();
