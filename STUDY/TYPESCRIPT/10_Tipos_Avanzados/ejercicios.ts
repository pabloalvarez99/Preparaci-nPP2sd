// ============================================================
// Tema 10 - Tipos Avanzados: Ejercicios Generales
// ============================================================
// Estos ejercicios cubren utility types integrados de TypeScript
// y su aplicacion practica en escenarios reales.
// ============================================================

// --- Tipos base para los ejercicios ---

interface Usuario {
  id: number;
  nombre: string;
  email: string;
  edad: number;
  activo: boolean;
  rol: "admin" | "editor" | "viewer";
  direccion: {
    calle: string;
    ciudad: string;
    codigoPostal: string;
  };
}

interface Producto {
  id: number;
  nombre: string;
  precio: number;
  categoria: string;
  stock: number;
  descripcion: string;
}

// ============================================================
// Ejercicio 1: crearActualizacionParcial
// ============================================================
/**
 * Crea una funcion que reciba un usuario completo y un objeto
 * parcial con los campos a actualizar. Debe retornar un nuevo
 * usuario con los campos actualizados.
 *
 * Usa Partial<T> para tipar el parametro de actualizacion.
 *
 * @param usuario - El usuario original completo
 * @param cambios - Objeto parcial con los campos a modificar
 * @returns Un nuevo objeto Usuario con los cambios aplicados
 *
 * @example
 * const usr = { id: 1, nombre: "Ana", email: "ana@mail.com", edad: 25, activo: true, rol: "viewer", direccion: { calle: "Calle 1", ciudad: "Madrid", codigoPostal: "28001" } };
 * crearActualizacionParcial(usr, { nombre: "Ana Maria", edad: 26 })
 * // => { ...usr, nombre: "Ana Maria", edad: 26 }
 */
export function crearActualizacionParcial(
  usuario: Usuario,
  cambios: Partial<Usuario>
): Usuario {
  // TODO: Implementar - combinar usuario con cambios
  return undefined as any;
}

// ============================================================
// Ejercicio 2: seleccionarCamposProducto
// ============================================================
/**
 * Crea una funcion que reciba un producto y retorne solo
 * los campos de presentacion: nombre, precio y categoria.
 *
 * Usa Pick<T, K> para definir el tipo de retorno.
 *
 * @param producto - El producto completo
 * @returns Objeto con solo nombre, precio y categoria
 *
 * @example
 * const prod = { id: 1, nombre: "Laptop", precio: 999, categoria: "Tech", stock: 10, descripcion: "..." };
 * seleccionarCamposProducto(prod)
 * // => { nombre: "Laptop", precio: 999, categoria: "Tech" }
 */
export function seleccionarCamposProducto(
  producto: Producto
): Pick<Producto, "nombre" | "precio" | "categoria"> {
  // TODO: Implementar - extraer solo los campos indicados
  return undefined as any;
}

// ============================================================
// Ejercicio 3: crearDiccionarioUsuarios
// ============================================================
/**
 * Crea una funcion que reciba un array de usuarios y retorne
 * un diccionario/mapa donde la clave es el id (como string)
 * y el valor es el usuario.
 *
 * Usa Record<K, V> para tipar el retorno.
 *
 * @param usuarios - Array de usuarios
 * @returns Diccionario indexado por id
 *
 * @example
 * crearDiccionarioUsuarios([{ id: 1, nombre: "Ana", ... }, { id: 2, nombre: "Luis", ... }])
 * // => { "1": { id: 1, nombre: "Ana", ... }, "2": { id: 2, nombre: "Luis", ... } }
 */
export function crearDiccionarioUsuarios(
  usuarios: Usuario[]
): Record<string, Usuario> {
  // TODO: Implementar - crear diccionario a partir del array
  return undefined as any;
}

// ============================================================
// Ejercicio 4: obtenerTipoRetorno
// ============================================================
/**
 * Dada la siguiente funcion de ejemplo, crea un tipo que extraiga
 * su tipo de retorno usando ReturnType, y luego crea una funcion
 * que genere un valor por defecto de ese tipo.
 *
 * Usa ReturnType<T> y Parameters<T>.
 *
 * @returns Un objeto con la estructura por defecto del resultado de procesarDatos
 *
 * @example
 * generarResultadoPorDefecto()
 * // => { exito: false, datos: [], total: 0 }
 */

function procesarDatos(filtro: string, pagina: number): { exito: boolean; datos: string[]; total: number } {
  return { exito: true, datos: [], total: 0 };
}

type ResultadoProcesamiento = ReturnType<typeof procesarDatos>;

export function generarResultadoPorDefecto(): ResultadoProcesamiento {
  // TODO: Implementar - retornar un objeto por defecto del tipo ResultadoProcesamiento
  return undefined as any;
}

// ============================================================
// Ejercicio 5: omitirCamposSensibles
// ============================================================
/**
 * Crea una funcion que reciba un usuario y retorne una version
 * "publica" sin los campos sensibles (email, direccion).
 *
 * Usa Omit<T, K> para definir el tipo de retorno.
 *
 * @param usuario - El usuario completo
 * @returns Usuario sin campos sensibles
 *
 * @example
 * const usr = { id: 1, nombre: "Ana", email: "ana@mail.com", edad: 25, activo: true, rol: "viewer", direccion: { ... } };
 * omitirCamposSensibles(usr)
 * // => { id: 1, nombre: "Ana", edad: 25, activo: true, rol: "viewer" }
 */
export function omitirCamposSensibles(
  usuario: Usuario
): Omit<Usuario, "email" | "direccion"> {
  // TODO: Implementar - retornar usuario sin email ni direccion
  return undefined as any;
}

// ============================================================
// Pruebas basicas
// ============================================================
function main(): void {
  console.log("=== Tema 10: Ejercicios Generales - Tipos Avanzados ===\n");

  // Test Ejercicio 1
  const usuario: Usuario = {
    id: 1, nombre: "Ana", email: "ana@mail.com", edad: 25,
    activo: true, rol: "viewer",
    direccion: { calle: "Calle 1", ciudad: "Madrid", codigoPostal: "28001" }
  };
  console.log("Ej1:", crearActualizacionParcial(usuario, { nombre: "Ana Maria", edad: 26 }));

  // Test Ejercicio 2
  const producto: Producto = { id: 1, nombre: "Laptop", precio: 999, categoria: "Tech", stock: 10, descripcion: "Portatil" };
  console.log("Ej2:", seleccionarCamposProducto(producto));

  // Test Ejercicio 3
  console.log("Ej3:", crearDiccionarioUsuarios([usuario]));

  // Test Ejercicio 4
  console.log("Ej4:", generarResultadoPorDefecto());

  // Test Ejercicio 5
  console.log("Ej5:", omitirCamposSensibles(usuario));
}

main();
