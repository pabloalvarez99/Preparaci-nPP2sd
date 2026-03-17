/**
 * Solucion avanzado - Entorno y Tipos Basicos
 */

function lanzarError(mensaje: string): never {
  throw new Error(mensaje);
}

function formatearValor(valor: string | number | boolean): string {
  if (typeof valor === "string") {
    return `"${valor}"`;
  }
  if (typeof valor === "number") {
    return `numero: ${valor}`;
  }
  if (typeof valor === "boolean") {
    return `booleano: ${valor ? "verdadero" : "falso"}`;
  }
  // Este punto es inalcanzable (never) si cubrimos todos los tipos
  return lanzarError("Tipo no soportado");
}

function esNumeroEnTexto(valor: unknown): boolean {
  if (typeof valor !== "string") {
    return false;
  }
  if (valor.length === 0) {
    return false;
  }
  for (let i = 0; i < valor.length; i++) {
    if (valor[i] < "0" || valor[i] > "9") {
      return false;
    }
  }
  return true;
}

function contarTipos(valores: any[]): { string: number; number: number; boolean: number; other: number } {
  const conteo = { string: 0, number: 0, boolean: 0, other: 0 };
  for (const val of valores) {
    const tipo = typeof val;
    if (tipo === "string") {
      conteo.string++;
    } else if (tipo === "number") {
      conteo.number++;
    } else if (tipo === "boolean") {
      conteo.boolean++;
    } else {
      conteo.other++;
    }
  }
  return conteo;
}

function aStringSafe(valor: unknown): string {
  if (typeof valor === "string") {
    return valor;
  }
  if (typeof valor === "number" || typeof valor === "boolean") {
    return String(valor);
  }
  if (valor === null) {
    return "null";
  }
  if (valor === undefined) {
    return "undefined";
  }
  return "[objeto complejo]";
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
