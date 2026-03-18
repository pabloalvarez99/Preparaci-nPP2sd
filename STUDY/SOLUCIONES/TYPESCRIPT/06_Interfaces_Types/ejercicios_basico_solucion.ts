export interface Persona { nombre: string; edad: number; }

export function saludarPersona(persona: Persona): string {
    return `Hola, ${persona.nombre}! Tienes ${persona.edad} anios.`;
}

export type Color = "rojo" | "verde" | "azul";

export function colorAHex(color: Color): string {
    switch (color) {
        case "rojo": return "#FF0000";
        case "verde": return "#00FF00";
        case "azul": return "#0000FF";
    }
}

export function estadoUsuario(usuario: { nombre: string; activo: boolean }): string {
    return `${usuario.nombre} esta ${usuario.activo ? "activo" : "inactivo"}`;
}

export interface Rectangulo { ancho: number; alto: number; }

export function areaRectangulo(rect: Rectangulo): number {
    return rect.ancho * rect.alto;
}

export interface Entidad { readonly id: number; nombre: string; }

export function mostrarEntidad(entidad: Entidad): string {
    return `ID: ${entidad.id} - Nombre: ${entidad.nombre}`;
}

console.log("saludo:", saludarPersona({ nombre: "Ana", edad: 25 }));
console.log("color:", colorAHex("rojo"));
console.log("estado:", estadoUsuario({ nombre: "Luis", activo: true }));
console.log("area:", areaRectangulo({ ancho: 5, alto: 3 }));
console.log("entidad:", mostrarEntidad({ id: 1, nombre: "Producto A" }));
