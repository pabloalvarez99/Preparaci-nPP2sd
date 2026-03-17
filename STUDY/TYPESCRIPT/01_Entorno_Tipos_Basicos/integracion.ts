/**
 * Integracion - Entorno y Tipos Basicos
 * Ejercicio que combina todos los conceptos del tema.
 *
 * Escenario: Crear un sistema de validacion de datos de un formulario simple.
 * Los datos llegan como unknown y debemos validarlos y tiparlos correctamente.
 */

/**
 * Valida que un valor sea un string no vacio.
 * Retorna el string si es valido, o null si no lo es.
 * Ejemplo: validarTexto("hola") => "hola", validarTexto("") => null, validarTexto(42) => null
 */
function validarTexto(valor: unknown): string | null {
  // TODO: verifica que sea string y no este vacio
  return null;
}

/**
 * Valida que un valor sea un numero positivo.
 * Retorna el numero si es valido, o null si no lo es.
 * Ejemplo: validarNumeroPositivo(5) => 5, validarNumeroPositivo(-1) => null
 */
function validarNumeroPositivo(valor: unknown): number | null {
  // TODO: verifica que sea number y sea mayor que 0
  return null;
}

/**
 * Recibe los datos "crudos" de un formulario (todos como unknown) y retorna
 * un objeto con los datos validados o un mensaje de error.
 * Campos esperados:
 * - nombre: debe ser string no vacio
 * - edad: debe ser number positivo
 * - email: debe ser string no vacio
 *
 * Si todos son validos retorna: { valido: true, datos: { nombre, edad, email } }
 * Si alguno falla retorna: { valido: false, error: "Campo {nombre_campo} invalido" }
 * (retorna el error del primer campo invalido que encuentre, en el orden nombre, edad, email)
 */
function validarFormulario(
  nombre: unknown,
  edad: unknown,
  email: unknown
): { valido: boolean; datos?: { nombre: string; edad: number; email: string }; error?: string } {
  // TODO: usa validarTexto y validarNumeroPositivo para validar cada campo
  return { valido: false, error: "" };
}

// --- Main ---
function main(): void {
  console.log("--- Validaciones individuales ---");
  console.log("validarTexto('Ana'):", validarTexto("Ana"));
  console.log("validarTexto(''):", validarTexto(""));
  console.log("validarTexto(123):", validarTexto(123));
  console.log("validarNumeroPositivo(25):", validarNumeroPositivo(25));
  console.log("validarNumeroPositivo(-5):", validarNumeroPositivo(-5));

  console.log("\n--- Formulario completo ---");
  console.log("Datos validos:", validarFormulario("Ana", 25, "ana@mail.com"));
  console.log("Nombre vacio:", validarFormulario("", 25, "ana@mail.com"));
  console.log("Edad negativa:", validarFormulario("Ana", -5, "ana@mail.com"));
  console.log("Email invalido:", validarFormulario("Ana", 25, 12345));
}

main();
