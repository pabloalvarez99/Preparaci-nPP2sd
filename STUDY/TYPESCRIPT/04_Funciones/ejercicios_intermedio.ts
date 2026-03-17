/**
 * Ejercicios intermedio - Funciones
 * Tema 04: Arrow functions, callbacks, higher-order functions, rest parameters.
 */

/**
 * Recibe un array de numeros y una funcion de transformacion (callback).
 * Retorna un nuevo array con cada elemento transformado.
 * NO uses el metodo .map() - implementalo manualmente con un bucle.
 * @param nums - Array de numeros
 * @param transformar - Funcion que transforma un numero
 * @returns Nuevo array con los numeros transformados
 */
export function aplicar(nums: number[], transformar: (n: number) => number): number[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Recibe dos funciones f y g, y retorna una nueva funcion que aplica
 * primero g y luego f: resultado(x) = f(g(x)).
 * @param f - Segunda funcion a aplicar
 * @param g - Primera funcion a aplicar
 * @returns Funcion compuesta
 */
export function componer(
  f: (x: number) => number,
  g: (x: number) => number
): (x: number) => number {
  // TODO: retorna una funcion que compone f y g
  return (x: number) => x;
}

/**
 * Recibe cualquier cantidad de numeros usando rest parameters
 * y retorna su suma.
 * Ejemplo: sumarTodos(1, 2, 3, 4) => 10
 * @param nums - Numeros a sumar
 * @returns La suma total
 */
export function sumarTodos(...nums: number[]): number {
  // TODO: implementa la logica
  return 0;
}

/**
 * Recibe un array de numeros y una funcion de filtrado (predicado).
 * Retorna un nuevo array solo con los elementos que cumplan el predicado.
 * NO uses el metodo .filter() - implementalo manualmente.
 * @param nums - Array de numeros
 * @param predicado - Funcion que retorna true/false para cada elemento
 * @returns Nuevo array con los elementos filtrados
 */
export function filtrar(nums: number[], predicado: (n: number) => boolean): number[] {
  // TODO: implementa la logica
  return [];
}

/**
 * Crea y retorna una funcion "multiplicadora". La funcion retornada
 * recibe un numero y lo multiplica por el factor dado.
 * Ejemplo: const doble = crearMultiplicador(2); doble(5) => 10
 * @param factor - El factor de multiplicacion
 * @returns Una funcion que multiplica por el factor
 */
export function crearMultiplicador(factor: number): (n: number) => number {
  // TODO: retorna una arrow function
  return (n: number) => 0;
}

function main(): void {
  console.log("aplicar:", aplicar([1, 2, 3], (n) => n * 2));
  const dobleYSuma1 = componer((x) => x + 1, (x) => x * 2);
  console.log("componer:", dobleYSuma1(3));
  console.log("sumarTodos:", sumarTodos(1, 2, 3, 4, 5));
  console.log("filtrar:", filtrar([1, 2, 3, 4, 5], (n) => n % 2 === 0));
  const triple = crearMultiplicador(3);
  console.log("multiplicador:", triple(5));
}

main();
