// ============================================================
// 07_Clases_OOP - Ejercicios Extra
// Tema: Miembros estaticos, implements, composicion
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Clase con multiples interfaces
// ------------------------------------------------------------
/**
 * Crea interfaces y una clase que implemente varias:
 *
 * Interfaz Imprimible: metodo imprimir(): string
 * Interfaz Serializable: metodo toJSON(): string
 * Interfaz Comparable: metodo compararCon(otro: Contacto): number
 *
 * Clase Contacto (implements Imprimible, Serializable, Comparable):
 * - Propiedades: nombre (string), email (string), telefono (string)
 * - imprimir(): "Contacto: {nombre} | {email} | {telefono}"
 * - toJSON(): retorna JSON.stringify del objeto
 * - compararCon(): compara por nombre (orden alfabetico, retorna -1, 0, 1)
 *
 * @example
 * const c = new Contacto("Ana", "ana@mail.com", "123456");
 * c.imprimir();   // "Contacto: Ana | ana@mail.com | 123456"
 * c.toJSON();     // '{"nombre":"Ana","email":"ana@mail.com","telefono":"123456"}'
 */
export interface Imprimible {
  imprimir(): string;
}

export interface Serializable {
  toJSON(): string;
}

export interface Comparable {
  compararCon(otro: Contacto): number;
}

export class Contacto implements Imprimible, Serializable, Comparable {
  constructor(
    public nombre: string,
    public email: string,
    public telefono: string
  ) {
    // TODO: Implementar
  }

  imprimir(): string {
    // TODO: Implementar
    return "";
  }

  toJSON(): string {
    // TODO: Implementar
    return "";
  }

  compararCon(otro: Contacto): number {
    // TODO: Implementar - comparar por nombre
    return 0;
  }
}

// ------------------------------------------------------------
// Ejercicio 2: Composicion - Motor y Coche
// ------------------------------------------------------------
/**
 * Demuestra composicion (un objeto contiene a otro):
 *
 * Clase Motor:
 * - Propiedades privadas: _cilindros (number), _encendido (boolean = false)
 * - Metodo encender(): string => "Motor encendido" (cambia estado)
 * - Metodo apagar(): string => "Motor apagado"
 * - Getter estaEncendido: boolean
 * - Getter info: string => "Motor {cilindros} cilindros"
 *
 * Clase Coche:
 * - Propiedades privadas: marca (string), motor (Motor), _velocidad (number = 0)
 * - Metodo arrancar(): string (enciende motor, "Coche arrancado" o "Motor ya encendido")
 * - Metodo detener(): string (apaga motor, pone velocidad en 0)
 * - Metodo acelerar(incremento: number): string (solo si motor encendido)
 *   => "Velocidad: {velocidad} km/h" o "Motor apagado, no se puede acelerar"
 * - Getter velocidad: number
 *
 * @example
 * const coche = new Coche("Toyota", new Motor(4));
 * coche.arrancar();     // "Coche arrancado"
 * coche.acelerar(50);   // "Velocidad: 50 km/h"
 * coche.detener();      // "Coche detenido"
 */
export class Motor {
  private _cilindros: number;
  private _encendido: boolean;

  constructor(cilindros: number) {
    this._cilindros = cilindros;
    this._encendido = false;
    // TODO: Implementar
  }

  encender(): string {
    // TODO: Implementar
    return "";
  }

  apagar(): string {
    // TODO: Implementar
    return "";
  }

  get estaEncendido(): boolean {
    // TODO: Implementar
    return false;
  }

  get info(): string {
    // TODO: Implementar
    return "";
  }
}

export class Coche {
  private motor: Motor;
  private marca: string;
  private _velocidad: number;

  constructor(marca: string, motor: Motor) {
    this.marca = marca;
    this.motor = motor;
    this._velocidad = 0;
    // TODO: Implementar
  }

  arrancar(): string {
    // TODO: Implementar
    return "";
  }

  detener(): string {
    // TODO: Implementar
    return "";
  }

  acelerar(incremento: number): string {
    // TODO: Implementar
    return "";
  }

