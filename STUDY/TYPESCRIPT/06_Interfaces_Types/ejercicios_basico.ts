/**
 * Ejercicios basico - Interfaces y Types
 * Tema 06: Primeros pasos con interfaces y types.
 */

/**
 * Define una interface Persona con las propiedades:
 * - nombre: string
 * - edad: number
 *
 * Implementa la funcion que recibe una Persona y retorna un saludo.
 * Ejemplo: saludarPersona({nombre: "Ana", edad: 25}) => "Hola, Ana! Tienes 25 anios."
 */
export interface Persona {
  nombre: string;
  edad: number;
}

export function saludarPersona(persona: Persona): string {
  // TODO: implementa la logica
  return "";
}

/**
 * Define un type alias Color que sea una union de strings literales:
 * "rojo" | "verde" | "azul"
 *
 * Implementa la funcion que recibe un Color y retorna su codigo hexadecimal.
 * rojo => "#FF0000", verde => "#00FF00", azul => "#0000FF"
 */
// TODO: define el type Color aqui

export function colorAHex(color: any): string {
  // TODO: implementa la logica (cambia 'any' por 'Color')
  return "";
}

/**
 * Recibe un objeto con propiedades nombre (string) y activo (boolean).
 * Si activo es true, retorna "nombre esta activo".
 * Si activo es false, retorna "nombre esta inactivo".
 * @param usuario - Objeto con nombre y activo
 * @returns Mensaje de estado
 */
export function estadoUsuario(usuario: { nombre: string; activo: boolean }): string {
  // TODO: implementa la logica
  return "";
}

/**
 * Define una interface Rectangulo con propiedades ancho (number) y alto (number).
 * Implementa la funcion que calcula el area del rectangulo.
 */
export interface Rectangulo {
  ancho: number;
  alto: number;
}

export function areaRectangulo(rect: Rectangulo): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Recibe un objeto con la propiedad readonly id y nombre.
 * Retorna un string con formato "ID: {id} - Nombre: {nombre}".
 * La interface ya tiene id como readonly para que no se pueda modificar.
 */
export interface Entidad {
  readonly id: number;
  nombre: string;
}

export function mostrarEntidad(entidad: Entidad): string {
  // TODO: implementa la logica
  return "";
}

function main(): void {
  console.log("saludo:", saludarPersona({ nombre: "Ana", edad: 25 }));
  // console.log("color:", colorAHex("rojo")); // Descomenta cuando definas Color
  console.log("estado:", estadoUsuario({ nombre: "Luis", activo: true }));
  console.log("area:", areaRectangulo({ ancho: 5, alto: 3 }));
  console.log("entidad:", mostrarEntidad({ id: 1, nombre: "Producto A" }));
}

main();
