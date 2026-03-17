// ============================================================
// 07_Clases_OOP - Ejercicios Intermedios
// Tema: Herencia, getters/setters, modificadores de acceso
// ============================================================

// ------------------------------------------------------------
// Ejercicio 1: Jerarquia de Vehiculos
// ------------------------------------------------------------
/**
 * Crea una jerarquia de clases para vehiculos:
 *
 * Clase base Vehiculo:
 * - Propiedades protected: marca (string), modelo (string), anio (number)
 * - Constructor que reciba marca, modelo, anio
 * - Metodo info(): string => "{marca} {modelo} ({anio})"
 * - Metodo antiguedad(): number => anio actual - anio del vehiculo
 *
 * Clase Auto (extiende Vehiculo):
 * - Propiedad privada: puertas (number)
 * - Getter para obtener puertas
 * - Override info(): agrega " - {puertas} puertas"
 *
 * Clase Moto (extiende Vehiculo):
 * - Propiedad privada: cilindrada (number)
 * - Getter para obtener cilindrada
 * - Override info(): agrega " - {cilindrada}cc"
 *
 * @example
 * const auto = new Auto("Toyota", "Corolla", 2020, 4);
 * auto.info();        // "Toyota Corolla (2020) - 4 puertas"
 * auto.antiguedad();  // depende del anio actual
 * const moto = new Moto("Honda", "CBR", 2022, 600);
 * moto.info();        // "Honda CBR (2022) - 600cc"
 */
export class Vehiculo {
  constructor(
    protected marca: string,
    protected modelo: string,
    protected anio: number
  ) {
    // TODO: Implementar
  }

  info(): string {
    // TODO: Implementar
    return "";
  }

  antiguedad(): number {
    // TODO: Implementar
    return 0;
  }
}

export class Auto extends Vehiculo {
  private _puertas: number;

  constructor(marca: string, modelo: string, anio: number, puertas: number) {
    super(marca, modelo, anio);
    this._puertas = puertas;
    // TODO: Implementar
  }

  get puertas(): number {
    // TODO: Implementar
    return 0;
  }

  info(): string {
    // TODO: Implementar
    return "";
  }
}

export class Moto extends Vehiculo {
  private _cilindrada: number;

  constructor(marca: string, modelo: string, anio: number, cilindrada: number) {
    super(marca, modelo, anio);
    this._cilindrada = cilindrada;
    // TODO: Implementar
  }

  get cilindrada(): number {
    // TODO: Implementar
    return 0;
  }

  info(): string {
    // TODO: Implementar
    return "";
  }
}

// ------------------------------------------------------------
// Ejercicio 2: Clase CuentaConHistorial
// ------------------------------------------------------------
/**
 * Crea una clase CuentaConHistorial que registre todas las operaciones:
 *
 * Interfaz Movimiento: { tipo: "deposito" | "retiro", monto: number, fecha: Date, saldoResultante: number }
 *
 * Clase CuentaConHistorial:
 * - Propiedades privadas: _saldo (number), _historial (Movimiento[])
 * - Getter saldo: retorna _saldo
 * - Getter historial: retorna copia del array _historial
 * - Metodo depositar(monto: number): void
 * - Metodo retirar(monto: number): boolean (false si saldo insuficiente)
 * - Metodo obtenerUltimosMovimientos(n: number): Movimiento[]
 *
 * @example
 * const cuenta = new CuentaConHistorial(1000);
 * cuenta.depositar(500);
 * cuenta.retirar(200);
 * cuenta.saldo;                           // 1300
 * cuenta.obtenerUltimosMovimientos(1);    // [{ tipo: "retiro", monto: 200, ... }]
 */
export interface Movimiento {
  tipo: "deposito" | "retiro";
  monto: number;
  fecha: Date;
  saldoResultante: number;
}

export class CuentaConHistorial {
  private _saldo: number;
  private _historial: Movimiento[];

  constructor(saldoInicial: number) {
    this._saldo = saldoInicial;
    this._historial = [];
    // TODO: Implementar
  }

  get saldo(): number {
    // TODO: Implementar
    return 0;
  }

  get historial(): Movimiento[] {
    // TODO: Implementar - retornar copia del array
    return [];
  }

  depositar(monto: number): void {
    // TODO: Implementar - agregar movimiento al historial
  }

  retirar(monto: number): boolean {
    // TODO: Implementar - agregar movimiento al historial si exitoso
    return false;
  }

  obtenerUltimosMovimientos(n: number): Movimiento[] {
    // TODO: Implementar
    return [];
  }
}

// ------------------------------------------------------------
// Ejercicio 3: Clase Pila (Stack) con proteccion
// ------------------------------------------------------------
/**
 * Implementa una clase Pila (Stack) con capacidad maxima:
 * - Propiedad privada: elementos (number[])
 * - Propiedad privada readonly: capacidadMaxima (number)
 * - Metodo push(elemento: number): boolean (false si esta llena)
 * - Metodo pop(): number | undefined (retira y retorna el ultimo, undefined si vacia)
 * - Metodo peek(): number | undefined (retorna el ultimo sin retirarlo)
 * - Getter tamanio: retorna numero de elementos
 * - Getter estaLlena: retorna boolean
 * - Getter estaVacia: retorna boolean
 *
 * @example
 * const pila = new Pila(3);
 * pila.push(10);     // true
 * pila.push(20);     // true
 * pila.push(30);     // true
 * pila.push(40);     // false (llena)
 * pila.peek();       // 30
 * pila.pop();        // 30
 * pila.tamanio;      // 2
 */