  get velocidad(): number {
    // TODO: Implementar
    return 0;
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Clase con miembros estaticos - Registro
// ------------------------------------------------------------
/**
 * Crea una clase Registro con funcionalidad estatica para logging:
 *
 * Tipo NivelLog: "INFO" | "WARN" | "ERROR"
 * Interfaz EntradaLog: { nivel: NivelLog, mensaje: string, timestamp: Date }
 *
 * Clase Registro:
 * - Propiedad estatica privada: entradas (EntradaLog[])
 * - Metodo estatico info(mensaje: string): void
 * - Metodo estatico warn(mensaje: string): void
 * - Metodo estatico error(mensaje: string): void
 * - Metodo estatico obtenerEntradas(nivel?: NivelLog): EntradaLog[]
 * - Metodo estatico limpiar(): void
 * - Metodo estatico contarPorNivel(): { INFO: number, WARN: number, ERROR: number }
 *
 * @example
 * Registro.info("Aplicacion iniciada");
 * Registro.warn("Memoria baja");
 * Registro.error("Fallo en conexion");
 * Registro.contarPorNivel();   // { INFO: 1, WARN: 1, ERROR: 1 }
 * Registro.obtenerEntradas("ERROR").length;  // 1
 */
export type NivelLog = "INFO" | "WARN" | "ERROR";

export interface EntradaLog {
  nivel: NivelLog;
  mensaje: string;
  timestamp: Date;
}

export class Registro {
  private static entradas: EntradaLog[] = [];

  static info(mensaje: string): void {
    // TODO: Implementar
  }

  static warn(mensaje: string): void {
    // TODO: Implementar
  }

  static error(mensaje: string): void {
    // TODO: Implementar
  }

  static obtenerEntradas(nivel?: NivelLog): EntradaLog[] {
    // TODO: Implementar - si nivel es undefined, retornar todas
    return [];
  }

  static limpiar(): void {
    // TODO: Implementar
  }

  static contarPorNivel(): { INFO: number; WARN: number; ERROR: number } {
    // TODO: Implementar
    return { INFO: 0, WARN: 0, ERROR: 0 };
  }
}

// ------------------------------------------------------------
// Ejercicio 4: Patron Observer simplificado
// ------------------------------------------------------------
/**
 * Implementa un sistema de eventos simple con el patron Observer:
 *
 * Interfaz Observador:
 * - notificar(evento: string, datos: unknown): void
 *
 * Clase EventEmitter:
 * - Propiedad privada: observadores (Map<string, Observador[]>)
 * - Metodo suscribir(evento: string, observador: Observador): void
 * - Metodo desuscribir(evento: string, observador: Observador): void
 * - Metodo emitir(evento: string, datos: unknown): void (notifica a todos los suscritos)
 * - Metodo contarSuscriptores(evento: string): number
 *
 * Clase LogObservador (implements Observador):
 * - Propiedad publica: mensajes (string[])
 * - notificar: agrega "{evento}: {datos}" a mensajes
 *
 * @example
 * const emitter = new EventEmitter();
 * const logger = new LogObservador();
 * emitter.suscribir("click", logger);
 * emitter.emitir("click", { x: 10, y: 20 });
 * logger.mensajes;  // ["click: [object Object]"]
 */
export interface Observador {
  notificar(evento: string, datos: unknown): void;
}

export class EventEmitter {
  private observadores: Map<string, Observador[]>;

  constructor() {
    this.observadores = new Map();
    // TODO: Implementar
  }

  suscribir(evento: string, observador: Observador): void {
    // TODO: Implementar
  }

  desuscribir(evento: string, observador: Observador): void {
    // TODO: Implementar
  }

  emitir(evento: string, datos: unknown): void {
    // TODO: Implementar
  }

  contarSuscriptores(evento: string): number {
    // TODO: Implementar
    return 0;
  }
}

export class LogObservador implements Observador {
  public mensajes: string[] = [];

  notificar(evento: string, datos: unknown): void {
    // TODO: Implementar
  }
}

// ------------------------------------------------------------
// Ejercicio 5: Clase Builder - ConstructorHTML
// ------------------------------------------------------------
/**
 * Implementa un builder para construir HTML simple:
 *
 * Clase ConstructorHTML:
 * - Propiedad privada: partes (string[])
 * - Metodo agregarTitulo(texto: string, nivel?: number): ConstructorHTML
 *   => agrega "<h{nivel}>{texto}</h{nivel}>", nivel por defecto 1
 * - Metodo agregarParrafo(texto: string): ConstructorHTML
 *   => agrega "<p>{texto}</p>"
 * - Metodo agregarLista(items: string[]): ConstructorHTML
 *   => agrega "<ul><li>item1</li><li>item2</li></ul>"
 * - Metodo agregarDivision(contenido: string): ConstructorHTML
 *   => agrega "<div>{contenido}</div>"
 * - Metodo construir(): string (une todas las partes con \n)
 *
 * @example
 * const html = new ConstructorHTML()
 *   .agregarTitulo("Hola Mundo")
 *   .agregarParrafo("Bienvenido")
 *   .agregarLista(["Item 1", "Item 2"])
 *   .construir();
 * // "<h1>Hola Mundo</h1>\n<p>Bienvenido</p>\n<ul><li>Item 1</li><li>Item 2</li></ul>"
 */
export class ConstructorHTML {
  private partes: string[];

  constructor() {
    this.partes = [];
    // TODO: Implementar
  }

  agregarTitulo(texto: string, nivel: number = 1): ConstructorHTML {
    // TODO: Implementar
    return this;
  }

  agregarParrafo(texto: string): ConstructorHTML {
    // TODO: Implementar
    return this;
  }

  agregarLista(items: string[]): ConstructorHTML {
    // TODO: Implementar
    return this;
  }

  agregarDivision(contenido: string): ConstructorHTML {
    // TODO: Implementar
    return this;
  }

  construir(): string {
    // TODO: Implementar
    return "";
  }
}
