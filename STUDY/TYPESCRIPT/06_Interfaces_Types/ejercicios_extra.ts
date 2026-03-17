/**
 * Ejercicios extra - Interfaces y Types
 * Tema 06: Practica adicional con interfaces, types y composicion.
 */

/**
 * Define una interface Diccionario que use un index signature:
 * las claves son strings y los valores son arrays de strings.
 *
 * Implementa la funcion que recibe un Diccionario y una palabra clave,
 * y retorna sus sinonimos. Si la palabra no existe, retorna un array vacio.
 */
export interface Diccionario {
  [palabra: string]: string[];
}

export function buscarSinonimos(diccionario: Diccionario, palabra: string): string[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Define un type Respuesta que sea un union type:
 * - { tipo: "texto"; contenido: string }
 * - { tipo: "numero"; contenido: number }
 * - { tipo: "lista"; contenido: string[] }
 *
 * Implementa la funcion que convierte cualquier Respuesta a string.
 * - texto: retorna el contenido tal cual
 * - numero: retorna el numero como string
 * - lista: retorna los elementos unidos por ", "
 */
export type Respuesta =
  | { tipo: "texto"; contenido: string }
  | { tipo: "numero"; contenido: number }
  | { tipo: "lista"; contenido: string[] };

export function respuestaAString(respuesta: Respuesta): string {
  // TODO: implementa la logica
  return "";
}

/**
 * Define una interface Comparable con un metodo compararCon.
 * Implementa la funcion que recibe un array de objetos con { valor: number }
 * y los ordena de menor a mayor usando la propiedad valor.
 * @param items - Array de objetos con valor numerico
 * @returns Array ordenado por valor
 */
export function ordenarPorValor(items: { valor: number; nombre: string }[]): { valor: number; nombre: string }[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Implementa un "builder pattern" simplificado usando interfaces.
 * La funcion crearUsuario recibe propiedades opcionales y retorna
 * un objeto completo con valores por defecto para las que falten.
 *
 * Defaults: nombre="Anonimo", email="sin@email.com", activo=true, rol="usuario"
 */
export interface Usuario {
  nombre: string;
  email: string;
  activo: boolean;
  rol: "admin" | "usuario" | "moderador";
}

export function crearUsuario(datos: Partial<Usuario>): Usuario {
  // TODO: implementa la logica
  return { nombre: "", email: "", activo: true, rol: "usuario" };
}

/**
 * Recibe un array de objetos con { clave: string; valor: unknown }.
 * Retorna un objeto plano donde cada clave mapea a su valor.
 * Ejemplo: construirObjeto([{clave: "a", valor: 1}, {clave: "b", valor: "hola"}])
 *   => { a: 1, b: "hola" }
 * @param pares - Array de pares clave-valor
 * @returns Objeto construido
 */
export function construirObjeto(
  pares: { clave: string; valor: unknown }[]
): { [clave: string]: unknown } {
  // TODO: implementa la logica
  return {};
}

function main(): void {
  const dic: Diccionario = {
    feliz: ["contento", "alegre", "dichoso"],
    triste: ["melancolico", "abatido"],
  };
  console.log("sinonimos:", buscarSinonimos(dic, "feliz"));
  console.log("texto:", respuestaAString({ tipo: "texto", contenido: "hola" }));
  console.log("lista:", respuestaAString({ tipo: "lista", contenido: ["a", "b", "c"] }));
  console.log("ordenar:", ordenarPorValor([
    { valor: 3, nombre: "C" }, { valor: 1, nombre: "A" }, { valor: 2, nombre: "B" }
  ]));
  console.log("usuario:", crearUsuario({ nombre: "Ana", rol: "admin" }));
  console.log("objeto:", construirObjeto([{ clave: "a", valor: 1 }, { clave: "b", valor: "hola" }]));
}

main();
