export interface Producto {
    nombre: string;
    precio: number;
    enStock: boolean;
    descripcion?: string;
}

export function describirProducto(producto: Producto): string {
    let result = `Producto: ${producto.nombre} - $${producto.precio}`;
    if (producto.descripcion) result += ` (${producto.descripcion})`;
    return result;
}

export type Coordenada = { x: number; y: number };

export function distancia(a: Coordenada, b: Coordenada): number {
    return Math.sqrt((b.x - a.x) ** 2 + (b.y - a.y) ** 2);
}

export interface Vehiculo { marca: string; modelo: string; anio: number; }
export interface VehiculoElectrico extends Vehiculo { autonomiaKm: number; cargaActual: number; }

export function kmDisponibles(vehiculo: VehiculoElectrico): number {
    return vehiculo.autonomiaKm * (vehiculo.cargaActual / 100);
}

export type ResultadoOperacion =
    | { exito: true; valor: number }
    | { exito: false; error: string };

export function mostrarResultado(resultado: ResultadoOperacion): string {
    if (resultado.exito) return `Resultado: ${resultado.valor}`;
    return `Error: ${resultado.error}`;
}

export function formatearPersonas(personas: { nombre: string; edad: number }[]): string[] {
    return personas.map(p => `${p.nombre} (${p.edad} anios)`);
}

console.log("producto:", describirProducto({ nombre: "Laptop", precio: 999, enStock: true }));
console.log("distancia:", distancia({ x: 0, y: 0 }, { x: 3, y: 4 }));
console.log("km:", kmDisponibles({ marca: "Tesla", modelo: "3", anio: 2023, autonomiaKm: 500, cargaActual: 80 }));
console.log("resultado:", mostrarResultado({ exito: true, valor: 42 }));
console.log("personas:", formatearPersonas([{ nombre: "Ana", edad: 25 }, { nombre: "Luis", edad: 30 }]));
