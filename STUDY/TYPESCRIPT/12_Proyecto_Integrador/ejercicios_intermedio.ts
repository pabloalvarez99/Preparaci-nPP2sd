// ============================================
// EJERCICIOS INTERMEDIO - PROYECTO INTEGRADOR: FILTROS Y STATS
// ============================================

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

interface FiltrosTarea {
    estado?: Estado;
    prioridad?: Prioridad;
    categoria?: Categoria;
    etiqueta?: string;
    busqueda?: string;
}

interface Estadisticas {
    total: number;
    porEstado: Record<string, number>;
    porPrioridad: Record<string, number>;
    porCategoria: Record<string, number>;
    vencidas: number;
}

/**
 * Filtra tareas segun los filtros proporcionados.
 * Todos los filtros son opcionales y se combinan con AND.
 */
function filtrarTareas(tareas: Tarea[], filtros: FiltrosTarea): Tarea[] {
    // TODO: aplica todos los filtros que esten definidos
    return [];
}

/**
 * Ordena tareas por un campo dado.
 */
function ordenarTareas(
    tareas: Tarea[],
    campo: "titulo" | "prioridad" | "fechaLimite" | "creadoEn",
    ascendente: boolean = true
): Tarea[] {
    // TODO: ordena creando nuevo array
    return [];
}

/**
 * Genera estadisticas del array de tareas.
 */
function generarEstadisticas(tareas: Tarea[]): Estadisticas {
    // TODO: cuenta por estado, prioridad, categoria. Detecta vencidas.
    return {
        total: 0,
        porEstado: {},
        porPrioridad: {},
        porCategoria: {},
        vencidas: 0
    };
}

/**
 * Agrupa tareas por categoria.
 */
function agruparPorCategoria(tareas: Tarea[]): Record<Categoria, Tarea[]> {
    // TODO
    return {} as Record<Categoria, Tarea[]>;
}

/**
 * Busca tareas cuyo titulo o descripcion contenga el texto (case insensitive).
 */
function buscarTareas(tareas: Tarea[], texto: string): Tarea[] {
    // TODO
    return [];
}

// Pruebas
const tareas: Tarea[] = [
    {
        id: 1, titulo: "Estudiar TS", descripcion: "Tema 12",
        prioridad: Prioridad.ALTA, estado: Estado.EN_PROGRESO,
        categoria: "estudio", fechaLimite: new Date("2024-12-31"),
        etiquetas: ["ts"], creadoEn: new Date()
    },
    {
        id: 2, titulo: "Correr", descripcion: "30 min",
        prioridad: Prioridad.MEDIA, estado: Estado.PENDIENTE,
        categoria: "salud", fechaLimite: null,
        etiquetas: ["ejercicio"], creadoEn: new Date()
    }
];
console.log(filtrarTareas(tareas, { estado: Estado.PENDIENTE }));
console.log(generarEstadisticas(tareas));
console.log(buscarTareas(tareas, "estudiar"));
