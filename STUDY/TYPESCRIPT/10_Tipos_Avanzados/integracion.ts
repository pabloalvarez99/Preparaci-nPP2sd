// ============================================================
// Tema 10 - Tipos Avanzados: Proyecto de Integracion
// ============================================================
// Proyecto: Sistema de Validacion de Esquemas Tipado
//
// Combina mapped types, conditional types, template literals,
// utility types, type guards y assertion functions para crear
// un mini-framework de validacion de datos con tipos seguros.
// ============================================================

// --- Tipos del sistema ---

/**
 * Tipos de campo soportados por el validador
 */
type TipoCampo = "string" | "number" | "boolean" | "email" | "fecha";

/**
 * Definicion de un campo del esquema
 */
interface DefinicionCampo {
  tipo: TipoCampo;
  requerido: boolean;
  minLength?: number;
  maxLength?: number;
  min?: number;
  max?: number;
}

/**
 * Esquema de ejemplo para un formulario de registro
 */
const esquemaRegistro = {
  nombre: { tipo: "string" as const, requerido: true, minLength: 2, maxLength: 50 },
  email: { tipo: "email" as const, requerido: true },
  edad: { tipo: "number" as const, requerido: true, min: 18, max: 120 },
  aceptaTerminos: { tipo: "boolean" as const, requerido: true },
  fechaNacimiento: { tipo: "fecha" as const, requerido: false },
};

type EsquemaRegistro = typeof esquemaRegistro;

/**
 * Resultado de validacion de un campo individual
 */
interface ResultadoValidacionCampo {
  valido: boolean;
  errores: string[];
}

/**
 * Resultado de validacion completa del formulario
 */
interface ResultadoValidacion<T> {
  valido: boolean;
  errores: Record<string, string[]>;
  datos: Partial<T> | null;
}

// ============================================================
// Ejercicio 1: TipoDesdeDefinicion (Mapped + Conditional)
// ============================================================
/**
 * Crea un tipo mapeado que, dado un esquema, genere la interfaz
 * correspondiente. Cada TipoCampo debe mapearse al tipo TS correcto:
 * - "string" | "email" => string
 * - "number" => number
 * - "boolean" => boolean
 * - "fecha" => Date
 *
 * Los campos con requerido: false deben ser opcionales.
 *
 * Este ejercicio es a nivel de tipos. Crea el type alias y luego
 * implementa la funcion que cree un objeto con valores por defecto.
 *
 * @returns Objeto con valores por defecto para el esquema de registro
 */

// TODO: Definir el conditional type MapearTipoCampo<T extends TipoCampo>
// que mapee cada TipoCampo a su tipo TypeScript correspondiente

// TODO: Definir el mapped type TipoDesdeEsquema<T> que genere la interfaz

export function crearValoresPorDefecto(): Record<string, any> {
  // TODO: Retornar un objeto con valores por defecto para cada campo del esquemaRegistro
  // nombre: "", email: "", edad: 0, aceptaTerminos: false, fechaNacimiento: null
  return undefined as any;
}

// ============================================================
// Ejercicio 2: validarCampo (Type Guards + Logica)
// ============================================================
/**
 * Implementa una funcion que valide un valor individual contra
 * la definicion de su campo. Debe verificar:
 * - Tipo correcto (usando typeof y type guards)
 * - Si es requerido y esta vacio/null
 * - minLength/maxLength para strings
 * - min/max para numeros
 * - Formato basico de email (contiene @ y .)
 *
 * @param valor - El valor a validar
 * @param definicion - La definicion del campo
 * @returns Resultado con valido y lista de errores
 *
 * @example
 * validarCampo("Ana", { tipo: "string", requerido: true, minLength: 2 })
 * // => { valido: true, errores: [] }
 * validarCampo("", { tipo: "string", requerido: true, minLength: 2 })
 * // => { valido: false, errores: ["Campo requerido", "Longitud minima: 2"] }
 */
export function validarCampo(
  valor: unknown,
  definicion: DefinicionCampo
): ResultadoValidacionCampo {
  // TODO: Implementar validacion completa
  return undefined as any;
}

