export interface Animal { nombre: string; tipo: string; }
export interface Mascota extends Animal { duenio: string; vacunada: boolean; }

export function mascotasVacunadas(mascotas: Mascota[]): string[] {
    return mascotas.filter(m => m.vacunada).map(m => m.nombre);
}

export type Forma =
    | { tipo: "circulo"; radio: number }
    | { tipo: "rectangulo"; ancho: number; alto: number }
    | { tipo: "triangulo"; base: number; altura: number };

export function calcularArea(forma: Forma): number {
    switch (forma.tipo) {
        case "circulo": return Math.PI * forma.radio ** 2;
        case "rectangulo": return forma.ancho * forma.alto;
        case "triangulo": return (forma.base * forma.altura) / 2;
    }
}

export type ConNombre = { nombre: string };
export type ConId = ConNombre & { id: number };

export function encontrarPorIdMayor(items: ConId[]): ConId | null {
    if (items.length === 0) return null;
    return items.reduce((max, item) => item.id > max.id ? item : max, items[0]);
}

export interface Config { tema: "claro" | "oscuro"; idioma: "es" | "en" | "fr"; notificaciones: boolean; }

export function aplicarConfigDefecto(parcial: Partial<Config>): Config {
    return { tema: "claro", idioma: "es", notificaciones: true, ...parcial };
}

export function agruparPorTipo(items: { tipo: string; valor: number }[]): { [tipo: string]: number } {
    const result: { [tipo: string]: number } = {};
    for (const item of items) {
        result[item.tipo] = (result[item.tipo] || 0) + item.valor;
    }
    return result;
}

console.log("vacunadas:", mascotasVacunadas([
    { nombre: "Rex", tipo: "perro", duenio: "Ana", vacunada: true },
    { nombre: "Michi", tipo: "gato", duenio: "Luis", vacunada: false },
    { nombre: "Luna", tipo: "perro", duenio: "Maria", vacunada: true },
]));
console.log("area circulo:", calcularArea({ tipo: "circulo", radio: 5 }));
console.log("config:", aplicarConfigDefecto({ tema: "oscuro" }));
