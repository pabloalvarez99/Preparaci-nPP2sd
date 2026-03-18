enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";
interface Tarea { id: number; titulo: string; descripcion: string; prioridad: Prioridad; estado: Estado; categoria: Categoria; fechaLimite: Date | null; etiquetas: string[]; creadoEn: Date; }

function serializarTareas(tareas: Tarea[]): string { return JSON.stringify(tareas); }

function deserializarTareas(json: string): Tarea[] {
    return JSON.parse(json, (key, value) => {
        if ((key === "fechaLimite" || key === "creadoEn") && value) return new Date(value);
        return value;
    });
}

function exportarCSV(tareas: Tarea[]): string {
    const header = "id,titulo,prioridad,estado,categoria,fechaLimite,etiquetas";
    const rows = tareas.map(t =>
        `${t.id},"${t.titulo}",${Prioridad[t.prioridad]},${Estado[t.estado]},${t.categoria},${t.fechaLimite?.toISOString() || ""},"${t.etiquetas.join(";")}"`
    );
    return [header, ...rows].join("\n");
}

function importarCSV(csv: string): Tarea[] {
    const lines = csv.split("\n").slice(1);
    return lines.filter(l => l.trim()).map((line, i) => {
        const parts = line.split(",").map(p => p.replace(/"/g, ""));
        return {
            id: parseInt(parts[0]), titulo: parts[1],
            descripcion: "", prioridad: Prioridad[parts[2] as keyof typeof Prioridad],
            estado: Estado[parts[3] as keyof typeof Estado], categoria: parts[4] as Categoria,
            fechaLimite: parts[5] ? new Date(parts[5]) : null,
            etiquetas: parts[6] ? parts[6].split(";") : [], creadoEn: new Date()
        };
    });
}

function generarReporte(tareas: Tarea[]): string {
    let r = "=== REPORTE DE TAREAS ===\n";
    r += `Total: ${tareas.length}\n\n`;
    const porEstado: Record<string, Tarea[]> = {};
    for (const t of tareas) {
        const e = Estado[t.estado];
        if (!porEstado[e]) porEstado[e] = [];
        porEstado[e].push(t);
    }
    for (const [estado, ts] of Object.entries(porEstado)) {
        r += `--- ${estado} (${ts.length}) ---\n`;
        ts.forEach(t => r += `  [${Prioridad[t.prioridad]}] ${t.titulo}\n`);
    }
    return r;
}

const tareas: Tarea[] = [{ id: 1, titulo: "Estudiar", descripcion: "TS", prioridad: Prioridad.ALTA, estado: Estado.EN_PROGRESO, categoria: "estudio", fechaLimite: new Date("2024-12-31"), etiquetas: ["ts"], creadoEn: new Date("2024-01-15") }];
console.log(exportarCSV(tareas));
console.log(generarReporte(tareas));
