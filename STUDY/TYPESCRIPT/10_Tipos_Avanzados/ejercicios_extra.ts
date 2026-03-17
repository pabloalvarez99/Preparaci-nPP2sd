// ============================================================
// Tema 10 - Tipos Avanzados: Ejercicios Extra
// ============================================================
// Practica adicional: Type guards, assertion functions,
// narrowing avanzado y discriminated unions.
// ============================================================

// --- Tipos base ---

interface Circulo {
  tipo: "circulo";
  radio: number;
}

interface Rectangulo {
  tipo: "rectangulo";
  ancho: number;
  alto: number;
}

interface Triangulo {
  tipo: "triangulo";
  base: number;
  altura: number;
}

type Forma = Circulo | Rectangulo | Triangulo;

interface RespuestaExito<T> {
  ok: true;
  datos: T;
}

interface RespuestaError {
  ok: false;
  error: string;
  codigo: number;
}

type Respuesta<T> = RespuestaExito<T> | RespuestaError;

// ============================================================
// Ejercicio 1: Type Guard para Formas
// ============================================================
/**
 * Implementa type guards para cada tipo de forma y una funcion
 * que calcule el area de cualquier forma usando los guards.
 *
 * @param forma - Una forma geometrica (Circulo, Rectangulo o Triangulo)
 * @returns El area de la forma
 *
 * @example
 * calcularArea({ tipo: "circulo", radio: 5 })        // => 78.54 (aprox)
 * calcularArea({ tipo: "rectangulo", ancho: 4, alto: 6 }) // => 24
 * calcularArea({ tipo: "triangulo", base: 3, altura: 8 }) // => 12
 */
export function esCirculo(forma: Forma): forma is Circulo {
  // TODO: Implementar type guard
  return undefined as any;
}

export function esRectangulo(forma: Forma): forma is Rectangulo {
  // TODO: Implementar type guard
  return undefined as any;
}

export function esTriangulo(forma: Forma): forma is Triangulo {
  // TODO: Implementar type guard
  return undefined as any;
}

export function calcularArea(forma: Forma): number {
  // TODO: Implementar usando los type guards de arriba
  return undefined as any;
}

// ============================================================
// Ejercicio 2: Type Guard para Respuesta
// ============================================================
/**
 * Implementa un type guard que determine si una Respuesta es exitosa.
 * Luego crea una funcion que procese la respuesta de forma segura.
 *
 * @param respuesta - Respuesta que puede ser exito o error
 * @returns String describiendo el resultado
 *
 * @example
 * procesarRespuesta({ ok: true, datos: [1, 2, 3] })
 * // => "Exito: 3 elementos recibidos"
 * procesarRespuesta({ ok: false, error: "No encontrado", codigo: 404 })
 * // => "Error 404: No encontrado"
 */
export function esExito<T>(respuesta: Respuesta<T>): respuesta is RespuestaExito<T> {
  // TODO: Implementar type guard
  return undefined as any;
}

export function procesarRespuesta(respuesta: Respuesta<number[]>): string {
  // TODO: Implementar usando el type guard esExito
  return undefined as any;
}

// ============================================================
// Ejercicio 3: Assertion Function
// ============================================================
/**
 * Implementa una assertion function que valide que un valor
 * no es null ni undefined. Si lo es, debe lanzar un error.
 *
 * Luego usala en una funcion que procese un dato opcional.
 *
 * @param valor - Valor que puede ser null o undefined
 * @param mensaje - Mensaje de error personalizado
 * @throws Error si el valor es null o undefined
 *
 * @example
 * assertDefinido("hola", "Valor requerido")  // No lanza error
 * assertDefinido(null, "Valor requerido")     // Lanza Error: "Valor requerido"
 */
export function assertDefinido<T>(
  valor: T | null | undefined,
  mensaje: string
): asserts valor is T {
  // TODO: Implementar assertion function
}

export function procesarDatoOpcional(dato: string | null | undefined): string {
  // TODO: Usar assertDefinido y luego procesar el dato (convertir a mayusculas)
  return undefined as any;
}

