// ============================================
// EJERCICIOS - PROYECTO INTEGRADOR: MODELOS
// ============================================
// Define los tipos, interfaces y enums del sistema de gestion de tareas.

/** Prioridad de una tarea */
enum Prioridad {
    // TODO: define BAJA, MEDIA, ALTA, CRITICA
}

/** Estado de una tarea */
enum Estado {
    // TODO: define PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA
}

/** Categoria de tarea */
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";

/** Interfaz base para toda entidad con id */
interface Entidad {
    id: number;
    creadoEn: Date;
    actualizadoEn: Date;
}

/** Interfaz para una tarea */
interface Tarea extends Entidad {
    titulo: string;
    descripcion: string;
    prioridad: Prioridad;
    estado: Estado;
    categoria: Categoria;
    fechaLimite: Date | null;
    etiquetas: string[];
    subtareas: SubTarea[];
}

/** Sub-tarea dentro de una tarea */
interface SubTarea {
    id: number;
    titulo: string;
    completada: boolean;
}

/** Datos para crear una tarea (sin id ni fechas automaticas) */
type CrearTareaDTO = Omit<Tarea, "id" | "creadoEn" | "actualizadoEn" | "estado"> & {
    estado?: Estado;
};

/** Datos para actualizar una tarea (todo opcional excepto id) */
type ActualizarTareaDTO = Partial<Omit<Tarea, "id" | "creadoEn" | "actualizadoEn">>;

/** Filtros para buscar tareas */
interface FiltrosTarea {
    estado?: Estado;
    prioridad?: Prioridad;
    categoria?: Categoria;
    etiqueta?: string;
    busqueda?: string; // busca en titulo y descripcion
    desdeFecha?: Date;
    hastaFecha?: Date;
}

/** Estadisticas del sistema */
interface Estadisticas {
    total: number;
    porEstado: Record<string, number>;
    porPrioridad: Record<string, number>;
    porCategoria: Record<string, number>;
    completadasEstaSemana: number;
    vencidas: number;
}

// Exporta todo (simulado - en un proyecto real serian exports)
console.log("Modelos definidos correctamente");
