// ============================================
// INTEGRACION - CONTROL DE FLUJO
// ============================================
// Combina todos los conceptos de control de flujo en un mini-proyecto.

/**
 * Analiza un array de calificaciones y retorna un reporte.
 *
 * Debe incluir:
 * - promedio: promedio de notas
 * - maxima: nota mas alta
 * - minima: nota mas baja
 * - aprobados: cantidad con nota >= 60
 * - reprobados: cantidad con nota < 60
 * - distribucion: objeto con rangos "A" (>=90), "B" (>=70), "C" (>=60), "F" (<60)
 */
interface ReporteNotas {
    promedio: number;
    maxima: number;
    minima: number;
    aprobados: number;
    reprobados: number;
    distribucion: { A: number; B: number; C: number; F: number };
}

function analizarCalificaciones(notas: number[]): ReporteNotas {
    // TODO: usa for, if/else, switch y acumuladores para generar el reporte
    return {
        promedio: 0,
        maxima: 0,
        minima: 0,
        aprobados: 0,
        reprobados: 0,
        distribucion: { A: 0, B: 0, C: 0, F: 0 }
    };
}

// Pruebas
const notas = [95, 82, 67, 45, 78, 91, 55, 73, 88, 60];
const reporte = analizarCalificaciones(notas);
console.log(reporte);
// Esperado:
// promedio: 73.4, maxima: 95, minima: 45
// aprobados: 7, reprobados: 3
// distribucion: { A: 2, B: 4, C: 1, F: 3 }