// ============================================================
// Ejercicio 4: Type Guard con typeof e instanceof
// ============================================================
/**
 * Implementa una funcion que reciba un valor de tipo unknown
 * y lo convierta a string de forma segura segun su tipo real.
 *
 * Debe manejar: string, number, boolean, Date, Array, null, undefined, objetos.
 *
 * @param valor - Valor de tipo desconocido
 * @returns Representacion en string del valor
 *
 * @example
 * convertirAString("hola")           // => "hola"
 * convertirAString(42)               // => "42"
 * convertirAString(true)             // => "true"
 * convertirAString(null)             // => "null"
 * convertirAString(undefined)        // => "undefined"
 * convertirAString(new Date(...))    // => la fecha como ISO string
 * convertirAString([1, 2])           // => "[1,2]"
 * convertirAString({ a: 1 })         // => '{"a":1}'
 */
export function convertirAString(valor: unknown): string {
  // TODO: Implementar usando typeof, instanceof y narrowing
  return undefined as any;
}

// ============================================================
// Ejercicio 5: Exhaustive Check con never
// ============================================================
/**
 * Implementa una funcion que maneje todos los casos de un union type
 * y use never para verificar exhaustividad en compile-time.
 *
 * Si se agrega un nuevo tipo de notificacion, el compilador debe
 * avisar que falta manejar el caso.
 *
 * @param notificacion - Notificacion de cualquier tipo
 * @returns Texto formateado de la notificacion
 *
 * @example
 * formatearNotificacion({ tipo: "email", asunto: "Hola", destinatario: "ana@m.com" })
 * // => "Email para ana@m.com: Hola"
 * formatearNotificacion({ tipo: "sms", numero: "+123", mensaje: "Hola" })
 * // => "SMS a +123: Hola"
 * formatearNotificacion({ tipo: "push", titulo: "Alerta", cuerpo: "Nuevo mensaje" })
 * // => "Push - Alerta: Nuevo mensaje"
 */

interface NotificacionEmail {
  tipo: "email";
  asunto: string;
  destinatario: string;
}

interface NotificacionSMS {
  tipo: "sms";
  numero: string;
  mensaje: string;
}

interface NotificacionPush {
  tipo: "push";
  titulo: string;
  cuerpo: string;
}

type Notificacion = NotificacionEmail | NotificacionSMS | NotificacionPush;

function verificarExhaustivo(valor: never): never {
  throw new Error(`Caso no manejado: ${valor}`);
}

export function formatearNotificacion(notificacion: Notificacion): string {
  // TODO: Implementar con switch y usar verificarExhaustivo en default
  return undefined as any;
}

// ============================================================
// Pruebas basicas
// ============================================================
function main(): void {
  console.log("=== Tema 10: Ejercicios Extra - Type Guards ===\n");

  // Test Ejercicio 1
  console.log("Ej1 circulo:", calcularArea({ tipo: "circulo", radio: 5 }));
  console.log("Ej1 rect:", calcularArea({ tipo: "rectangulo", ancho: 4, alto: 6 }));
  console.log("Ej1 tri:", calcularArea({ tipo: "triangulo", base: 3, altura: 8 }));

  // Test Ejercicio 2
  console.log("Ej2 exito:", procesarRespuesta({ ok: true, datos: [1, 2, 3] }));
  console.log("Ej2 error:", procesarRespuesta({ ok: false, error: "No encontrado", codigo: 404 }));

  // Test Ejercicio 3
  console.log("Ej3:", procesarDatoOpcional("hola mundo"));
  try { procesarDatoOpcional(null); } catch (e: any) { console.log("Ej3 error:", e.message); }

  // Test Ejercicio 4
  console.log("Ej4:", convertirAString(42), convertirAString("hola"), convertirAString(null));

  // Test Ejercicio 5
  console.log("Ej5:", formatearNotificacion({ tipo: "email", asunto: "Hola", destinatario: "ana@m.com" }));
  console.log("Ej5:", formatearNotificacion({ tipo: "sms", numero: "+123", mensaje: "Hola" }));
}

main();
