// ============================================================
// 07_Clases_OOP - Ejercicios Generales
// Tema: Clases, constructores, metodos y encapsulamiento
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Clase CuentaBancaria
// ------------------------------------------------------------
/**
 * Crea una clase CuentaBancaria con:
 * - Propiedades: titular (string), saldo (number, privado)
 * - Constructor que reciba titular y saldo inicial
 * - Metodo depositar(monto: number): void
 * - Metodo retirar(monto: number): boolean (false si no hay saldo suficiente)
 * - Metodo obtenerSaldo(): number
 *
 * @example
 * const cuenta = new CuentaBancaria("Ana", 1000);
 * cuenta.depositar(500);       // saldo = 1500
 * cuenta.retirar(200);         // true, saldo = 1300
 * cuenta.retirar(2000);        // false, saldo sigue en 1300
 * cuenta.obtenerSaldo();       // 1300
 */
// TODO: Implementa la clase CuentaBancaria
export class CuentaBancaria {
  public titular: string;
  private saldo: number;

  constructor(titular: string, saldoInicial: number) {
    this.titular = titular;
    this.saldo = saldoInicial;
    // TODO: Implementar
  }

  depositar(monto: number): void {
    // TODO: Implementar
  }

  retirar(monto: number): boolean {
    // TODO: Implementar
    return false;
  }

  obtenerSaldo(): number {
    // TODO: Implementar
    return 0;
  }
}

// ------------------------------------------------------------
// Ejercicio 2: Clase Rectangulo con getters/setters
// ------------------------------------------------------------
/**
 * Crea una clase Rectangulo con:
 * - Propiedades privadas: _ancho y _alto (number)
 * - Getters y setters para ancho y alto (validar que sean > 0)
 * - Metodo area(): number
 * - Metodo perimetro(): number
 * - Metodo esQuadrado(): boolean
 *
 * @example
 * const rect = new Rectangulo(5, 3);
 * rect.area();         // 15
 * rect.perimetro();    // 16
 * rect.esQuadrado();   // false
 * rect.alto = 5;
 * rect.esQuadrado();   // true
 */
export class Rectangulo {
  private _ancho: number;
  private _alto: number;

  constructor(ancho: number, alto: number) {
    this._ancho = ancho;
    this._alto = alto;
    // TODO: Implementar con validacion
  }

  get ancho(): number {
    // TODO: Implementar
    return 0;
  }

  set ancho(valor: number) {
    // TODO: Implementar con validacion > 0
  }

  get alto(): number {
    // TODO: Implementar
    return 0;
  }

  set alto(valor: number) {
    // TODO: Implementar con validacion > 0
  }

  area(): number {
    // TODO: Implementar
    return 0;
  }

  perimetro(): number {
    // TODO: Implementar
    return 0;
  }

  esQuadrado(): boolean {
    // TODO: Implementar
    return false;
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Clase Inventario con metodos de busqueda
// ------------------------------------------------------------
/**
 * Crea una interfaz Producto y una clase Inventario:
 *
 * Interfaz Producto: { id: number, nombre: string, precio: number, cantidad: number }
 *
 * Clase Inventario:
 * - Propiedad privada: productos (Producto[])
 * - Metodo agregar(producto: Producto): void
 * - Metodo buscarPorNombre(nombre: string): Producto | undefined
 * - Metodo obtenerValorTotal(): number (suma de precio * cantidad de cada producto)
 * - Metodo productosBajosStock(minimo: number): Producto[]
 *
 * @example
 * const inv = new Inventario();
 * inv.agregar({ id: 1, nombre: "Laptop", precio: 999, cantidad: 5 });
 * inv.agregar({ id: 2, nombre: "Mouse", precio: 25, cantidad: 2 });
 * inv.obtenerValorTotal();           // 5045
 * inv.productosBajosStock(3);        // [{ id: 2, ... }]
 */
export interface Producto {
  id: number;
  nombre: string;
  precio: number;
  cantidad: number;
}

export class Inventario {
  private productos: Producto[];

  constructor() {
    this.productos = [];
    // TODO: Implementar
  }

  agregar(producto: Producto): void {
    // TODO: Implementar
  }

  buscarPorNombre(nombre: string): Producto | undefined {
    // TODO: Implementar
    return undefined;
  }

  obtenerValorTotal(): number {
    // TODO: Implementar
    return 0;
  }

  productosBajosStock(minimo: number): Producto[] {
    // TODO: Implementar
    return [];
  }
}

// ------------------------------------------------------------
// Ejercicio 4: Herencia - Empleado y Gerente
// ------------------------------------------------------------
/**
 * Crea una clase base Empleado y una subclase Gerente:
 *
 * Clase Empleado:
 * - Propiedades: nombre (string), salarioBase (number)
 * - Metodo calcularSalario(): number (retorna salarioBase)
 * - Metodo toString(): string ("Empleado: {nombre}, Salario: {salario}")
 *
 * Clase Gerente (extiende Empleado):
 * - Propiedad adicional: bono (number)
 * - Override calcularSalario(): retorna salarioBase + bono
 * - Override toString(): "Gerente: {nombre}, Salario: {salario}"
 *
 * @example
 * const emp = new Empleado("Carlos", 2000);
 * emp.calcularSalario();   // 2000
 * const ger = new Gerente("Laura", 3000, 500);
 * ger.calcularSalario();   // 3500
 */
export class Empleado {
  constructor(public nombre: string, public salarioBase: number) {
    // TODO: Implementar
  }

  calcularSalario(): number {
    // TODO: Implementar
    return 0;
  }

  toString(): string {
    // TODO: Implementar
    return "";
  }
}

export class Gerente extends Empleado {
  public bono: number;

  constructor(nombre: string, salarioBase: number, bono: number) {
    super(nombre, salarioBase);
    this.bono = bono;
    // TODO: Implementar
  }

  calcularSalario(): number {
    // TODO: Implementar
    return 0;
  }

  toString(): string {
    // TODO: Implementar
    return "";
  }
}

// ------------------------------------------------------------
// Ejercicio 5: Clase con miembros estaticos - IdGenerator
// ------------------------------------------------------------
/**
 * Crea una clase IdGenerator que genere IDs unicos:
 * - Propiedad estatica privada: siguienteId (number, inicia en 1)
 * - Metodo estatico generar(): number (retorna el id actual e incrementa)
 * - Metodo estatico reiniciar(): void (vuelve siguienteId a 1)
 * - Metodo estatico obtenerActual(): number (retorna el proximo id sin incrementar)
 *
 * @example
 * IdGenerator.generar();        // 1
 * IdGenerator.generar();        // 2
 * IdGenerator.obtenerActual();  // 3
 * IdGenerator.reiniciar();
 * IdGenerator.generar();        // 1
 */
export class IdGenerator {
  private static siguienteId: number = 1;

  static generar(): number {
    // TODO: Implementar
    return 0;
  }

  static reiniciar(): void {
    // TODO: Implementar
  }

  static obtenerActual(): number {
    // TODO: Implementar
    return 0;
  }
}
