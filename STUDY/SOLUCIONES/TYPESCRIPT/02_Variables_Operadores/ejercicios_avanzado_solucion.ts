/**
 * SOLUCION - Ejercicios avanzado - Variables y Operadores
 * Nivel: Avanzado
 * Practica avanzada con operadores, coercion de tipos y patrones comunes.
 */

/**
 * Recibe un valor de tipo string | number | boolean | null | undefined.
 * Retorna true si el valor es "falsy" en JavaScript.
 * Valores falsy: false, 0, "", null, undefined, NaN.
 * Ejemplo: esFalsy(0) => true, esFalsy("hola") => false, esFalsy("") => true
 */
function esFalsy(valor: string | number | boolean | null | undefined): boolean {
  return !valor;
}

/**
 * Implementa el operador nullish coalescing (??) de forma manual.
 * Si el primer valor es null o undefined, retorna el segundo. Si no, retorna el primero.
 * A diferencia de ||, no trata 0, "" o false como "vacios".
 * Ejemplo: nullishCoalescing(null, "defecto") => "defecto"
 * Ejemplo: nullishCoalescing(0, 42) => 0  (0 no es null ni undefined)
 */
function nullishCoalescing(valor: any, defecto: any): any {
  if (valor === null || valor === undefined) {
    return defecto;
  }
  return valor;
}

/**
 * Recibe un objeto con propiedades opcionales y retorna un string formateado.
 * Usa el operador de encadenamiento opcional (?.) y nullish coalescing (??)
 * para acceder a propiedades que podrian no existir.
 * Formato: "{nombre} ({ciudad})" donde ciudad es "desconocida" si no se proporciona.
 * Ejemplo: formatearPersona({ nombre: "Ana", ciudad: "Madrid" }) => "Ana (Madrid)"
 * Ejemplo: formatearPersona({ nombre: "Luis" }) => "Luis (desconocida)"
 */
function formatearPersona(persona: { nombre: string; ciudad?: string }): string {
  const ciudad = persona.ciudad ?? "desconocida";
  return `${persona.nombre} (${ciudad})`;
}

/**
 * Recibe un string que representa un numero con unidad (ej: "100px", "3.5em", "200%").
 * Retorna un objeto con el valor numerico y la unidad separados.
 * Si no hay unidad, la unidad es "".
 * Si no se puede parsear el numero, retorna { valor: NaN, unidad: "" }.
 * Ejemplo: parsearUnidad("100px") => { valor: 100, unidad: "px" }
 * Ejemplo: parsearUnidad("3.5em") => { valor: 3.5, unidad: "em" }
 */
function parsearUnidad(texto: string): { valor: number; unidad: string } {
  const valor = parseFloat(texto);
  if (isNaN(valor)) {
    return { valor: NaN, unidad: "" };
  }
  const unidad = texto.replace(String(valor), "");
  return { valor, unidad };
}

/**
 * Recibe un numero y retorna su representacion con separador de miles.
 * Usa operaciones aritmeticas y string para formatear.
 * Solo maneja numeros enteros positivos.
 * Ejemplo: formatearMiles(1000) => "1.000"
 * Ejemplo: formatearMiles(1234567) => "1.234.567"
 * Ejemplo: formatearMiles(999) => "999"
 */
function formatearMiles(num: number): string {
  const str = num.toString();
  let resultado = "";
  let contador = 0;
  for (let i = str.length - 1; i >= 0; i--) {
    if (contador > 0 && contador % 3 === 0) {
      resultado = "." + resultado;
    }
    resultado = str[i] + resultado;
    contador++;
  }
  return resultado;
}

// --- Main ---
function main(): void {
  console.log("Es falsy (0):", esFalsy(0));
  console.log("Es falsy ('hola'):", esFalsy("hola"));
  console.log("Es falsy (''):", esFalsy(""));
  console.log("Nullish (null, 'def'):", nullishCoalescing(null, "defecto"));
  console.log("Nullish (0, 42):", nullishCoalescing(0, 42));
  console.log("Formatear persona:", formatearPersona({ nombre: "Ana", ciudad: "Madrid" }));
  console.log("Formatear persona:", formatearPersona({ nombre: "Luis" }));
  console.log("Parsear '100px':", parsearUnidad("100px"));
  console.log("Parsear '3.5em':", parsearUnidad("3.5em"));
  console.log("Formatear miles 1234567:", formatearMiles(1234567));
  console.log("Formatear miles 999:", formatearMiles(999));
}

main();
