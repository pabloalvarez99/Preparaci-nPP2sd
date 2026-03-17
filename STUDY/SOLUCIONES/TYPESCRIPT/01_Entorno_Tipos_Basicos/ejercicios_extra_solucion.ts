/**
 * Solucion extra - Entorno y Tipos Basicos
 */

function tipoEnEspanol(valor: any): string {
  if (valor === null) {
    return "nulo";
  }
  const tipo = typeof valor;
  switch (tipo) {
    case "string":
      return "texto";
    case "number":
      return "numero";
    case "boolean":
      return "booleano";
    case "undefined":
      return "indefinido";
    default:
      return "desconocido";
  }
}

function mismoTipo(a: any, b: any): boolean {
  return typeof a === typeof b;
}

function infoString(texto: string): {
  texto: string;
  longitud: number;
  vacio: boolean;
  primerCaracter: string | null;
} {
  return {
    texto: texto,
    longitud: texto.length,
    vacio: texto.length === 0,
    primerCaracter: texto.length > 0 ? texto[0] : null,
  };
}

function aNumero(valor: unknown): number | null {
  if (typeof valor === "number") {
    return valor;
  }
  if (typeof valor === "string") {
    const resultado = Number(valor);
    return isNaN(resultado) ? null : resultado;
  }
  if (typeof valor === "boolean") {
    return valor ? 1 : 0;
  }
  return null;
}

function filtrarStrings(valores: unknown[]): string[] {
  const resultado: string[] = [];
  for (const val of valores) {
    if (typeof val === "string") {
      resultado.push(val);
    }
  }
  return resultado;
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
