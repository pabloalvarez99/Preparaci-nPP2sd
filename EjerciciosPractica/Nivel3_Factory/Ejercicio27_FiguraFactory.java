package Nivel3_Factory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 27: FIGURA FACTORY DESDE ARCHIVO
 * ============================================
 *
 * OBJETIVO: Factory que crea objetos desde archivo de texto.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Figura con:
 *    - Atributo: color
 *    - Métodos abstractos: calcularArea(), calcularPerimetro(), getNombre()
 *    - toString()
 *
 * 2. Crear subclases:
 *    - Circulo: radio
 *    - Cuadrado: lado
 *    - Rectangulo: base, altura
 *    - Triangulo: base, altura, lado1, lado2, lado3
 *
 * 3. Crear archivo figuras.txt con formato:
 *    tipo,color,param1,param2,...
 *
 *    Ejemplo:
 *    circulo,rojo,5.0
 *    cuadrado,azul,4.0
 *    rectangulo,verde,6.0,3.0
 *    triangulo,amarillo,5.0,4.0,5.0,5.0,6.0
 *
 * 4. Crear clase FiguraFactory con:
 *
 *    public static Figura crearFigura(String[] datos) {
 *        String tipo = datos[0];
 *        String color = datos[1];
 *
 *        switch(tipo.toLowerCase()) {
 *            case "circulo":
 *                double radio = Double.parseDouble(datos[2]);
 *                return new Circulo(color, radio);
 *            case "cuadrado":
 *                double lado = Double.parseDouble(datos[2]);
 *                return new Cuadrado(color, lado);
 *            // ... etc
 *        }
 *    }
 *
 *    public static ArrayList<Figura> cargarDesdeArchivo(String ruta) {
 *        ArrayList<Figura> figuras = new ArrayList<>();
 *        // Leer archivo línea por línea
 *        // Cada línea: split(",") -> crearFigura(partes)
 *        return figuras;
 *    }
 *
 * 5. En el main:
 *    - Cargar figuras desde archivo
 *    - Mostrar cada figura con área y perímetro
 *    - Calcular área total
 *    - Encontrar figura mayor y menor
 *
 * SALIDA ESPERADA:
 * === CARGANDO FIGURAS DESDE ARCHIVO ===
 * Archivo: figuras.txt
 *
 * Leyendo línea 1: circulo,rojo,5.0
 * -> Círculo rojo (radio=5.0) creado
 *
 * Leyendo línea 2: cuadrado,azul,4.0
 * -> Cuadrado azul (lado=4.0) creado
 *
 * ...
 *
 * === FIGURAS CARGADAS (5) ===
 * 1. Círculo rojo
 *    Radio: 5.0
 *    Área: 78.54 | Perímetro: 31.42
 *
 * 2. Cuadrado azul
 *    Lado: 4.0
 *    Área: 16.0 | Perímetro: 16.0
 *
 * ...
 *
 * === RESUMEN ===
 * Área total: 156.78
 * Mayor área: Círculo rojo (78.54)
 * Menor área: Cuadrado azul (16.0)
 */

public class Ejercicio27_FiguraFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Figura

// TODO: Crear Circulo, Cuadrado, Rectangulo, Triangulo

// TODO: Crear clase FiguraFactory
