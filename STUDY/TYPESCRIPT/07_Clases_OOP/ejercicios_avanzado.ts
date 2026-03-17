// ============================================================
// 07_Clases_OOP - Ejercicios Avanzados
// Tema: Clases abstractas, patrones de diseno, polimorfismo
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Clases abstractas - Sistema de Figuras
// ------------------------------------------------------------
/**
 * Crea una clase abstracta FiguraGeometrica y sus implementaciones:
 *
 * Clase abstracta FiguraGeometrica:
 * - Propiedad protected: nombre (string)
 * - Metodos abstractos: area(): number, perimetro(): number
 * - Metodo concreto descripcion(): string => "{nombre}: area={area()}, perimetro={perimetro()}"
 *
 * Clase Cuadrado (extiende FiguraGeometrica):
 * - Propiedad: lado (number)
 *
 * Clase CirculoFigura (extiende FiguraGeometrica):
 * - Propiedad: radio (number)
 *
 * Funcion compararAreas(f1: FiguraGeometrica, f2: FiguraGeometrica): FiguraGeometrica
 * - Retorna la figura con mayor area
 *
 * @example
 * const cuad = new Cuadrado(5);
 * const circ = new CirculoFigura(3);
 * cuad.area();                         // 25
 * circ.area();                         // ~28.27
 * compararAreas(cuad, circ).descripcion(); // descripcion del circulo
 */
export abstract class FiguraGeometrica {
  protected nombre: string;

  constructor(nombre: string) {
    this.nombre = nombre;
    // TODO: Implementar
  }

  abstract area(): number;
  abstract perimetro(): number;

  descripcion(): string {
    // TODO: Implementar
    return "";
  }
}

export class Cuadrado extends FiguraGeometrica {
  constructor(public lado: number) {
    super("Cuadrado");
    // TODO: Implementar
  }

  area(): number {
    // TODO: Implementar
    return 0;
  }

  perimetro(): number {
    // TODO: Implementar
    return 0;
  }
}

export class CirculoFigura extends FiguraGeometrica {
  constructor(public radio: number) {
    super("Circulo");
    // TODO: Implementar
  }

  area(): number {
    // TODO: Implementar
    return 0;
  }

  perimetro(): number {
    // TODO: Implementar
    return 0;
  }
}

export function compararAreas(f1: FiguraGeometrica, f2: FiguraGeometrica): FiguraGeometrica {
  // TODO: Implementar
  return f1;
}

// ------------------------------------------------------------
// Ejercicio 2: Patron Singleton - Configuracion
// ------------------------------------------------------------
/**
 * Implementa el patron Singleton para una clase de configuracion:
 *
 * Clase Configuracion:
 * - Propiedad estatica privada: instancia (Configuracion | null)
 * - Propiedad privada: ajustes (Map<string, string>)
 * - Constructor privado
 * - Metodo estatico obtenerInstancia(): Configuracion
 * - Metodo establecer(clave: string, valor: string): void
 * - Metodo obtener(clave: string): string | undefined
 * - Metodo tiene(clave: string): boolean
 * - Metodo obtenerTodos(): Map<string, string> (retorna copia)
 *
 * @example
 * const config1 = Configuracion.obtenerInstancia();
 * const config2 = Configuracion.obtenerInstancia();
 * config1 === config2;  // true (misma instancia)
 * config1.establecer("idioma", "es");
 * config2.obtener("idioma");   // "es"
 */
export class Configuracion {
  private static instancia: Configuracion | null = null;
  private ajustes: Map<string, string>;

  private constructor() {
    this.ajustes = new Map();
    // TODO: Implementar
  }

  static obtenerInstancia(): Configuracion {
    // TODO: Implementar
    return new Configuracion();
  }

  establecer(clave: string, valor: string): void {
    // TODO: Implementar
  }

  obtener(clave: string): string | undefined {
    // TODO: Implementar
    return undefined;
  }

  tiene(clave: string): boolean {
    // TODO: Implementar
    return false;
  }

