enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";

interface Tarea {
    id: number; titulo: string; descripcion: string; prioridad: Prioridad;
    estado: Estado; categoria: Categoria; fechaLimite: Date | null;
    etiquetas: string[]; creadoEn: Date;
}

class GestorTareas {
    private tareas: Tarea[] = [];
    private nextId: number = 1;

    crear(datos: Omit<Tarea, "id" | "creadoEn">): Tarea {
        const tarea: Tarea = { ...datos, id: this.nextId++, creadoEn: new Date() };
        this.tareas.push(tarea);
        return tarea;
    }
    obtenerPorId(id: number): Tarea | undefined { return this.tareas.find(t => t.id === id); }
    obtenerTodas(): Tarea[] { return [...this.tareas]; }
    actualizar(id: number, datos: Partial<Omit<Tarea, "id" | "creadoEn">>): boolean {
        const t = this.tareas.find(t => t.id === id);
        if (!t) return false;
        Object.assign(t, datos);
        return true;
    }
    eliminar(id: number): boolean {
        const idx = this.tareas.findIndex(t => t.id === id);
        if (idx === -1) return false;
        this.tareas.splice(idx, 1); return true;
    }
    cambiarEstado(id: number, nuevoEstado: Estado): boolean { return this.actualizar(id, { estado: nuevoEstado }); }
    cantidad(): number { return this.tareas.length; }
}

const gestor = new GestorTareas();
gestor.crear({ titulo: "Aprender TS", descripcion: "Ejercicios", prioridad: Prioridad.ALTA, estado: Estado.EN_PROGRESO, categoria: "estudio", fechaLimite: new Date("2024-12-31"), etiquetas: ["ts"] });
gestor.crear({ titulo: "Ejercicio", descripcion: "Correr", prioridad: Prioridad.MEDIA, estado: Estado.PENDIENTE, categoria: "salud", fechaLimite: null, etiquetas: ["salud"] });
console.log("Total:", gestor.cantidad());
gestor.cambiarEstado(1, Estado.COMPLETADA);
console.log("Tarea 1:", gestor.obtenerPorId(1));
