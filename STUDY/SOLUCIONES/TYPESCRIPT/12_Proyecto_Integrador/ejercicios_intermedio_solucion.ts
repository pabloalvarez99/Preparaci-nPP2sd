enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";
interface Tarea { id: number; titulo: string; descripcion: string; prioridad: Prioridad; estado: Estado; categoria: Categoria; fechaLimite: Date | null; etiquetas: string[]; creadoEn: Date; }
interface FiltrosTarea { estado?: Estado; prioridad?: Prioridad; categoria?: Categoria; etiqueta?: string; busqueda?: string; }
interface Estadisticas { total: number; porEstado: Record<string, number>; porPrioridad: Record<string, number>; porCategoria: Record<string, number>; vencidas: number; }

function filtrarTareas(tareas: Tarea[], filtros: FiltrosTarea): Tarea[] {
    return tareas.filter(t => {
        if (filtros.estado !== undefined && t.estado !== filtros.estado) return false;
        if (filtros.prioridad !== undefined && t.prioridad !== filtros.prioridad) return false;
        if (filtros.categoria && t.categoria !== filtros.categoria) return false;
        if (filtros.etiqueta && !t.etiquetas.includes(filtros.etiqueta)) return false;
        if (filtros.busqueda) { const b = filtros.busqueda.toLowerCase(); if (!t.titulo.toLowerCase().includes(b) && !t.descripcion.toLowerCase().includes(b)) return false; }
        return true;
    });
}

function ordenarTareas(tareas: Tarea[], campo: "titulo" | "prioridad" | "fechaLimite" | "creadoEn", asc = true): Tarea[] {
    return [...tareas].sort((a, b) => {
        let va: any = a[campo], vb: any = b[campo];
        if (va === null) return 1; if (vb === null) return -1;
        if (typeof va === "string") return asc ? va.localeCompare(vb) : vb.localeCompare(va);
        return asc ? va - vb : vb - va;
    });
}

function generarEstadisticas(tareas: Tarea[]): Estadisticas {
    const stats: Estadisticas = { total: tareas.length, porEstado: {}, porPrioridad: {}, porCategoria: {}, vencidas: 0 };
    const ahora = new Date();
    for (const t of tareas) {
        stats.porEstado[Estado[t.estado]] = (stats.porEstado[Estado[t.estado]] || 0) + 1;
        stats.porPrioridad[Prioridad[t.prioridad]] = (stats.porPrioridad[Prioridad[t.prioridad]] || 0) + 1;
        stats.porCategoria[t.categoria] = (stats.porCategoria[t.categoria] || 0) + 1;
        if (t.fechaLimite && t.fechaLimite < ahora && t.estado !== Estado.COMPLETADA) stats.vencidas++;
    }
    return stats;
}

function agruparPorCategoria(tareas: Tarea[]): Record<Categoria, Tarea[]> {
    const result = {} as Record<Categoria, Tarea[]>;
    for (const t of tareas) {
        if (!result[t.categoria]) result[t.categoria] = [];
        result[t.categoria].push(t);
    }
    return result;
}

function buscarTareas(tareas: Tarea[], texto: string): Tarea[] {
    const t = texto.toLowerCase();
    return tareas.filter(ta => ta.titulo.toLowerCase().includes(t) || ta.descripcion.toLowerCase().includes(t));
}

console.log("Filtros y estadisticas implementados");
