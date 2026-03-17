package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 08: FIGURAS GEOMÉTRICAS (ABSTRACTA)
 * ============================================
 *
 * OBJETIVO: Practicar clases abstractas y métodos abstractos.
 *
 * INSTRUCCIONES:
 * 1. Crear clase ABSTRACTA Figura con:
 *    - Atributo protegido: color (String)
 *    - Constructor con color
 *    - Getter para color
 *    - Método ABSTRACTO calcularArea(): double
 *    - Método ABSTRACTO calcularPerimetro(): double
 *    - Método concreto describir(): imprime tipo y color
 *
 * 2. Crear clase Circulo extends Figura:
 *    - Atributo: radio (double)
 *    - Constructor con color y radio
 *    - Implementar calcularArea(): Math.PI * radio * radio
 *    - Implementar calcularPerimetro(): 2 * Math.PI * radio
 *
 * 3. Crear clase Cuadrado extends Figura:
 *    - Atributo: lado (double)
 *    - Constructor con color y lado
 *    - Implementar calcularArea(): lado * lado
 *    - Implementar calcularPerimetro(): 4 * lado
 *
 * 4. Crear clase Triangulo extends Figura:
 *    - Atributos: base, altura, lado1, lado2, lado3 (double)
 *    - Constructor con color, base, altura y los 3 lados
 *    - Implementar calcularArea(): (base * altura) / 2
 *    - Implementar calcularPerimetro(): lado1 + lado2 + lado3
 *
 * 5. En el main:
 *    - Crear Circulo rojo con radio 5
 *    - Crear Cuadrado azul con lado 4
 *    - Crear Triangulo verde con base 6, altura 4, lados 5,5,6
 *    - Mostrar área y perímetro de cada uno
 *    - Encontrar la figura con mayor área
 *
 * SALIDA ESPERADA:
 * === CÍRCULO ===
 * Color: Rojo
 * Radio: 5.0
 * Área: 78.54
 * Perímetro: 31.42
 *
 * === CUADRADO ===
 * Color: Azul
 * Lado: 4.0
 * Área: 16.0
 * Perímetro: 16.0
 *
 * === TRIÁNGULO ===
 * Color: Verde
 * Base: 6.0, Altura: 4.0
 * Área: 12.0
 * Perímetro: 16.0
 *
 * Figura con mayor área: Círculo (78.54)
 */

public class Ejercicio08_Figuras {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase ABSTRACTA Figura

// TODO: Crear clase Circulo extends Figura

// TODO: Crear clase Cuadrado extends Figura

// TODO: Crear clase Triangulo extends Figura
