package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 69: PLANTA FACTORY (DESDE TEXTO)
 * ============================================
 *
 * OBJETIVO: Factory que crea objetos desde líneas de texto/archivo.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Planta con:
 *    - nombreComun, nombreCientifico, requiereSol (boolean), riegoSemanal (int)
 *    - Método abstracto getTipo(): String
 *    - Método abstracto getCuidadosEspeciales(): String
 *    - toString()
 *
 * 2. Crear subclases:
 *    - Cactus: tipo "Suculenta", cuidados "Poco riego, mucho sol"
 *    - Orquidea: tipo "Ornamental", cuidados "Humedad, luz indirecta"
 *    - Tomate: tipo "Hortaliza", cuidados "Sol, riego regular"
 *    - Helecho: tipo "Follaje", cuidados "Sombra, humedad"
 *    - Lavanda: tipo "Aromática", cuidados "Sol, suelo drenado"
 *
 * 3. Crear PlantaFactory con:
 *
 *    public static Planta crearDesdeLinea(String linea)
 *
 *    Formato de línea: "tipo|nombreComun|nombreCientifico|sol|riegoSemanal"
 *    tipo: CACTUS, ORQUIDEA, TOMATE, HELECHO, LAVANDA
 *    sol: SI/NO
 *    riegoSemanal: 1-7
 *
 *    Ejemplo: "CACTUS|Nopal|Opuntia ficus-indica|SI|1"
 *
 * 4. Crear método en Factory:
 *    public static ArrayList<Planta> crearDesdeLineas(String[] lineas)
 *    - Itera y llama crearDesdeLinea, ignora líneas vacías o inválidas
 *
 * 5. En el main:
 *    - Crear array de líneas de ejemplo (5 plantas)
 *    - Usar crearDesdeLineas
 *    - Mostrar cada planta
 *    - Contar por tipo
 *    - Listar las que requieren sol
 *
 * SALIDA ESPERADA:
 * === PLANTAS CARGADAS ===
 * Nopal (Opuntia ficus-indica) - Suculenta
 * Cuidados: Poco riego, mucho sol - Riego: 1/semana
 *
 * ...
 *
 * Por tipo: Suculenta 1, Ornamental 1, Hortaliza 1, Follaje 1, Aromática 1
 * Requieren sol: 3 plantas
 */

public class Ejercicio69_PlantaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí
        // Ejemplo de líneas para probar sin archivo:
        // String[] lineas = {
        //     "CACTUS|Nopal|Opuntia ficus-indica|SI|1",
        //     "ORQUIDEA|Orquídea Phal|Phalaenopsis|NO|2",
        //     ...
        // };

    }
}

// TODO: Crear clase abstracta Planta y subclases

// TODO: Crear PlantaFactory con crearDesdeLinea y crearDesdeLineas
