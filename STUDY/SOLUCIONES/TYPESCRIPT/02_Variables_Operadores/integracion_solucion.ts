/**
 * SOLUCION - Integracion - Variables y Operadores
 * Ejercicio que combina todos los conceptos del tema.
 *
 * Escenario: Crear una calculadora de presupuesto simple que recibe ingresos
 * y gastos, calcula totales y genera un resumen formateado.
 */

/**
 * Recibe un array de numeros (ingresos) y retorna la suma total.
 * Ejemplo: sumarIngresos([1000, 500, 200]) => 1700
 */
function sumarIngresos(ingresos: number[]): number {
  let total = 0;
  for (const ingreso of ingresos) {
    total += ingreso;
  }
  return total;
}

/**
 * Recibe un array de objetos con nombre y monto de gasto.
 * Retorna la suma total de todos los gastos.
 * Ejemplo: sumarGastos([{nombre: "Alquiler", monto: 800}, {nombre: "Comida", monto: 300}]) => 1100
 */
function sumarGastos(gastos: { nombre: string; monto: number }[]): number {
  let total = 0;
  for (const gasto of gastos) {
    total += gasto.monto;
  }
  return total;
}

/**
 * Recibe ingresos totales y gastos totales. Retorna un objeto resumen con:
 * - ingresos: total de ingresos
 * - gastos: total de gastos
 * - balance: ingresos - gastos
 * - estado: "superavit" si balance > 0, "equilibrio" si balance === 0, "deficit" si balance < 0
 * - porcentajeGasto: que porcentaje de los ingresos representan los gastos (redondeado a 2 decimales)
 *
 * Ejemplo: generarResumen(1700, 1100) =>
 *   { ingresos: 1700, gastos: 1100, balance: 600, estado: "superavit", porcentajeGasto: 64.71 }
 */
function generarResumen(
  ingresos: number,
  gastos: number
): {
  ingresos: number;
  gastos: number;
  balance: number;
  estado: string;
  porcentajeGasto: number;
} {
  const balance = ingresos - gastos;
  let estado: string;
  if (balance > 0) {
    estado = "superavit";
  } else if (balance === 0) {
    estado = "equilibrio";
  } else {
    estado = "deficit";
  }
  const porcentajeGasto = Math.round((gastos / ingresos) * 10000) / 100;
  return { ingresos, gastos, balance, estado, porcentajeGasto };
}

/**
 * Recibe el objeto resumen y retorna un string formateado con template literals.
 * Formato (cada linea separada por \n):
 * "=== RESUMEN PRESUPUESTO ==="
 * "Ingresos: ${ingresos}"
 * "Gastos: ${gastos} (${porcentajeGasto}%)"
 * "Balance: ${balance}"
 * "Estado: ${estado}"
 */
function formatearResumen(resumen: {
  ingresos: number;
  gastos: number;
  balance: number;
  estado: string;
  porcentajeGasto: number;
}): string {
  return `=== RESUMEN PRESUPUESTO ===\nIngresos: ${resumen.ingresos}\nGastos: ${resumen.gastos} (${resumen.porcentajeGasto}%)\nBalance: ${resumen.balance}\nEstado: ${resumen.estado}`;
}

// --- Main ---
function main(): void {
  const ingresos = [1500, 500, 200];
  const gastos = [
    { nombre: "Alquiler", monto: 800 },
    { nombre: "Comida", monto: 300 },
    { nombre: "Transporte", monto: 150 },
  ];

  const totalIngresos = sumarIngresos(ingresos);
  const totalGastos = sumarGastos(gastos);
  const resumen = generarResumen(totalIngresos, totalGastos);
  console.log(formatearResumen(resumen));
}

main();
