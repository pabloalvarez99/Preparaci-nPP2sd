/**
 * Ejercicios intermedio - Interfaces y Types
 * Tema 06: Extending interfaces, union types, intersection types.
 */

/**
 * Define una interface Animal con: nombre (string), tipo (string).
 * Define una interface Mascota que extienda Animal y agregue:
 * duenio (string), vacunada (boolean).
 *
 * Implementa la funcion que recibe un array de Mascota y retorna
 * los nombres de las mascotas que estan vacunadas.
 */
export interface Animal {
  nombre: string;
  tipo: string;
}

export interface Mascota extends Animal {
  duenio: string;
  vacunada: boolean;
}

export function mascotasVacunadas(mascotas: Mascota[]): string[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Define un union type Forma que pueda ser:
 * - { tipo: "circulo"; radio: number }
 * - { tipo: "rectangulo"; ancho: number; alto: number }
 * - { tipo: "triangulo"; base: number; altura: number }
 *
 * Implementa la funcion que calcula el area segun el tipo de forma.
 * Circulo: PI * radio^2, Rectangulo: ancho * alto, Triangulo: (base * altura) / 2
 */
export type Forma =
  | { tipo: "circulo"; radio: number }
  | { tipo: "rectangulo"; ancho: number; alto: number }
  | { tipo: "triangulo"; base: number; altura: number };

export function calcularArea(forma: Forma): number {
  // TODO: implementa la logica (usa switch sobre forma.tipo)
  return 0;
}

/**
 * Define un type ConId que sea un intersection type: agrega { id: number }
 * a cualquier objeto con nombre.
 * type ConNombre = { nombre: string };
 * type ConId = ConNombre & { id: number };
 *
 * Implementa la funcion que recibe un array de ConId y retorna
 * el elemento con el id mas alto, o null si el array esta vacio.
 */
export type ConNombre = { nombre: string };
export type ConId = ConNombre & { id: number };

export function encontrarPorIdMayor(items: ConId[]): ConId | null {
  // TODO: implementa la logica
  return null;
}

/**
 * Define una interface Config con propiedades opcionales:
 * - tema?: "claro" | "oscuro"
 * - idioma?: "es" | "en" | "fr"
 * - notificaciones?: boolean
 *
 * Implementa la funcion que recibe una Config parcial y la fusiona
 * con valores por defecto (tema: "claro", idioma: "es", notificaciones: true).
 * Retorna la config completa.
 */
export interface Config {
  tema: "claro" | "oscuro";
  idioma: "es" | "en" | "fr";
  notificaciones: boolean;
}

export function aplicarConfigDefecto(parcial: Partial<Config>): Config {
  // TODO: implementa la logica (fusiona parcial con valores por defecto)
  return { tema: "claro", idioma: "es", notificaciones: true };
}

/**
 * Recibe un array de objetos que tienen { tipo: string; valor: number }
 * y agrupa los valores por tipo, sumandolos.
 * Ejemplo: agruparPorTipo([{tipo:"a", valor:1}, {tipo:"b", valor:2}, {tipo:"a", valor:3}])
 *   => { a: 4, b: 2 }
 * @param items - Array de objetos con tipo y valor
 * @returns Objeto con la suma de valores por tipo
 */
export function agruparPorTipo(items: { tipo: string; valor: number }[]): { [tipo: string]: number } {
  // TODO: implementa la logica
  return {};
}

function main(): void {
  console.log("vacunadas:", mascotasVacunadas([
    { nombre: "Rex", tipo: "perro", duenio: "Ana", vacunada: true },
    { nombre: "Michi", tipo: "gato", duenio: "Luis", vacunada: false },
    { nombre: "Luna", tipo: "perro", duenio: "Maria", vacunada: true },
  ]));
  console.log("area circulo:", calcularArea({ tipo: "circulo", radio: 5 }));
  console.log("area rect:", calcularArea({ tipo: "rectangulo", ancho: 4, alto: 6 }));
  console.log("idMayor:", encontrarPorIdMayor([
    { id: 1, nombre: "A" }, { id: 5, nombre: "B" }, { id: 3, nombre: "C" }
  ]));
  console.log("config:", aplicarConfigDefecto({ tema: "oscuro" }));
  console.log("agrupar:", agruparPorTipo([
    { tipo: "a", valor: 1 }, { tipo: "b", valor: 2 }, { tipo: "a", valor: 3 }
  ]));
}

main();
