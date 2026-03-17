/**
 * Ejercicios extra - Entorno y Tipos Basicos
 * Ejercicios adicionales para reforzar los conceptos de tipos.
 */

/**
 * Retorna el tipo de dato del valor como un string legible en espanol.
 * - "string" => "texto"
 * - "number" => "numero"
 * - "boolean" => "booleano"
 * - "undefined" => "indefinido"
 * - "object" (y valor es null) => "nulo"
 * - cualquier otro => "desconocido"
 * Ejemplo: tipoEnEspanol("hola") => "texto", tipoEnEspanol(null) => "nulo"
 */
function tipoEnEspanol(valor: any): string {
  // TODO: usa typeof y maneja el caso especial de null
  return "";
}

/**
 * Recibe dos valores de cualquier tipo y retorna true si son del mismo tipo.
 * Ejemplo: mismoTipo(1, 2) => true, mismoTipo(1, "1") => false
 */
function mismoTipo(a: any, b: any): boolean {
  // TODO: compara typeof de ambos valores
  return false;
}

/**
 * Recibe un string y retorna un objeto con informacion sobre el:
 * - texto: el string original
 * - longitud: numero de caracteres
 * - vacio: boolean indicando si esta vacio
 * - primerCaracter: el primer caracter o null si esta vacio
 * Ejemplo: infoString("hola") => { texto: "hola", longitud: 4, vacio: false, primerCaracter: "h" }
 */
function infoString(texto: string): {
  texto: string;
  longitud: number;
  vacio: boolean;
  primerCaracter: string | null;
} {
  // TODO: construye y retorna el objeto con la informacion del string
  return { texto: "", longitud: 0, vacio: true, primerCaracter: null };
}

/**
 * Recibe un valor unknown e intenta convertirlo a number.
 * - Si es number, lo retorna.
 * - Si es string, intenta parsearlo con Number(). Si el resultado es NaN, retorna null.
 * - Si es boolean, retorna 1 para true y 0 para false.
 * - Para cualquier otro tipo, retorna null.
 * Ejemplo: aNumero("42") => 42, aNumero("abc") => null, aNumero(true) => 1
 */
function aNumero(valor: unknown): number | null {
  // TODO: convierte el valor a numero de forma segura
  return null;
}

/**
 * Recibe un array de valores unknown y retorna un nuevo array
 * que solo contiene los valores que son de tipo string.
 * Ejemplo: filtrarStrings([1, "hola", true, "mundo", 42]) => ["hola", "mundo"]
 */
function filtrarStrings(valores: unknown[]): string[] {
  // TODO: filtra el array dejando solo los strings
  return [];
}

// --- Main ---
function main(): void {
  console.log("Tipo en espanol ('hola'):", tipoEnEspanol("hola"));
  console.log("Tipo en espanol (null):", tipoEnEspanol(null));
  console.log("Mismo tipo (1, 2):", mismoTipo(1, 2));
  console.log("Mismo tipo (1, '1'):", mismoTipo(1, "1"));
  console.log("Info string ('hola'):", infoString("hola"));
  console.log("Info string (''):", infoString(""));
  console.log("A numero ('42'):", aNumero("42"));
  console.log("A numero ('abc'):", aNumero("abc"));
  console.log("Filtrar strings:", filtrarStrings([1, "hola", true, "mundo", 42]));
}

main();
