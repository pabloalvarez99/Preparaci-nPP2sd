// ============================================
// INTEGRACION - PROYECTO INTEGRADOR: SISTEMA COMPLETO
// ============================================
// Combina todos los componentes en un sistema funcional.

// --- Tipos y Enums ---
enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";

interface Tarea {
    id: number;
    titulo: string;
    descripcion: string;
    prioridad: Prioridad;
    estado: Estado;
    categoria: Categoria;
    fechaLimite: Date | null;
    etiquetas: string[];
    creadoEn: Date;
    actualizadoEn: Date;
}

type CrearTareaDTO = Omit<Tarea, "id" | "creadoEn" | "actualizadoEn">;

// --- Sistema de Eventos ---
type EventoTipo = "creada" | "actualizada" | "eliminada" | "completada";
type Listener = (tipo: EventoTipo, data: any) => void;

class EventBus {
    private listeners: Listener[] = [];

    subscribe(listener: Listener): void {
        // TODO
    }

    publish(tipo: EventoTipo, data: any): void {
        // TODO
    }
}

// --- Repositorio Generico ---
class Repository<T extends { id: number }> {
    protected items: T[] = [];
    protected nextId: number = 1;

    add(item: Omit<T, "id">): T {
        // TODO: asigna id y guarda
        return {} as T;
    }

    findById(id: number): T | undefined {
        // TODO
        return undefined;
    }

    findAll(): T[] {
        // TODO
        return [];
    }

    update(id: number, data: Partial<T>): boolean {
        // TODO
        return false;
    }

    delete(id: number): boolean {
        // TODO
        return false;
    }

    count(): number {
        // TODO
        return 0;
    }
}

// --- Servicio de Tareas ---
class TareaService {
    private repo: Repository<Tarea>;
    private eventBus: EventBus;

    constructor() {
        this.repo = new Repository<Tarea>();
        this.eventBus = new EventBus();
    }

    /** Crea una tarea y emite evento. */
    crear(datos: CrearTareaDTO): Tarea {
        // TODO: agrega fechas, guarda en repo, emite evento
        return {} as Tarea;
    }

    /** Completa una tarea y emite evento. */
    completar(id: number): boolean {
        // TODO: cambia estado y emite evento
        return false;
    }

    /** Filtra tareas por estado. */
    obtenerPorEstado(estado: Estado): Tarea[] {
        // TODO
        return [];
    }

    /** Busca tareas por texto en titulo/descripcion. */
    buscar(texto: string): Tarea[] {
        // TODO
        return [];
    }

    /** Genera estadisticas. */
    estadisticas(): {
        total: number;
        pendientes: number;
        enProgreso: number;
        completadas: number;
        canceladas: number;
    } {
        // TODO
        return { total: 0, pendientes: 0, enProgreso: 0, completadas: 0, canceladas: 0 };
    }

    /** Registra un listener de eventos. */
    onEvento(listener: Listener): void {
        this.eventBus.subscribe(listener);
    }

    /** Serializa todas las tareas a JSON. */
    exportar(): string {
        // TODO
        return "";
    }
}

// --- PROGRAMA PRINCIPAL ---
function main(): void {
    const servicio = new TareaService();

    // Registrar listener de eventos
    servicio.onEvento((tipo, data) => {
        console.log(`[EVENTO] ${tipo}:`, data?.titulo || data?.id || data);
    });

    // Crear tareas
    servicio.crear({
        titulo: "Completar curso TypeScript",
        descripcion: "Terminar los 12 temas del curso",
        prioridad: Prioridad.ALTA,
        estado: Estado.EN_PROGRESO,
        categoria: "estudio",
        fechaLimite: new Date("2024-12-31"),
        etiquetas: ["typescript", "programacion"]
    });

    servicio.crear({
        titulo: "Ir al gimnasio",
        descripcion: "Sesion de piernas",
        prioridad: Prioridad.MEDIA,
        estado: Estado.PENDIENTE,
        categoria: "salud",
        fechaLimite: null,
        etiquetas: ["ejercicio"]
    });

    servicio.crear({
        titulo: "Entregar informe",
        descripcion: "Informe mensual para el jefe",
        prioridad: Prioridad.CRITICA,
        estado: Estado.PENDIENTE,
        categoria: "trabajo",
        fechaLimite: new Date("2024-03-15"),
        etiquetas: ["urgente", "trabajo"]
    });

    // Mostrar estadisticas
    console.log("\n=== Estadisticas ===");
    console.log(servicio.estadisticas());

    // Completar una tarea
    servicio.completar(1);

    // Buscar
    console.log("\n=== Busqueda: 'informe' ===");
    console.log(servicio.buscar("informe"));

    // Filtrar
    console.log("\n=== Pendientes ===");
    console.log(servicio.obtenerPorEstado(Estado.PENDIENTE));

    // Exportar
    console.log("\n=== Export JSON ===");
    console.log(servicio.exportar());

    console.log("\n=== Estadisticas finales ===");
    console.log(servicio.estadisticas());
}

main();
