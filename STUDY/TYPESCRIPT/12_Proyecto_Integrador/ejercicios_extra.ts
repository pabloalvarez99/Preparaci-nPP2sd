// ============================================
// EJERCICIOS EXTRA - PROYECTO INTEGRADOR: PERSISTENCIA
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

/**
 * Serializa un array de tareas a formato JSON string.
 * Las fechas deben conservarse correctamente.
 */
function serializarTareas(tareas: Tarea[]): string {
    // TODO: convierte a JSON manejando las fechas
    return "";
}

/**
 * Deserializa un JSON string a un array de tareas.
 * Debe reconstruir los objetos Date correctamente.
 */
function deserializarTareas(json: string): Tarea[] {
    // TODO: parsea JSON y reconstruye Dates
    return [];
}

/**
 * Exporta tareas a formato CSV.
 * Columnas: id, titulo, prioridad, estado, categoria, fechaLimite, etiquetas
 */
function exportarCSV(tareas: Tarea[]): string {
    // TODO: genera CSV con header y filas
    return "";
}

/**
 * Importa tareas desde formato CSV.
 */
function importarCSV(csv: string): Tarea[] {
    // TODO: parsea CSV y crea objetos Tarea
    return [];
}

/**
 * Genera un reporte en texto plano con formato legible.
 */
function generarReporte(tareas: Tarea[]): string {
    // TODO: genera reporte con secciones por estado, conteos, etc.
    return "";
}

// Pruebas
const tareas: Tarea[] = [
    {
        id: 1, titulo: "Estudiar", descripcion: "TS tema 12",
        prioridad: Prioridad.ALTA, estado: Estado.EN_PROGRESO,
        categoria: "estudio", fechaLimite: new Date("2024-12-31"),
        etiquetas: ["ts", "programacion"], creadoEn: new Date("2024-01-15")
    }
];

const json = serializarTareas(tareas);
console.log("JSON:", json);
const recuperadas = deserializarTareas(json);
console.log("Recuperadas:", recuperadas);
console.log("Fecha es Date?:", recuperadas[0]?.creadoEn instanceof Date);

const csv = exportarCSV(tareas);
console.log("CSV:\n", csv);

console.log("Reporte:\n", generarReporte(tareas));
