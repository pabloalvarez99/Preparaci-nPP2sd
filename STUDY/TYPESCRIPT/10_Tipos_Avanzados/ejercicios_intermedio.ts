// ============================================================
// Tema 10 - Tipos Avanzados: Ejercicios Intermedios
// ============================================================
// Nivel intermedio: Mapped types, conditional types e infer.
// ============================================================

// --- Tipos base ---

interface Formulario {
  nombre: string;
  email: string;
  edad: number;
  aceptaTerminos: boolean;
}

interface Respuesta<T> {
  datos: T;
  error: string | null;
  codigo: number;
}

// ============================================================
// Ejercicio 1: Crear Mapped Type "Nullable"
// ============================================================
/**
 * Crea un tipo mapeado Nullable<T> que tome un tipo objeto
 * y haga que cada propiedad pueda ser tambien null.
 *
 * Luego implementa la funcion que recibe un Formulario y
 * retorna un Nullable<Formulario> con todos los campos en null.
 *
 * @returns Objeto con todas las propiedades del formulario en null
 *
 * @example
 * crearFormularioVacio()
 * // => { nombre: null, email: null, edad: null, aceptaTerminos: null }
 */

// TODO: Definir el tipo Nullable<T> aqui
// type Nullable<T> = ...

export function crearFormularioVacio(): any /* TODO: cambiar a Nullable<Formulario> */ {
  // TODO: Implementar - retornar formulario con todos los campos en null
  return undefined as any;
}

// ============================================================
// Ejercicio 2: Crear Mapped Type "Validadores"
// ============================================================
/**
 * Crea un tipo mapeado Validadores<T> que para cada propiedad
 * de T, genere una funcion validadora que recibe el valor de
 * esa propiedad y retorna boolean.
 *
 * Luego implementa validadores para el tipo Formulario.
 *
 * @returns Objeto con funciones validadoras para cada campo
 *
 * @example
 * const v = crearValidadoresFormulario();
 * v.nombre("Ana")       // => true
 * v.nombre("")          // => false
 * v.edad(25)            // => true
 * v.edad(-1)            // => false
 * v.email("a@b.com")    // => true
 * v.email("invalido")   // => false
 * v.aceptaTerminos(true) // => true
 */

// TODO: Definir el tipo Validadores<T> aqui
// type Validadores<T> = ...

export function crearValidadoresFormulario(): any /* TODO: cambiar a Validadores<Formulario> */ {
  // TODO: Implementar validadores para cada campo
  // nombre: no vacio
  // email: contiene "@"
  // edad: mayor que 0 y menor que 150
  // aceptaTerminos: debe ser true
  return undefined as any;
}

// ============================================================
// Ejercicio 3: Conditional Type "ExtraerTiposDatos"
// ============================================================
/**
 * Crea un conditional type ExtraerDatos<T> que:
 * - Si T es Respuesta<infer U>, extrae U (el tipo de datos)
 * - Si T es Promise<infer U>, extrae U
 * - En cualquier otro caso, retorna T tal cual
 *
 * Luego implementa una funcion que demuestre el uso.
 *
 * @param respuesta - Una Respuesta que contiene un array de strings
 * @returns Solo los datos extraidos de la respuesta
 *
 * @example
 * extraerDatos({ datos: ["a", "b"], error: null, codigo: 200 })
 * // => ["a", "b"]
 */

// TODO: Definir el tipo ExtraerDatos<T> aqui
// type ExtraerDatos<T> = ...

export function extraerDatos(respuesta: Respuesta<string[]>): string[] {
  // TODO: Implementar - extraer solo los datos de la respuesta
  return undefined as any;
}

// ============================================================
// Ejercicio 4: Mapped Type con Filtrado "SoloStrings"
// ============================================================
/**
 * Crea un tipo mapeado SoloStrings<T> que mantenga solo las
 * propiedades de T cuyo valor sea de tipo string.
 * Las demas propiedades deben excluirse (usar never).
 *
 * Luego implementa la funcion que filtra un objeto dejando
 * solo sus propiedades string.
 *
 * @param obj - Objeto del tipo Formulario
 * @returns Objeto con solo las propiedades que son string
 *
 * @example
 * filtrarSoloStrings({ nombre: "Ana", email: "ana@m.com", edad: 25, aceptaTerminos: true })
 * // => { nombre: "Ana", email: "ana@m.com" }
 */

// TODO: Definir el tipo SoloStrings<T> aqui
// type SoloStrings<T> = ...

export function filtrarSoloStrings(obj: Formulario): { nombre: string; email: string } {
  // TODO: Implementar - retornar solo las propiedades que son string
  return undefined as any;
}

// ============================================================
// Ejercicio 5: Conditional Type con Inferencia "TipoDeArray"
// ============================================================
/**
 * Crea un conditional type TipoDeArray<T> que:
 * - Si T es un array, extrae el tipo de sus elementos
 * - Si no es un array, retorna never
 *
 * Luego implementa la funcion que recibe un array y retorna
 * su primer elemento (con tipo correctamente inferido).
 *
 * @param arr - Un array de cualquier tipo
 * @returns El primer elemento del array, o undefined si esta vacio
 *
 * @example
 * primerElemento([1, 2, 3])     // => 1 (tipo number)
 * primerElemento(["a", "b"])    // => "a" (tipo string)
 * primerElemento([])            // => undefined
 */

// TODO: Definir el tipo TipoDeArray<T> aqui
// type TipoDeArray<T> = ...

export function primerElemento<T>(arr: T[]): T | undefined {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Pruebas basicas
// ============================================================
function main(): void {
  console.log("=== Tema 10: Ejercicios Intermedios - Tipos Avanzados ===\n");

  console.log("Ej1:", crearFormularioVacio());
  console.log("Ej2:", crearValidadoresFormulario());
  console.log("Ej3:", extraerDatos({ datos: ["hola", "mundo"], error: null, codigo: 200 }));
  console.log("Ej4:", filtrarSoloStrings({ nombre: "Ana", email: "ana@m.com", edad: 25, aceptaTerminos: true }));
  console.log("Ej5:", primerElemento([10, 20, 30]));
}

main();
