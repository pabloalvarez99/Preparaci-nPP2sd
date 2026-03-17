/**
 * Solucion - Entorno y Tipos Basicos
 */

function saludar(nombre: string): string {
  return `Hola, ${nombre}!`;
}

function sumar(a: number, b: number): number {
  return a + b;
}

function esMayorDeEdad(edad: number): boolean {
  return edad >= 18;
}

function obtenerTipo(valor: any): string {
  return typeof valor;
}

function imprimirMensaje(mensaje: string): void {
  console.log(mensaje);
}

// --- Main ---
function main(): void {
  console.log(saludar("Mundo"));
  console.log("Suma:", sumar(3, 5));
  console.log("Mayor de edad (20):", esMayorDeEdad(20));
  console.log("Tipo de 'hola':", obtenerTipo("hola"));
  imprimirMensaje("Este es un mensaje de prueba");
}

main();
