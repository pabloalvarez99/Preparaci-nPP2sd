export interface Diccionario { [palabra: string]: string[]; }

export function buscarSinonimos(diccionario: Diccionario, palabra: string): string[] {
    return diccionario[palabra] || [];
}

export type Respuesta =
    | { tipo: "texto"; contenido: string }
    | { tipo: "numero"; contenido: number }
    | { tipo: "lista"; contenido: string[] };

export function respuestaAString(respuesta: Respuesta): string {
    switch (respuesta.tipo) {
        case "texto": return respuesta.contenido;
        case "numero": return String(respuesta.contenido);
        case "lista": return respuesta.contenido.join(", ");
    }
}

export function ordenarPorValor(items: { valor: number; nombre: string }[]): { valor: number; nombre: string }[] {
    return [...items].sort((a, b) => a.valor - b.valor);
}

export interface Usuario { nombre: string; email: string; activo: boolean; rol: "admin" | "usuario" | "moderador"; }

export function crearUsuario(datos: Partial<Usuario>): Usuario {
    return {
        nombre: "Anonimo",
        email: "sin@email.com",
        activo: true,
        rol: "usuario",
        ...datos
    };
}

export function construirObjeto(pares: { clave: string; valor: unknown }[]): { [clave: string]: unknown } {
    const result: { [clave: string]: unknown } = {};
    for (const par of pares) {
        result[par.clave] = par.valor;
    }
    return result;
}

const dic: Diccionario = { feliz: ["contento", "alegre", "dichoso"], triste: ["melancolico", "abatido"] };
console.log("sinonimos:", buscarSinonimos(dic, "feliz"));
console.log("texto:", respuestaAString({ tipo: "texto", contenido: "hola" }));
console.log("ordenar:", ordenarPorValor([{ valor: 3, nombre: "C" }, { valor: 1, nombre: "A" }, { valor: 2, nombre: "B" }]));
console.log("usuario:", crearUsuario({ nombre: "Ana", rol: "admin" }));
