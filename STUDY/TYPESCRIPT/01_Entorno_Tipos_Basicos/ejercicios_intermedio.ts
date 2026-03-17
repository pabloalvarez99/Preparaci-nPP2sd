/**
 * Ejercicios intermedio - Entorno y Tipos Basicos
 * Nivel: Intermedio
 * Trabaja con unknown, any, union types y verificacion de tipos.
 */

/**
 * Recibe un valor de tipo unknown y retorna su tipo como string.
 * A diferencia de any, unknown obliga a verificar el tipo antes de usarlo.
 * Ejemplo: identificarTipo("hola") => "string", identificarTipo(42) => "number"
 */
function identificarTipo(valor: unknown): string {
  // TODO: usa typeof para determinar el tipo del valor
  return "";
}

/**
 * Recibe un valor unknown. Si es string, retorna su longitud.
 * Si es number, retorna el valor. Para cualquier otro tipo retorna -1.
 * Debes usar typeof para verificar el tipo antes de operar.
 * Ejemplo: procesarUnknown("hola") => 4, procesarUnknown(10) => 10
 */
function procesarUnknown(valor: unknown): number {
  // TODO: verifica el tipo con typeof y retorna segun las reglas
  return -1;
}

/**
 * Recibe un valor que puede ser string, number o boolean (union type).
 * Retorna una descripcion del valor en formato: "El valor es {valor} y su tipo es {tipo}"
 * Ejemplo: describirValor("hola") => "El valor es hola y su tipo es string"
 */
function describirValor(valor: string | number | boolean): string {
  // TODO: construye el string descriptivo usando typeof
  return "";
}

/**
 * Recibe un valor any y un tipo esperado como string ("string", "number", "boolean").
 * Retorna true si el tipo del valor coincide con el tipo esperado.
 * Ejemplo: verificarTipo(42, "number") => true, verificarTipo("hola", "number") => false
 */
function verificarTipo(valor: any, tipoEsperado: string): boolean {
  // TODO: compara typeof valor con tipoEsperado
  return false;
}

/**
 * Demuestra la diferencia entre any y unknown.
 * Recibe un valor unknown y retorna un objeto con:
 * - tipo: el typeof del valor
 * - esString: true si es string
 * - longitud: la longitud si es string, -1 si no lo es
 * Ejemplo: analizarUnknown("hola") => { tipo: "string", esString: true, longitud: 4 }
 */
function analizarUnknown(valor: unknown): { tipo: string; esString: boolean; longitud: number } {
  // TODO: analiza el valor y retorna el objeto con las propiedades indicadas
  return { tipo: "", esString: false, longitud: -1 };
}

// --- Main ---
function main(): void {
  console.log("Tipo de 'hola':", identificarTipo("hola"));
  console.log("Tipo de 42:", identificarTipo(42));
  console.log("Procesar 'test':", procesarUnknown("test"));
  console.log("Procesar 100:", procesarUnknown(100));
  console.log("Describir 'mundo':", describirValor("mundo"));
  console.log("Verificar tipo (42, 'number'):", verificarTipo(42, "number"));
  console.log("Analizar 'typescript':", analizarUnknown("typescript"));
}

main();
