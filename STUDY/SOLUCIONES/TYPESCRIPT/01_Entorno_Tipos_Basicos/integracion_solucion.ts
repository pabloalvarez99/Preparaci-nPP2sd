/**
 * Solucion integracion - Entorno y Tipos Basicos
 */

function validarTexto(valor: unknown): string | null {
  if (typeof valor === "string" && valor.length > 0) {
    return valor;
  }
  return null;
}

function validarNumeroPositivo(valor: unknown): number | null {
  if (typeof valor === "number" && valor > 0) {
    return valor;
  }
  return null;
}

function validarFormulario(
  nombre: unknown,
  edad: unknown,
  email: unknown
): { valido: boolean; datos?: { nombre: string; edad: number; email: string }; error?: string } {
  const nombreValidado = validarTexto(nombre);
  if (nombreValidado === null) {
    return { valido: false, error: "Campo nombre invalido" };
  }

  const edadValidada = validarNumeroPositivo(edad);
  if (edadValidada === null) {
    return { valido: false, error: "Campo edad invalido" };
  }

  const emailValidado = validarTexto(email);
  if (emailValidado === null) {
    return { valido: false, error: "Campo email invalido" };
  }

  return {
    valido: true,
    datos: {
      nombre: nombreValidado,
      edad: edadValidada,
      email: emailValidado,
    },
  };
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
