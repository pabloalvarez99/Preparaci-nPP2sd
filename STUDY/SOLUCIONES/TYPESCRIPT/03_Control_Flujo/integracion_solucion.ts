// ============================================
// SOLUCION INTEGRACION - CONTROL DE FLUJO
// ============================================

interface ReporteNotas {
    promedio: number;
    maxima: number;
    minima: number;
    aprobados: number;
    reprobados: number;
    distribucion: { A: number; B: number; C: number; F: number };
}

function analizarCalificaciones(notas: number[]): ReporteNotas {
    let suma = 0;
    let maxima = -Infinity;
    let minima = Infinity;
    let aprobados = 0;
    let reprobados = 0;
    const dist = { A: 0, B: 0, C: 0, F: 0 };

    for (const nota of notas) {
        suma += nota;
        if (nota > maxima) maxima = nota;
        if (nota < minima) minima = nota;
        if (nota >= 60) aprobados++;
        else reprobados++;

        if (nota >= 90) dist.A++;
        else if (nota >= 70) dist.B++;
        else if (nota >= 60) dist.C++;
        else dist.F++;
    }

    return {
        promedio: suma / notas.length,
        maxima,
        minima,
        aprobados,
        reprobados,
        distribucion: dist
    };
}

const notas = [95, 82, 67, 45, 78, 91, 55, 73, 88, 60];
console.log(analizarCalificaciones(notas));
