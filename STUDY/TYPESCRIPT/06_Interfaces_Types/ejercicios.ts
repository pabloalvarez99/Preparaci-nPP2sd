/**
 * Ejercicios - Interfaces y Types
 * Tema 06: Definir interfaces, type aliases, propiedades opcionales y readonly.
 */

/**
 * Define una interface Producto con las propiedades:
 * - nombre: string
 * - precio: number
 * - enStock: boolean
 * - descripcion?: string (opcional)
 *
 * Luego implementa la funcion que recibe un Producto y retorna
 * un string con formato: "Producto: {nombre} - ${precio}"
 * Si tiene descripcion, agrega " ({descripcion})" al final.
 */
// TODO: define la interface Producto aqui

export function describirProducto(producto: any): string {
  // TODO: implementa la logica (cambia 'any' por 'Producto' cuando definas la interface)
  return "";
}

/**
 * Define un type alias Coordenada que sea un objeto con x: number e y: number.
 * Implementa la funcion que calcula la distancia entre dos coordenadas
 * usando la formula: sqrt((x2-x1)^2 + (y2-y1)^2).
 */
// TODO: define el type Coordenada aqui

export function distancia(a: any, b: any): number {
  // TODO: implementa la logica (cambia 'any' por 'Coordenada')
  return 0;
}

/**
 * Define una interface Vehiculo con: marca (string), modelo (string), anio (number).
 * Define una interface VehiculoElectrico que extienda Vehiculo y agregue:
 * autonomiaKm (number) y cargaActual (number, porcentaje 0-100).
 *
 * Implementa la funcion que recibe un VehiculoElectrico y retorna
 * los km que puede recorrer con la carga actual.
 * Formula: autonomiaKm * (cargaActual / 100)
 */
// TODO: define las interfaces Vehiculo y VehiculoElectrico aqui

export function kmDisponibles(vehiculo: any): number {
  // TODO: implementa la logica (cambia 'any' por 'VehiculoElectrico')
  return 0;
}

/**
 * Define un union type ResultadoOperacion que pueda ser:
 * - { exito: true, valor: number }
 * - { exito: false, error: string }
 *
 * Implementa la funcion que recibe un ResultadoOperacion y retorna
 * un mensaje: "Resultado: {valor}" si fue exitoso, o "Error: {error}" si fallo.
 */
// TODO: define el type ResultadoOperacion aqui

export function mostrarResultado(resultado: any): string {
  // TODO: implementa la logica (cambia 'any' por 'ResultadoOperacion')
  return "";
}

/**
 * Recibe un array de objetos con la interface { nombre: string; edad: number }
 * y retorna un array de strings con formato "nombre (edad anios)".
 * @param personas - Array de personas
 * @returns Array de strings descriptivos
 */
export function formatearPersonas(personas: { nombre: string; edad: number }[]): string[] {
  // TODO: implementa la logica
  return [];
}

function main(): void {
  // Descomenta estas lineas cuando hayas definido las interfaces/types:
  // console.log("producto:", describirProducto({ nombre: "Laptop", precio: 999, enStock: true }));
  // console.log("distancia:", distancia({ x: 0, y: 0 }, { x: 3, y: 4 }));
  // console.log("km:", kmDisponibles({ marca: "Tesla", modelo: "3", anio: 2023, autonomiaKm: 500, cargaActual: 80 }));
  // console.log("resultado:", mostrarResultado({ exito: true, valor: 42 }));
  console.log("personas:", formatearPersonas([
    { nombre: "Ana", edad: 25 },
    { nombre: "Luis", edad: 30 }
  ]));
}

main();
