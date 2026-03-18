export interface Libro {
    readonly isbn: string; titulo: string; autor: string;
    anioPublicacion: number; genero: "ficcion" | "no-ficcion" | "ciencia" | "historia" | "tecnologia";
}

export interface Prestamo { libro: Libro; usuario: string; fechaPrestamo: string; fechaDevolucion?: string; }

export function buscarPorGenero(libros: Libro[], genero: Libro["genero"]): Libro[] {
    return libros.filter(l => l.genero === genero).sort((a, b) => b.anioPublicacion - a.anioPublicacion);
}

export function prestamosActivos(prestamos: Prestamo[]): { usuario: string; titulo: string }[] {
    return prestamos
        .filter(p => !p.fechaDevolucion)
        .map(p => ({ usuario: p.usuario, titulo: p.libro.titulo }));
}

const libros: Libro[] = [
    { isbn: "001", titulo: "Clean Code", autor: "R. Martin", anioPublicacion: 2008, genero: "tecnologia" },
    { isbn: "002", titulo: "Cosmos", autor: "C. Sagan", anioPublicacion: 1980, genero: "ciencia" },
    { isbn: "003", titulo: "TS Handbook", autor: "MS", anioPublicacion: 2023, genero: "tecnologia" },
];
const prestamos: Prestamo[] = [
    { libro: libros[0], usuario: "Ana", fechaPrestamo: "2024-01-01" },
    { libro: libros[1], usuario: "Luis", fechaPrestamo: "2024-01-05", fechaDevolucion: "2024-01-15" },
    { libro: libros[2], usuario: "Maria", fechaPrestamo: "2024-01-10" },
];
console.log("tecnologia:", buscarPorGenero(libros, "tecnologia"));
console.log("activos:", prestamosActivos(prestamos));
