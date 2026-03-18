enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";
interface Tarea { id: number; titulo: string; descripcion: string; prioridad: Prioridad; estado: Estado; categoria: Categoria; fechaLimite: Date | null; etiquetas: string[]; creadoEn: Date; actualizadoEn: Date; }
type CrearTareaDTO = Omit<Tarea, "id" | "creadoEn" | "actualizadoEn">;
type EventoTipo = "creada" | "actualizada" | "eliminada" | "completada";
type Listener = (tipo: EventoTipo, data: any) => void;

class EventBus {
    private listeners: Listener[] = [];
    subscribe(listener: Listener): void { this.listeners.push(listener); }
    publish(tipo: EventoTipo, data: any): void { this.listeners.forEach(l => l(tipo, data)); }
}

class Repository<T extends { id: number }> {
    protected items: T[] = [];
    protected nextId: number = 1;
    add(item: Omit<T, "id">): T { const r = { ...item, id: this.nextId++ } as T; this.items.push(r); return r; }
    findById(id: number): T | undefined { return this.items.find(i => i.id === id); }
    findAll(): T[] { return [...this.items]; }
    update(id: number, data: Partial<T>): boolean {
        const item = this.findById(id);
        if (!item) return false;
        Object.assign(item, data);
        return true;
    }
    delete(id: number): boolean {
        const idx = this.items.findIndex(i => i.id === id);
        if (idx === -1) return false;
        this.items.splice(idx, 1); return true;
    }
    count(): number { return this.items.length; }
}

class TareaService {
    private repo = new Repository<Tarea>();
    private eventBus = new EventBus();

    crear(datos: CrearTareaDTO): Tarea {
        const ahora = new Date();
        const tarea = this.repo.add({ ...datos, creadoEn: ahora, actualizadoEn: ahora } as Omit<Tarea, "id">);
        this.eventBus.publish("creada", tarea);
        return tarea;
    }
    completar(id: number): boolean {
        const ok = this.repo.update(id, { estado: Estado.COMPLETADA, actualizadoEn: new Date() } as Partial<Tarea>);
        if (ok) this.eventBus.publish("completada", { id });
        return ok;
    }
    obtenerPorEstado(estado: Estado): Tarea[] { return this.repo.findAll().filter(t => t.estado === estado); }
    buscar(texto: string): Tarea[] {
        const t = texto.toLowerCase();
        return this.repo.findAll().filter(ta => ta.titulo.toLowerCase().includes(t) || ta.descripcion.toLowerCase().includes(t));
    }
    estadisticas() {
        const all = this.repo.findAll();
        return {
            total: all.length,
            pendientes: all.filter(t => t.estado === Estado.PENDIENTE).length,
            enProgreso: all.filter(t => t.estado === Estado.EN_PROGRESO).length,
            completadas: all.filter(t => t.estado === Estado.COMPLETADA).length,
            canceladas: all.filter(t => t.estado === Estado.CANCELADA).length,
        };
    }
    onEvento(listener: Listener): void { this.eventBus.subscribe(listener); }
    exportar(): string { return JSON.stringify(this.repo.findAll(), null, 2); }
}

const servicio = new TareaService();
servicio.onEvento((tipo, data) => console.log(`[EVENTO] ${tipo}:`, data?.titulo || data?.id || data));
servicio.crear({ titulo: "Completar curso TS", descripcion: "12 temas", prioridad: Prioridad.ALTA, estado: Estado.EN_PROGRESO, categoria: "estudio", fechaLimite: new Date("2024-12-31"), etiquetas: ["typescript"] });
servicio.crear({ titulo: "Ir al gimnasio", descripcion: "Piernas", prioridad: Prioridad.MEDIA, estado: Estado.PENDIENTE, categoria: "salud", fechaLimite: null, etiquetas: ["ejercicio"] });
servicio.crear({ titulo: "Entregar informe", descripcion: "Mensual", prioridad: Prioridad.CRITICA, estado: Estado.PENDIENTE, categoria: "trabajo", fechaLimite: new Date("2024-03-15"), etiquetas: ["urgente"] });
console.log("\n=== Estadisticas ===", servicio.estadisticas());
servicio.completar(1);
console.log("\n=== Busqueda: 'informe' ===", servicio.buscar("informe"));
console.log("\n=== Pendientes ===", servicio.obtenerPorEstado(Estado.PENDIENTE));
console.log("\n=== Estadisticas finales ===", servicio.estadisticas());
