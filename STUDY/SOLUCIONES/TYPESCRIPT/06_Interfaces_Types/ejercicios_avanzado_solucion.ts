export type EstadoPeticion =
    | { estado: "cargando" }
    | { estado: "exito"; datos: string; codigoHttp: number }
    | { estado: "error"; mensaje: string; codigoHttp: number };

export function describirPeticion(peticion: EstadoPeticion): string {
    switch (peticion.estado) {
        case "cargando": return "Cargando...";
        case "exito": return `OK (${peticion.codigoHttp}): ${peticion.datos}`;
        case "error": return `Error (${peticion.codigoHttp}): ${peticion.mensaje}`;
    }
}

export interface Resultado<T> { ok: boolean; valor?: T; error?: string; }

export function procesarResultado(resultado: Resultado<number>): number {
    if (resultado.ok && resultado.valor !== undefined) return resultado.valor * 2;
    return -1;
}

export interface NodoArbol { valor: number; izquierda?: NodoArbol; derecha?: NodoArbol; }

export function sumarArbol(nodo: NodoArbol | undefined): number {
    if (!nodo) return 0;
    return nodo.valor + sumarArbol(nodo.izquierda) + sumarArbol(nodo.derecha);
}

export interface NotificacionBase { id: number; fecha: string; leida: boolean; }
export interface NotificacionEmail extends NotificacionBase { tipo: "email"; asunto: string; remitente: string; }
export interface NotificacionSMS extends NotificacionBase { tipo: "sms"; telefono: string; mensaje: string; }
export interface NotificacionPush extends NotificacionBase { tipo: "push"; titulo: string; }
export type Notificacion = NotificacionEmail | NotificacionSMS | NotificacionPush;

export function resumenNotificaciones(notificaciones: Notificacion[]): { emails: number; sms: number; push: number; noLeidas: number } {
    const result = { emails: 0, sms: 0, push: 0, noLeidas: 0 };
    for (const n of notificaciones) {
        if (n.tipo === "email") result.emails++;
        else if (n.tipo === "sms") result.sms++;
        else result.push++;
        if (!n.leida) result.noLeidas++;
    }
    return result;
}

export function mayusculizar(obj: { [clave: string]: string | number }): { [clave: string]: string | number } {
    const result: { [clave: string]: string | number } = {};
    for (const key in obj) {
        result[key] = typeof obj[key] === "string" ? (obj[key] as string).toUpperCase() : obj[key];
    }
    return result;
}

console.log("peticion:", describirPeticion({ estado: "exito", datos: "OK", codigoHttp: 200 }));
console.log("resultado:", procesarResultado({ ok: true, valor: 21 }));
const arbol: NodoArbol = { valor: 1, izquierda: { valor: 2, izquierda: { valor: 4 }, derecha: { valor: 5 } }, derecha: { valor: 3 } };
console.log("sumaArbol:", sumarArbol(arbol));
console.log("mayus:", mayusculizar({ nombre: "ana", edad: 25, ciudad: "madrid" }));
