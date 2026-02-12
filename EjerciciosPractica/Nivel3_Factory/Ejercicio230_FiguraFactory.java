package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 230: FACTORY DE FIGURAS
 * ============================================
 *
 * OBJETIVO: Crear figuras geométricas desde string "tipo|parametros".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Figura con:
 *    - nombre (String)
 *    - Método abstracto double getArea()
 *    - Método abstracto double getPerimetro()
 *
 * 2. Crear subclases:
 *    - Circulo: radio
 *    - Rectangulo: base, altura
 *    - Triangulo: lado1, lado2, lado3 (validar que formen triángulo)
 *
 * 3. Crear FiguraFactory:
 *    - fromString(String linea): "CIRCULO|5" o "RECTANGULO|4|3" o "TRIANGULO|3|4|5"
 *
 * 4. Crear ColeccionFiguras con ArrayList<Figura>:
 *    - agregar(Figura f), cargarDesdeLineas(ArrayList<String>)
 *    - getAreaTotal(), getPerimetroTotal()
 *    - getMayorArea(): figura con área máxima
 *
 * 5. En el main:
 *    - Cargar círculo 5, rectángulo 4x3, triángulo 3-4-5
 *
 * SALIDA ESPERADA:
 * Área total: 78.54 + 12 + 6 = 96.54
 */

public class Ejercicio230_FiguraFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Figura + subclases, FiguraFactory, ColeccionFiguras
