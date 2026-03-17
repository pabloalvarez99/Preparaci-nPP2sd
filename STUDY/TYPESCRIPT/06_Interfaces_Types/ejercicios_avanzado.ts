/**
 * Ejercicios avanzado - Interfaces y Types
 * Tema 06: Discriminated unions, tipos complejos, composicion de interfaces.
 */

/**
 * Implementa un discriminated union para representar el estado de una peticion HTTP.
 * Los posibles estados son:
 * - { estado: "cargando" }
 * - { estado: "exito"; datos: string; codigoHttp: number }
 * - { estado: "error"; mensaje: string; codigoHttp: number }
 *
 * Implementa la funcion que recibe un EstadoPeticion y retorna un mensaje legible:
 * - "cargando" => "Cargando..."
 * - "exito" => "OK ({codigoHttp}): {datos}"
 * - "error" => "Error ({codigoHttp}): {mensaje}"
 */
export type EstadoPeticion =
  | { estado: "cargando" }
  | { estado: "exito"; datos: string; codigoHttp: number }
  | { estado: "error"; mensaje: string; codigoHttp: number };

export function describirPeticion(peticion: EstadoPeticion): string {
  // TODO: implementa la logica
  return "";
}

/**
 * Define una interface generica Resultado<T> que tenga:
 * - ok: boolean
 * - valor?: T (presente si ok es true)
 * - error?: string (presente si ok es false)
 *
 * Implementa la funcion que recibe un Resultado<number> y retorna
 * el valor multiplicado por 2 si fue exitoso, o -1 si fue error.
 */
export interface Resultado<T> {
  ok: boolean;
  valor?: T;
  error?: string;
}

export function procesarResultado(resultado: Resultado<number>): number {
  // TODO: implementa la logica
  return -1;
}

/**
 * Define un type que represente un arbol binario de numeros.
 * Cada nodo tiene: valor (number), izquierda? (Nodo), derecha? (Nodo).
 * Implementa la funcion que suma todos los valores del arbol recursivamente.
 */
export interface NodoArbol {
  valor: number;
  izquierda?: NodoArbol;
  derecha?: NodoArbol;
}

export function sumarArbol(nodo: NodoArbol | undefined): number {
  // TODO: implementa la logica recursiva
  return 0;
}

/**
 * Define interfaces para un sistema de notificaciones:
 * - NotificacionBase: { id: number; fecha: string; leida: boolean }
 * - NotificacionEmail extends NotificacionBase: { tipo: "email"; asunto: string; remitente: string }
 * - NotificacionSMS extends NotificacionBase: { tipo: "sms"; telefono: string; mensaje: string }
 * - NotificacionPush extends NotificacionBase: { tipo: "push"; titulo: string }
 *
 * Define un union type Notificacion = NotificacionEmail | NotificacionSMS | NotificacionPush
 *
 * Implementa la funcion que recibe un array de Notificacion y retorna
 * un resumen: { emails: number; sms: number; push: number; noLeidas: number }
 */
export interface NotificacionBase {
  id: number;
  fecha: string;
  leida: boolean;
}

export interface NotificacionEmail extends NotificacionBase {
  tipo: "email";
  asunto: string;
  remitente: string;
}

export interface NotificacionSMS extends NotificacionBase {
  tipo: "sms";
  telefono: string;
  mensaje: string;
}

export interface NotificacionPush extends NotificacionBase {
  tipo: "push";
  titulo: string;
}

export type Notificacion = NotificacionEmail | NotificacionSMS | NotificacionPush;

export function resumenNotificaciones(
  notificaciones: Notificacion[]
): { emails: number; sms: number; push: number; noLeidas: number } {
  // TODO: implementa la logica
  return { emails: 0, sms: 0, push: 0, noLeidas: 0 };
}

/**
 * Implementa un type mapped/utility manualmente:
 * Recibe un objeto y retorna una copia donde todos los valores string
 * se convierten a mayusculas, y los numeros se mantienen igual.
 * @param obj - Objeto con valores string o number
 * @returns Copia con strings en mayusculas
 */
export function mayusculizar(
  obj: { [clave: string]: string | number }
): { [clave: string]: string | number } {
  // TODO: implementa la logica
  return {};
}

function main(): void {
  console.log("peticion:", describirPeticion({ estado: "exito", datos: "OK", codigoHttp: 200 }));
  console.log("resultado:", procesarResultado({ ok: true, valor: 21 }));
  const arbol: NodoArbol = {
    valor: 1,
    izquierda: { valor: 2, izquierda: { valor: 4 }, derecha: { valor: 5 } },
    derecha: { valor: 3 },
  };
  console.log("sumaArbol:", sumarArbol(arbol));
  console.log("notif:", resumenNotificaciones([
    { id: 1, fecha: "2024-01-01", leida: false, tipo: "email", asunto: "Hola", remitente: "a@b.com" },
    { id: 2, fecha: "2024-01-02", leida: true, tipo: "sms", telefono: "123", mensaje: "Test" },
    { id: 3, fecha: "2024-01-03", leida: false, tipo: "push", titulo: "Alerta" },
  ]));
  console.log("mayus:", mayusculizar({ nombre: "ana", edad: 25, ciudad: "madrid" }));
}

main();