  obtenerTodos(): Map<string, string> {
    // TODO: Implementar - retornar copia
    return new Map();
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Clase abstracta con Template Method - Reporte
// ------------------------------------------------------------
/**
 * Implementa el patron Template Method para generar reportes:
 *
 * Clase abstracta Reporte:
 * - Metodo concreto generar(): string (llama a los metodos abstractos en orden)
 *   => encabezado() + "\n" + cuerpo() + "\n" + pie()
 * - Metodos abstractos: encabezado(): string, cuerpo(): string, pie(): string
 *
 * Clase ReporteVentas (extiende Reporte):
 * - Constructor: recibe ventas (number[])
 * - encabezado(): "=== REPORTE DE VENTAS ==="
 * - cuerpo(): "Total: {suma}, Promedio: {promedio}, Cantidad: {length}"
 * - pie(): "=== FIN DEL REPORTE ==="
 *
 * Clase ReporteEmpleados (extiende Reporte):
 * - Constructor: recibe nombres (string[])
 * - encabezado(): "=== LISTA DE EMPLEADOS ==="
 * - cuerpo(): lista numerada de nombres ("1. nombre1\n2. nombre2\n...")
 * - pie(): "Total empleados: {cantidad}"
 *
 * @example
 * const rv = new ReporteVentas([100, 200, 300]);
 * rv.generar();  // "=== REPORTE DE VENTAS ===\nTotal: 600, Promedio: 200, Cantidad: 3\n=== FIN DEL REPORTE ==="
 */
export abstract class Reporte {
  abstract encabezado(): string;
  abstract cuerpo(): string;
  abstract pie(): string;

  generar(): string {
    // TODO: Implementar - llamar encabezado, cuerpo, pie
    return "";
  }
}

export class ReporteVentas extends Reporte {
  constructor(private ventas: number[]) {
    super();
    // TODO: Implementar
  }

  encabezado(): string {
    // TODO: Implementar
    return "";
  }

  cuerpo(): string {
    // TODO: Implementar
    return "";
  }

  pie(): string {
    // TODO: Implementar
    return "";
  }
}

export class ReporteEmpleados extends Reporte {
  constructor(private nombres: string[]) {
    super();
    // TODO: Implementar
  }

  encabezado(): string {
    // TODO: Implementar
    return "";
  }

  cuerpo(): string {
    // TODO: Implementar
    return "";
  }

  pie(): string {
    // TODO: Implementar
    return "";
  }
}

// ------------------------------------------------------------
// Ejercicio 4: Polimorfismo - Sistema de Pagos
// ------------------------------------------------------------
/**
 * Crea un sistema de pagos usando polimorfismo:
 *
 * Interfaz MetodoPago:
 * - procesarPago(monto: number): string
 * - obtenerNombre(): string
 *
 * Clase TarjetaCredito (implements MetodoPago):
 * - Constructor: numero (string, ultimos 4 digitos), titular (string)
 * - procesarPago: "Pago de ${monto} procesado con tarjeta ****{ultimos4}"
 *
 * Clase PayPal (implements MetodoPago):
 * - Constructor: email (string)
 * - procesarPago: "Pago de ${monto} procesado via PayPal ({email})"
 *
 * Clase Efectivo (implements MetodoPago):
 * - procesarPago: "Pago de ${monto} recibido en efectivo"
 *
 * Funcion procesarCompra(metodo: MetodoPago, monto: number): string
 * - Retorna el resultado de procesarPago
 *
 * @example
 * const tarjeta = new TarjetaCredito("1234567890124567", "Juan");
 * procesarCompra(tarjeta, 100);  // "Pago de 100 procesado con tarjeta ****4567"
 */
export interface MetodoPago {
  procesarPago(monto: number): string;
  obtenerNombre(): string;
}

export class TarjetaCredito implements MetodoPago {
  private ultimos4: string;

  constructor(numero: string, private titular: string) {
    this.ultimos4 = numero.slice(-4);
    // TODO: Implementar
  }

  procesarPago(monto: number): string {
    // TODO: Implementar
    return "";
  }

  obtenerNombre(): string {
    // TODO: Implementar
    return "";
  }
}

export class PayPal implements MetodoPago {
  constructor(private email: string) {
    // TODO: Implementar
  }

  procesarPago(monto: number): string {
    // TODO: Implementar
    return "";
  }

  obtenerNombre(): string {
    // TODO: Implementar
    return "";
  }
}

export class Efectivo implements MetodoPago {
  procesarPago(monto: number): string {
    // TODO: Implementar
    return "";
  }

  obtenerNombre(): string {
    // TODO: Implementar
    return "";
  }
}

export function procesarCompra(metodo: MetodoPago, monto: number): string {
  // TODO: Implementar
  return "";
}

// ------------------------------------------------------------
// Ejercicio 5: Clase abstracta con jerarquia - Animal
// ------------------------------------------------------------
/**
 * Crea una jerarquia de animales con clase abstracta:
 *
 * Clase abstracta Animal:
 * - Propiedades protected: nombre (string), energia (number, inicia en 100)
 * - Metodo abstracto hacerSonido(): string
 * - Metodo abstracto tipoAlimentacion(): string ("carnivoro" | "herbivoro" | "omnivoro")
 * - Metodo comer(): string => incrementa energia en 20, retorna "{nombre} come. Energia: {energia}"
 * - Metodo dormir(): string => incrementa energia en 30, retorna "{nombre} duerme. Energia: {energia}"
 * - Getter energiaActual: retorna energia
 *
 * Clase Leon (extiende Animal):
 * - hacerSonido(): "Roar!"
 * - tipoAlimentacion(): "carnivoro"
 *
 * Clase Conejo (extiende Animal):
 * - hacerSonido(): "Squeak!"
 * - tipoAlimentacion(): "herbivoro"
 *
 * @example
 * const leon = new Leon("Simba");
 * leon.hacerSonido();       // "Roar!"
 * leon.comer();             // "Simba come. Energia: 120"
 * leon.energiaActual;       // 120
 */
export abstract class Animal {
  protected energia: number;

  constructor(protected nombre: string) {
    this.energia = 100;
    // TODO: Implementar
  }

  abstract hacerSonido(): string;
  abstract tipoAlimentacion(): string;

  comer(): string {
    // TODO: Implementar
    return "";
  }

  dormir(): string {
    // TODO: Implementar
    return "";
  }

  get energiaActual(): number {
    // TODO: Implementar
    return 0;
  }
}

export class Leon extends Animal {
  constructor(nombre: string) {
    super(nombre);
    // TODO: Implementar
  }

  hacerSonido(): string {
    // TODO: Implementar
    return "";
  }

  tipoAlimentacion(): string {
    // TODO: Implementar
    return "";
  }
}

export class Conejo extends Animal {
  constructor(nombre: string) {
    super(nombre);
    // TODO: Implementar
  }

  hacerSonido(): string {
    // TODO: Implementar
    return "";
  }

  tipoAlimentacion(): string {
    // TODO: Implementar
    return "";
  }
}
