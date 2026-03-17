// ============================================================
// 07_Clases_OOP - Ejercicio de Integracion
// Tema: Sistema de Biblioteca combinando todos los conceptos OOP
// ============================================================

/**
 * SISTEMA DE BIBLIOTECA
 *
 * Implementa un sistema de gestion de biblioteca que combine:
 * - Clases con encapsulamiento (public, private, protected)
 * - Herencia y clases abstractas
 * - Interfaces
 * - Getters/Setters
 * - Miembros estaticos
 * - Composicion
 *
 * Estructura a implementar:
 *
 * 1. Interfaz Prestable: metodos prestar(): boolean, devolver(): boolean, estaPrestado(): boolean
 *
 * 2. Clase abstracta MaterialBiblioteca:
 *    - Propiedades protected: titulo (string), anioPublicacion (number)
 *    - Propiedad privada: _prestado (boolean = false)
 *    - Implementa Prestable
 *    - Metodo abstracto tipo(): string
 *    - Metodo info(): string => "{tipo()}: {titulo} ({anioPublicacion})"
 *
 * 3. Clase Libro (extiende MaterialBiblioteca):
 *    - Propiedades adicionales: autor (string), isbn (string), paginas (number)
 *    - tipo(): "Libro"
 *
 * 4. Clase Revista (extiende MaterialBiblioteca):
 *    - Propiedades adicionales: numero (number), editorial (string)
 *    - tipo(): "Revista"
 *
 * 5. Clase Socio:
 *    - Propiedades: nombre (string), id (number - usar contador estatico)
 *    - Propiedad privada: materialesPrestados (MaterialBiblioteca[])
 *    - Metodo tomarPrestado(material: MaterialBiblioteca): boolean
 *    - Metodo devolver(material: MaterialBiblioteca): boolean
 *    - Getter cantidadPrestamos: number
 *    - Limite maximo de 3 prestamos por socio
 *
 * 6. Clase Biblioteca:
 *    - Propiedades privadas: catalogo (MaterialBiblioteca[]), socios (Socio[])
 *    - Metodo agregarMaterial(material: MaterialBiblioteca): void
 *    - Metodo registrarSocio(nombre: string): Socio
 *    - Metodo buscarPorTitulo(titulo: string): MaterialBiblioteca[]
 *    - Metodo obtenerDisponibles(): MaterialBiblioteca[]
 *    - Metodo obtenerEstadisticas(): { total: number, prestados: number, disponibles: number }
 */

// TODO: Implementar interfaz Prestable
export interface Prestable {
  prestar(): boolean;
  devolver(): boolean;
  estaPrestado(): boolean;
}

// TODO: Implementar clase abstracta MaterialBiblioteca
export abstract class MaterialBiblioteca implements Prestable {
  private _prestado: boolean;

  constructor(
    protected titulo: string,
    protected anioPublicacion: number
  ) {
    this._prestado = false;
    // TODO: Implementar
  }

  abstract tipo(): string;

  prestar(): boolean {
    // TODO: Implementar - solo si no esta prestado
    return false;
  }

  devolver(): boolean {
    // TODO: Implementar - solo si esta prestado
    return false;
  }

  estaPrestado(): boolean {
    // TODO: Implementar
    return false;
  }

  info(): string {
    // TODO: Implementar
    return "";
  }
}

// TODO: Implementar clase Libro
export class Libro extends MaterialBiblioteca {
  constructor(
    titulo: string,
    anioPublicacion: number,
    public autor: string,
    public isbn: string,
    public paginas: number
  ) {
    super(titulo, anioPublicacion);
    // TODO: Implementar
  }

  tipo(): string {
    // TODO: Implementar
    return "";
  }
}

// TODO: Implementar clase Revista
export class Revista extends MaterialBiblioteca {
  constructor(
    titulo: string,
    anioPublicacion: number,
    public numero: number,
    public editorial: string
  ) {
    super(titulo, anioPublicacion);
    // TODO: Implementar
  }

  tipo(): string {
    // TODO: Implementar
    return "";
  }
}

// TODO: Implementar clase Socio
export class Socio {
  private static contadorId: number = 0;
  public id: number;
  private materialesPrestados: MaterialBiblioteca[];
  private static readonly LIMITE_PRESTAMOS = 3;

  constructor(public nombre: string) {
    this.id = ++Socio.contadorId;
    this.materialesPrestados = [];
    // TODO: Implementar
  }

  tomarPrestado(material: MaterialBiblioteca): boolean {
    // TODO: Implementar - verificar limite y disponibilidad
    return false;
  }

  devolver(material: MaterialBiblioteca): boolean {
    // TODO: Implementar
    return false;
  }

  get cantidadPrestamos(): number {
    // TODO: Implementar
    return 0;
  }
}

// TODO: Implementar clase Biblioteca
export class Biblioteca {
  private catalogo: MaterialBiblioteca[];
  private socios: Socio[];

  constructor() {
    this.catalogo = [];
    this.socios = [];
    // TODO: Implementar
  }

  agregarMaterial(material: MaterialBiblioteca): void {
    // TODO: Implementar
  }

  registrarSocio(nombre: string): Socio {
    // TODO: Implementar
    return new Socio(nombre);
  }

  buscarPorTitulo(titulo: string): MaterialBiblioteca[] {
    // TODO: Implementar - busqueda parcial (includes)
    return [];
  }

  obtenerDisponibles(): MaterialBiblioteca[] {
    // TODO: Implementar
    return [];
  }

  obtenerEstadisticas(): { total: number; prestados: number; disponibles: number } {
    // TODO: Implementar
    return { total: 0, prestados: 0, disponibles: 0 };
  }
}
