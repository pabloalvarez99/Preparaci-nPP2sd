// ============================================
// EJERCICIOS BASICO - PROYECTO INTEGRADOR: CRUD
// ============================================
// Implementa las operaciones basicas del sistema de tareas.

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
}

/**
 * Implementa un gestor de tareas con operaciones CRUD.
 */
class GestorTareas {
    private tareas: Tarea[] = [];
    private nextId: number = 1;

    /** Crea una nueva tarea. Retorna la tarea creada con id asignado. */
    crear(datos: Omit<Tarea, "id" | "creadoEn">): Tarea {
        // TODO: asigna id, fecha de creacion y guarda
        return {} as Tarea;
    }

    /** Obtiene una tarea por id. */
    obtenerPorId(id: number): Tarea | undefined {
        // TODO
        return undefined;
    }

    /** Obtiene todas las tareas. */
    obtenerTodas(): Tarea[] {
        // TODO
        return [];
    }

    /** Actualiza una tarea existente. Retorna true si existia. */
    actualizar(id: number, datos: Partial<Omit<Tarea, "id" | "creadoEn">>): boolean {
        // TODO
        return false;
    }

    /** Elimina una tarea por id. Retorna true si existia. */
    eliminar(id: number): boolean {
        // TODO
        return false;
    }

    /** Cambia el estado de una tarea. */
    cambiarEstado(id: number, nuevoEstado: Estado): boolean {
        // TODO
        return false;
    }

    /** Retorna la cantidad total de tareas. */
    cantidad(): number {
        // TODO
        return 0;
    }
}

// Pruebas
const gestor = new GestorTareas();
gestor.crear({
    titulo: "Aprender TypeScript",
    descripcion: "Completar todos los ejercicios",
    prioridad: Prioridad.ALTA,
    estado: Estado.EN_PROGRESO,
    categoria: "estudio",
    fechaLimite: new Date("2024-12-31"),
    etiquetas: ["programacion", "typescript"]
});
gestor.crear({
    titulo: "Hacer ejercicio",
    descripcion: "Correr 30 minutos",
    prioridad: Prioridad.MEDIA,
    estado: Estado.PENDIENTE,
    categoria: "salud",
    fechaLimite: null,
    etiquetas: ["salud"]
});
console.log("Total:", gestor.cantidad());       // 2
console.log("Tarea 1:", gestor.obtenerPorId(1));
gestor.cambiarEstado(1, Estado.COMPLETADA);
console.log("Estado actualizado:", gestor.obtenerPorId(1)?.estado);
