/**
 * Ejercicios avanzado - Entorno y Tipos Basicos
 * Nivel: Avanzado
 * Trabaja con never, type guards, narrowing y tipos mas complejos.
 */

/**
 * Funcion que siempre lanza un error (retorna never).
 * never indica que la funcion nunca termina normalmente.
 * Debe lanzar un Error con el mensaje recibido.
 * Ejemplo: lanzarError("fallo") => throw Error("fallo")
 */
function lanzarError(mensaje: string): never {
  // TODO: lanza un new Error con el mensaje
  throw new Error("");
}

/**
 * Recibe un valor que puede ser string | number | boolean.
 * Retorna una representacion especifica segun el tipo:
 * - string: retorna el texto entre comillas => '"hola"'
 * - number: retorna "numero: {valor}" => "numero: 42"
 * - boolean: retorna "booleano: verdadero" o "booleano: falso"
 * Si no es ninguno, lanza un error (esto cubre el caso never).
 * Ejemplo: formatearValor("hola") => '"hola"'
 */
function formatearValor(valor: string | number | boolean): string {
  // TODO: usa typeof para narrowing y retorna el formato correcto
  return "";
}

/**
 * Type guard personalizado. Recibe un valor unknown y retorna true
 * si el valor es un string que contiene solo digitos (es decir, un numero en texto).
 * Ejemplo: esNumeroEnTexto("123") => true, esNumeroEnTexto("abc") => false
 */
function esNumeroEnTexto(valor: unknown): boolean {
  // TODO: verifica que sea string y que todos los caracteres sean digitos
  return false;
}

/**
 * Recibe un array de valores mixtos (any[]) y retorna un objeto con contadores
 * de cuantos valores hay de cada tipo.
 * Ejemplo: contarTipos([1, "a", true, 2, "b"]) =>
 *   { string: 2, number: 2, boolean: 1, other: 0 }
 */
function contarTipos(valores: any[]): { string: number; number: number; boolean: number; other: number } {
  // TODO: recorre el array y cuenta los tipos usando typeof
  return { string: 0, number: 0, boolean: 0, other: 0 };
}

/**
 * Recibe un valor de tipo unknown y lo convierte a string de forma segura.
 * - Si es string, lo retorna tal cual.
 * - Si es number o boolean, usa String() para convertirlo.
 * - Si es null, retorna "null".
 * - Si es undefined, retorna "undefined".
 * - Para cualquier otro tipo, retorna "[objeto complejo]".
 * Ejemplo: aStringSafe(42) => "42", aStringSafe(null) => "null"
 */
function aStringSafe(valor: unknown): string {
  // TODO: maneja cada caso con typeof y comparaciones estrictas
  return "";
}

// --- Main ---
function main(): void {
  console.log("Formatear 'hola':", formatearValor("hola"));
  console.log("Formatear 42:", formatearValor(42));
  console.log("Formatear true:", formatearValor(true));
  console.log("Es numero en texto '123':", esNumeroEnTexto("123"));
  console.log("Es numero en texto 'abc':", esNumeroEnTexto("abc"));
  console.log("Contar tipos:", contarTipos([1, "a", true, 2, "b"]));
  console.log("A string safe (42):", aStringSafe(42));
  console.log("A string safe (null):", aStringSafe(null));

  try {
    lanzarError("error de prueba");
  } catch (e) {
    console.log("Error capturado:", (e as Error).message);
  }
}

main();
