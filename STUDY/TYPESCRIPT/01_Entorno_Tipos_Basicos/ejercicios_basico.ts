/**
 * Ejercicios basico - Entorno y Tipos Basicos
 * Nivel: Basico
 * Completa los TODOs. Cada funcion trabaja con tipos primitivos de TypeScript.
 */

/**
 * Retorna el nombre recibido en mayusculas.
 * Tipo de entrada: string. Tipo de salida: string.
 * Ejemplo: convertirAMayusculas("hola") => "HOLA"
 */
function convertirAMayusculas(texto: string): string {
  // TODO: usa el metodo toUpperCase() del string
  return "";
}

/**
 * Retorna true si el numero es positivo (mayor que 0).
 * Tipo de entrada: number. Tipo de salida: boolean.
 * Ejemplo: esPositivo(5) => true, esPositivo(-3) => false, esPositivo(0) => false
 */
function esPositivo(num: number): boolean {
  // TODO: retorna true si num > 0
  return false;
}

/**
 * Retorna la longitud de un string.
 * Tipo de entrada: string. Tipo de salida: number.
 * Ejemplo: longitudTexto("hola") => 4
 */
function longitudTexto(texto: string): number {
  // TODO: retorna la longitud del texto usando .length
  return 0;
}

/**
 * Recibe un valor que puede ser string o null.
 * Si es null retorna "sin valor", si no retorna el string recibido.
 * Ejemplo: valorODefecto("hola") => "hola", valorODefecto(null) => "sin valor"
 */
function valorODefecto(valor: string | null): string {
  // TODO: verifica si valor es null y retorna el string apropiado
  return "";
}

/**
 * Retorna undefined de forma explicita.
 * El tipo de retorno debe ser undefined.
 * Esta funcion demuestra que undefined es un tipo valido en TypeScript.
 */
function retornarUndefined(): undefined {
  // TODO: retorna undefined
  return "" as any;
}

// --- Main ---
function main(): void {
  console.log("Mayusculas:", convertirAMayusculas("hola mundo"));
  console.log("Es positivo (5):", esPositivo(5));
  console.log("Es positivo (-3):", esPositivo(-3));
  console.log("Longitud 'typescript':", longitudTexto("typescript"));
  console.log("Valor o defecto ('hola'):", valorODefecto("hola"));
  console.log("Valor o defecto (null):", valorODefecto(null));
  console.log("Retornar undefined:", retornarUndefined());
}

main();