export class Pila {
  private elementos: number[];
  private readonly capacidadMaxima: number;

  constructor(capacidadMaxima: number) {
    this.elementos = [];
    this.capacidadMaxima = capacidadMaxima;
    // TODO: Implementar
  }

  push(elemento: number): boolean {
    // TODO: Implementar
    return false;
  }

  pop(): number | undefined {
    // TODO: Implementar
    return undefined;
  }

  peek(): number | undefined {
    // TODO: Implementar
    return undefined;
  }

  get tamanio(): number {
    // TODO: Implementar
    return 0;
  }

  get estaLlena(): boolean {
    // TODO: Implementar
    return false;
  }

  get estaVacia(): boolean {
    // TODO: Implementar
    return false;
  }
}

// ------------------------------------------------------------
// Ejercicio 4: Herencia con validacion - Forma -> Circulo, Triangulo
// ------------------------------------------------------------
/**
 * Crea una clase base Forma y dos subclases:
 *
 * Clase Forma:
 * - Propiedad protected: color (string)
 * - Constructor que reciba color
 * - Metodo obtenerColor(): string
 *
 * Clase Circulo (extiende Forma):
 * - Propiedad privada: _radio (number)
 * - Setter radio: valida que sea > 0, lanza Error si no
 * - Getter radio
 * - Metodo area(): number (PI * radio^2)
 * - Metodo perimetro(): number (2 * PI * radio)
 *
 * Clase Triangulo (extiende Forma):
 * - Propiedades privadas: _ladoA, _ladoB, _ladoC (number)
 * - Constructor valida que los lados formen un triangulo valido
 * - Metodo area(): number (usar formula de Heron)
 * - Metodo perimetro(): number
 * - Metodo esEquilatero(): boolean
 *
 * @example
 * const circulo = new Circulo("rojo", 5);
 * circulo.area();         // ~78.54
 * const tri = new Triangulo("azul", 3, 4, 5);
 * tri.perimetro();        // 12
 * tri.esEquilatero();     // false
 */
export class Forma {
  protected color: string;

  constructor(color: string) {
    this.color = color;
    // TODO: Implementar
  }

  obtenerColor(): string {
    // TODO: Implementar
    return "";
  }
}

export class Circulo extends Forma {
  private _radio: number;

  constructor(color: string, radio: number) {
    super(color);
    this._radio = radio;
    // TODO: Implementar
  }

  get radio(): number {
    // TODO: Implementar
    return 0;
  }

  set radio(valor: number) {
    // TODO: Implementar con validacion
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

export class Triangulo extends Forma {
  private _ladoA: number;
  private _ladoB: number;
  private _ladoC: number;

  constructor(color: string, ladoA: number, ladoB: number, ladoC: number) {
    super(color);
    this._ladoA = ladoA;
    this._ladoB = ladoB;
    this._ladoC = ladoC;
    // TODO: Implementar - validar triangulo valido
  }

  area(): number {
    // TODO: Implementar con formula de Heron
    return 0;
  }

  perimetro(): number {
    // TODO: Implementar
    return 0;
  }

  esEquilatero(): boolean {
    // TODO: Implementar
    return false;
  }
}

// ------------------------------------------------------------
// Ejercicio 5: Clase Coleccion con encadenamiento
// ------------------------------------------------------------
/**
 * Crea una clase Coleccion que soporte encadenamiento de metodos (method chaining):
 * - Propiedad privada: elementos (number[])
 * - Metodo agregar(valor: number): Coleccion (retorna this)
 * - Metodo filtrarMayoresQue(valor: number): Coleccion (retorna this, modifica elementos)
 * - Metodo ordenar(): Coleccion (retorna this, ordena ascendente)
 * - Metodo obtenerResultado(): number[] (retorna copia del array)
 * - Getter cantidad: retorna el numero de elementos
 *
 * @example
 * const resultado = new Coleccion()
 *   .agregar(5).agregar(1).agregar(8).agregar(3).agregar(2)
 *   .filtrarMayoresQue(2)
 *   .ordenar()
 *   .obtenerResultado();
 * // resultado: [3, 5, 8]
 */
export class Coleccion {
  private elementos: number[];

  constructor() {
    this.elementos = [];
    // TODO: Implementar
  }

  agregar(valor: number): Coleccion {
    // TODO: Implementar - retornar this para encadenar
    return this;
  }

  filtrarMayoresQue(valor: number): Coleccion {
    // TODO: Implementar - retornar this para encadenar
    return this;
  }

  ordenar(): Coleccion {
    // TODO: Implementar - retornar this para encadenar
    return this;
  }

  obtenerResultado(): number[] {
    // TODO: Implementar
    return [];
  }

  get cantidad(): number {
    // TODO: Implementar
    return 0;
  }
}
