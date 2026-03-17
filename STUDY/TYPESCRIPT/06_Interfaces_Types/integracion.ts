/**
 * Integracion - Interfaces y Types
 * Tema 06: Ejercicio integrador que combina interfaces, types, unions e intersections.
 *
 * Escenario: Sistema de gestion de una biblioteca.
 */

export interface Libro {
  readonly isbn: string;
  titulo: string;
  autor: string;
  anioPublicacion: number;
  genero: "ficcion" | "no-ficcion" | "ciencia" | "historia" | "tecnologia";
}

export interface Prestamo {
  libro: Libro;
  usuario: string;
  fechaPrestamo: string;
  fechaDevolucion?: string;
}

/**
 * Recibe un array de libros y un genero.
 * Retorna los libros de ese genero ordenados por anio de publicacion (mas reciente primero).
 * @param libros - Catalogo de libros
 * @param genero - Genero a buscar
 * @returns Libros filtrados y ordenados
 */
export function buscarPorGenero(libros: Libro[], genero: Libro["genero"]): Libro[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Recibe un array de prestamos y retorna los que aun no han sido devueltos
 * (fechaDevolucion es undefined).
 * Retorna un array de objetos con { usuario: string; titulo: string }.
 * @param prestamos - Array de prestamos
 * @returns Prestamos activos simplificados
 */
export function prestamosActivos(
  prestamos: Prestamo[]
): { usuario: string; titulo: string }[] {
  // TODO: implementa la logica
  return [];
}

function main(): void {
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
}

main();
