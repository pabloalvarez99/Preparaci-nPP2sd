// ============================================================
// Tema 10 - Tipos Avanzados: Ejercicios Avanzados
// ============================================================
// Nivel avanzado: Template literal types, tipos recursivos
// y combinaciones complejas de tipos.
// ============================================================

// ============================================================
// Ejercicio 1: Template Literal Type para Eventos
// ============================================================
/**
 * Crea un sistema de eventos tipado usando template literal types.
 *
 * Define un tipo EventoDOM que genere nombres de eventos como:
 * "onClick", "onHover", "onFocus", "onBlur"
 *
 * Luego crea una funcion que registre un handler para un evento.
 * El nombre del evento debe ser validado por el tipo.
 *
 * @param elemento - Nombre del elemento
 * @param evento - Nombre del evento (debe seguir el patron "on" + Accion)
 * @param handler - Funcion callback
 * @returns Objeto con la descripcion del registro
 *
 * @example
 * registrarEvento("boton", "onClick", () => console.log("click!"))
 * // => { elemento: "boton", evento: "onClick", registrado: true }
 */

type AccionDOM = "Click" | "Hover" | "Focus" | "Blur";
// TODO: Definir EventoDOM usando template literal types
// type EventoDOM = ...

export function registrarEvento(
  elemento: string,
  evento: `on${AccionDOM}`,
  handler: () => void
): { elemento: string; evento: string; registrado: boolean } {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Ejercicio 2: Template Literal Type para Rutas API
// ============================================================
/**
 * Crea un tipo para rutas de API REST tipadas.
 *
 * Las rutas deben seguir el patron: "/api/{recurso}" o "/api/{recurso}/{id}"
 * donde recurso es "usuarios" | "productos" | "pedidos"
 *
 * Implementa una funcion que construya la URL completa.
 *
 * @param base - URL base del servidor
 * @param ruta - Ruta tipada de la API
 * @returns URL completa
 *
 * @example
 * construirURL("https://miapi.com", "/api/usuarios")
 * // => "https://miapi.com/api/usuarios"
 * construirURL("https://miapi.com", "/api/productos/42")
 * // => "https://miapi.com/api/productos/42"
 */

type Recurso = "usuarios" | "productos" | "pedidos";
// TODO: Definir RutaAPI usando template literal types
// type RutaAPI = ...

export function construirURL(
  base: string,
  ruta: `/api/${Recurso}` | `/api/${Recurso}/${number}`
): string {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Ejercicio 3: Tipo Recursivo "AplanarObjeto"
// ============================================================
/**
 * Implementa una funcion que aplane un objeto anidado,
 * concatenando las claves con un punto como separador.
 *
 * @param obj - Objeto posiblemente anidado
 * @param prefijo - Prefijo para las claves (usado en recursion)
 * @returns Objeto plano con claves concatenadas
 *
 * @example
 * aplanarObjeto({ a: 1, b: { c: 2, d: { e: 3 } } })
 * // => { "a": 1, "b.c": 2, "b.d.e": 3 }
 */
export function aplanarObjeto(
  obj: Record<string, any>,
  prefijo: string = ""
): Record<string, number | string | boolean> {
  // TODO: Implementar recursivamente
  return undefined as any;
}

// ============================================================
// Ejercicio 4: DeepReadonly Recursivo
// ============================================================
/**
 * Crea un tipo DeepReadonly<T> que haga inmutable un objeto
 * de forma recursiva (incluyendo objetos anidados).
 *
 * Luego implementa una funcion que aplique inmutabilidad profunda.
 *
 * @param obj - Cualquier objeto, posiblemente anidado
 * @returns Copia profundamente inmutable del objeto
 *
 * @example
 * const obj = deepFreeze({ a: 1, b: { c: 2 } });
 * // obj.a = 5;       // ERROR en compilacion
 * // obj.b.c = 10;    // ERROR en compilacion tambien
 */

// TODO: Definir DeepReadonly<T> aqui (tipo recursivo)
// type DeepReadonly<T> = ...

export function deepFreeze<T extends object>(obj: T): any /* TODO: cambiar a DeepReadonly<T> */ {
  // TODO: Implementar - congelar recursivamente
  return undefined as any;
}

// ============================================================
// Ejercicio 5: Template Literal Type para CSS
// ============================================================
/**
 * Crea un tipo que represente valores CSS validos para
 * propiedades comunes. Los valores deben seguir el patron:
 * "{numero}{unidad}" donde unidad es "px" | "rem" | "em" | "%"
 *
 * Implementa una funcion que construya un objeto de estilos tipado.
 *
 * @param propiedad - Nombre de la propiedad CSS
 * @param valor - Valor numerico
 * @param unidad - Unidad CSS
 * @returns Objeto con la propiedad y su valor formateado
 *
 * @example
 * crearEstilo("width", 100, "px")
 * // => { propiedad: "width", valor: "100px" }
 * crearEstilo("fontSize", 1.5, "rem")
 * // => { propiedad: "fontSize", valor: "1.5rem" }
 */

type UnidadCSS = "px" | "rem" | "em" | "%";
type PropiedadCSS = "width" | "height" | "margin" | "padding" | "fontSize";

export function crearEstilo(
  propiedad: PropiedadCSS,
  valor: number,
  unidad: UnidadCSS
): { propiedad: PropiedadCSS; valor: `${number}${UnidadCSS}` } {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Pruebas basicas
// ============================================================
function main(): void {
  console.log("=== Tema 10: Ejercicios Avanzados - Tipos Avanzados ===\n");

  console.log("Ej1:", registrarEvento("boton", "onClick", () => {}));
  console.log("Ej2:", construirURL("https://api.com", "/api/usuarios"));
  console.log("Ej3:", aplanarObjeto({ a: 1, b: { c: 2, d: { e: 3 } } }));
  console.log("Ej4:", deepFreeze({ x: 1, y: { z: 2 } }));
  console.log("Ej5:", crearEstilo("width", 100, "px"));
}

main();
