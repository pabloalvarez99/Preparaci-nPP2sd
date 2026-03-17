/**
 * Solucion intermedio - Entorno y Tipos Basicos
 */

function identificarTipo(valor: unknown): string {
  return typeof valor;
}

function procesarUnknown(valor: unknown): number {
  if (typeof valor === "string") {
    return valor.length;
  }
  if (typeof valor === "number") {
    return valor;
  }
  return -1;
}

function describirValor(valor: string | number | boolean): string {
  return `El valor es ${valor} y su tipo es ${typeof valor}`;
}

function verificarTipo(valor: any, tipoEsperado: string): boolean {
  return typeof valor === tipoEsperado;
}

function analizarUnknown(valor: unknown): { tipo: string; esString: boolean; longitud: number } {
  const tipo = typeof valor;
  const esString = tipo === "string";
  const longitud = esString ? (valor as string).length : -1;
  return { tipo, esString, longitud };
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