// ============================================================
// Ejercicio 3: validarFormulario (Integracion Completa)
// ============================================================
/**
 * Implementa la funcion principal que valide un formulario
 * completo contra un esquema. Debe:
 * - Iterar sobre cada campo del esquema
 * - Usar validarCampo para cada uno
 * - Acumular errores por campo
 * - Retornar los datos limpios si todo es valido
 *
 * @param datos - Objeto con los datos del formulario
 * @param esquema - Esquema de validacion
 * @returns Resultado completo de la validacion
 *
 * @example
 * validarFormulario(
 *   { nombre: "Ana", email: "ana@mail.com", edad: 25, aceptaTerminos: true },
 *   esquemaRegistro
 * )
 * // => { valido: true, errores: {}, datos: { nombre: "Ana", ... } }
 */
export function validarFormulario(
  datos: Record<string, unknown>,
  esquema: Record<string, DefinicionCampo>
): ResultadoValidacion<Record<string, unknown>> {
  // TODO: Implementar validacion completa del formulario
  return undefined as any;
}

// ============================================================
// Ejercicio 4: assertFormularioValido (Assertion Function)
// ============================================================
/**
 * Crea una assertion function que lance un error si el formulario
 * no es valido, incluyendo en el mensaje todos los errores encontrados.
 *
 * @param datos - Datos del formulario
 * @param esquema - Esquema de validacion
 * @throws Error con descripcion de todos los errores
 */
export function assertFormularioValido(
  datos: Record<string, unknown>,
  esquema: Record<string, DefinicionCampo>
): asserts datos is Record<string, string | number | boolean | Date> {
  // TODO: Usar validarFormulario y lanzar error si no es valido
}

// ============================================================
// Ejercicio 5: crearValidador (Factory con Generics)
// ============================================================
/**
 * Crea una funcion factory que reciba un esquema y retorne
 * un objeto validador con metodos utiles:
 * - validar(datos): valida el formulario completo
 * - esCampoValido(campo, valor): valida un campo individual
 * - obtenerCamposRequeridos(): retorna lista de campos requeridos
 * - obtenerEsquema(): retorna el esquema actual
 *
 * @param esquema - Esquema de validacion
 * @returns Objeto validador con metodos
 *
 * @example
 * const validador = crearValidador(esquemaRegistro);
 * validador.validar({ nombre: "Ana", ... });
 * validador.esCampoValido("nombre", "Ana");
 * validador.obtenerCamposRequeridos(); // => ["nombre", "email", "edad", "aceptaTerminos"]
 */
export function crearValidador(esquema: Record<string, DefinicionCampo>) {
  // TODO: Implementar factory que retorne el objeto validador
  return undefined as any;
}

// ============================================================
// Pruebas basicas
// ============================================================
function main(): void {
  console.log("=== Tema 10: Integracion - Sistema de Validacion ===\n");

  // Test Ejercicio 1
  console.log("Ej1 - Valores por defecto:", crearValoresPorDefecto());

  // Test Ejercicio 2
  console.log("Ej2 - Validar string:", validarCampo("Ana", { tipo: "string", requerido: true, minLength: 2 }));
  console.log("Ej2 - Validar vacio:", validarCampo("", { tipo: "string", requerido: true, minLength: 2 }));

  // Test Ejercicio 3
  const datosValidos = { nombre: "Ana", email: "ana@mail.com", edad: 25, aceptaTerminos: true };
  console.log("Ej3 - Formulario valido:", validarFormulario(datosValidos, esquemaRegistro));

  const datosInvalidos = { nombre: "", email: "sinArroba", edad: 15, aceptaTerminos: false };
  console.log("Ej3 - Formulario invalido:", validarFormulario(datosInvalidos, esquemaRegistro));

  // Test Ejercicio 4
  try {
    assertFormularioValido(datosValidos, esquemaRegistro);
    console.log("Ej4 - Assert paso correctamente");
  } catch (e: any) {
    console.log("Ej4 - Assert fallo:", e.message);
  }

  // Test Ejercicio 5
  const validador = crearValidador(esquemaRegistro);
  console.log("Ej5 - Validador creado:", validador);
}

main();
