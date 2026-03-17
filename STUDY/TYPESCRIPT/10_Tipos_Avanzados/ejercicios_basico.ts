// ============================================================
// Tema 10 - Tipos Avanzados: Ejercicios Basicos
// ============================================================
// Nivel basico: Uso de utility types integrados de TypeScript.
// Partial, Required, Readonly, Pick, Omit, Record.
// ============================================================

// --- Tipos base ---

interface Configuracion {
  tema: string;
  idioma: string;
  notificaciones: boolean;
  tamanoFuente: number;
  modoOscuro: boolean;
}

interface Tarea {
  id: number;
  titulo: string;
  descripcion?: string;
  completada: boolean;
  prioridad: "baja" | "media" | "alta";
}

// ============================================================
// Ejercicio 1: aplicarConfiguracionParcial
// ============================================================
/**
 * Recibe una configuracion base y una configuracion parcial
 * del usuario. Retorna la configuracion final combinando ambas.
 * Los valores del usuario sobreescriben los de la base.
 *
 * @param base - Configuracion completa por defecto
 * @param parcial - Configuracion parcial del usuario
 * @returns Configuracion final combinada
 *
 * @example
 * const base = { tema: "claro", idioma: "es", notificaciones: true, tamanoFuente: 14, modoOscuro: false };
 * aplicarConfiguracionParcial(base, { modoOscuro: true, tamanoFuente: 16 })
 * // => { tema: "claro", idioma: "es", notificaciones: true, tamanoFuente: 16, modoOscuro: true }
 */
export function aplicarConfiguracionParcial(
  base: Configuracion,
  parcial: Partial<Configuracion>
): Configuracion {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Ejercicio 2: hacerTareaRequerida
// ============================================================
/**
 * Recibe una tarea que puede tener campos opcionales y retorna
 * una version donde TODOS los campos son obligatorios.
 * Si la descripcion no esta presente, asigna "Sin descripcion".
 *
 * Usa Required<T> para el tipo de retorno.
 *
 * @param tarea - Tarea con campos posiblemente opcionales
 * @returns Tarea con todos los campos garantizados
 *
 * @example
 * hacerTareaRequerida({ id: 1, titulo: "Test", completada: false, prioridad: "alta" })
 * // => { id: 1, titulo: "Test", descripcion: "Sin descripcion", completada: false, prioridad: "alta" }
 */
export function hacerTareaRequerida(tarea: Tarea): Required<Tarea> {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Ejercicio 3: congelarObjeto
// ============================================================
/**
 * Recibe cualquier objeto y retorna una version de solo lectura
 * (inmutable). Usa Readonly<T> para el tipo de retorno.
 *
 * @param objeto - Cualquier objeto
 * @returns Version de solo lectura del objeto
 *
 * @example
 * const config = congelarObjeto({ tema: "oscuro", idioma: "es" });
 * // config.tema = "claro"; // ERROR: no se puede asignar a propiedad de solo lectura
 */
export function congelarObjeto<T extends object>(objeto: T): Readonly<T> {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Ejercicio 4: crearResumenTarea
// ============================================================
/**
 * Recibe una tarea completa y retorna un resumen con solo
 * los campos titulo, completada y prioridad.
 *
 * Usa Pick<T, K> para el tipo de retorno.
 *
 * @param tarea - Tarea completa
 * @returns Resumen con titulo, completada y prioridad
 *
 * @example
 * crearResumenTarea({ id: 1, titulo: "Estudiar TS", descripcion: "...", completada: false, prioridad: "alta" })
 * // => { titulo: "Estudiar TS", completada: false, prioridad: "alta" }
 */
export function crearResumenTarea(
  tarea: Tarea
): Pick<Tarea, "titulo" | "completada" | "prioridad"> {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Ejercicio 5: crearContadorPorCategoria
// ============================================================
/**
 * Recibe un array de strings (categorias) y retorna un objeto
 * Record donde cada categoria es una clave y el valor es la
 * cantidad de veces que aparece.
 *
 * Usa Record<string, number> para el tipo de retorno.
 *
 * @param categorias - Array de nombres de categorias
 * @returns Diccionario con el conteo de cada categoria
 *
 * @example
 * crearContadorPorCategoria(["tech", "salud", "tech", "tech", "salud"])
 * // => { "tech": 3, "salud": 2 }
 */
export function crearContadorPorCategoria(
  categorias: string[]
): Record<string, number> {
  // TODO: Implementar
  return undefined as any;
}

// ============================================================
// Pruebas basicas
// ============================================================
function main(): void {
  console.log("=== Tema 10: Ejercicios Basicos - Tipos Avanzados ===\n");

  // Test Ejercicio 1
  const base: Configuracion = { tema: "claro", idioma: "es", notificaciones: true, tamanoFuente: 14, modoOscuro: false };
  console.log("Ej1:", aplicarConfiguracionParcial(base, { modoOscuro: true, tamanoFuente: 16 }));

  // Test Ejercicio 2
  const tarea: Tarea = { id: 1, titulo: "Estudiar", completada: false, prioridad: "alta" };
  console.log("Ej2:", hacerTareaRequerida(tarea));

  // Test Ejercicio 3
  const congelado = congelarObjeto({ nombre: "Test", valor: 42 });
  console.log("Ej3:", congelado);

  // Test Ejercicio 4
  const tareaCompleta: Tarea = { id: 1, titulo: "Estudiar TS", descripcion: "Tema 10", completada: false, prioridad: "alta" };
  console.log("Ej4:", crearResumenTarea(tareaCompleta));

  // Test Ejercicio 5
  console.log("Ej5:", crearContadorPorCategoria(["tech", "salud", "tech", "tech", "salud"]));
}

main();
