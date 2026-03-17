/**
 * Solucion basico - Entorno y Tipos Basicos
 */

function convertirAMayusculas(texto: string): string {
  return texto.toUpperCase();
}

function esPositivo(num: number): boolean {
  return num > 0;
}

function longitudTexto(texto: string): number {
  return texto.length;
}

function valorODefecto(valor: string | null): string {
  if (valor === null) {
    return "sin valor";
  }
  return valor;
}

function retornarUndefined(): undefined {
  return undefined;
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
