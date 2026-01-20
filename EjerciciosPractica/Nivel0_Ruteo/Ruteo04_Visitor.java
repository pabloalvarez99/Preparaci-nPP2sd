package Nivel0_Ruteo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO RUTEO 04: PATRÓN VISITOR
 * ============================================
 *
 * INSTRUCCIONES:
 * Sigue la ejecución del código línea por línea.
 * Presta especial atención al "double dispatch" del Visitor.
 *
 * PREGUNTAS:
 * 1. ¿Qué se imprime en consola?
 * 2. ¿En qué orden se llaman los métodos visit()?
 * 3. ¿Cuál es el resultado final del visitor?
 */

interface FiguraVisitor {
    void visit(Circulo c);
    void visit(Rectangulo r);
    void visit(Triangulo t);
}

abstract class Figura {
    protected String color;

    public Figura(String color) {
        this.color = color;
    }

    public abstract void accept(FiguraVisitor v);
    public abstract double getArea();
}

class Circulo extends Figura {
    private double radio;

    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }

    @Override
    public void accept(FiguraVisitor v) {
        System.out.println("Circulo.accept() llamado");
        v.visit(this);
    }

    @Override
    public double getArea() {
        return Math.PI * radio * radio;
    }

    public double getRadio() { return radio; }
}

class Rectangulo extends Figura {
    private double base, altura;

    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public void accept(FiguraVisitor v) {
        System.out.println("Rectangulo.accept() llamado");
        v.visit(this);
    }

    @Override
    public double getArea() {
        return base * altura;
    }
}

class Triangulo extends Figura {
    private double base, altura;

    public Triangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public void accept(FiguraVisitor v) {
        System.out.println("Triangulo.accept() llamado");
        v.visit(this);
    }

    @Override
    public double getArea() {
        return (base * altura) / 2;
    }
}

class VisitorAreaTotal implements FiguraVisitor {
    private double areaTotal = 0;
    private int contadorCirculos = 0;

    @Override
    public void visit(Circulo c) {
        System.out.println("visit(Circulo) - Radio: " + c.getRadio());
        areaTotal += c.getArea();
        contadorCirculos++;
    }

    @Override
    public void visit(Rectangulo r) {
        System.out.println("visit(Rectangulo) - Area: " + r.getArea());
        areaTotal += r.getArea();
    }

    @Override
    public void visit(Triangulo t) {
        System.out.println("visit(Triangulo) - Area: " + t.getArea());
        areaTotal += t.getArea();
    }

    public double getAreaTotal() { return areaTotal; }
    public int getContadorCirculos() { return contadorCirculos; }
}

public class Ruteo04_Visitor {

    public static void main(String[] args) {
        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Circulo("rojo", 2));
        figuras.add(new Rectangulo("azul", 4, 3));
        figuras.add(new Circulo("verde", 1));
        figuras.add(new Triangulo("amarillo", 6, 4));

        System.out.println("=== APLICANDO VISITOR ===");

        VisitorAreaTotal visitor = new VisitorAreaTotal();

        for (Figura f : figuras) {
            f.accept(visitor);
            System.out.println("---");
        }

        System.out.println("Area total: " + visitor.getAreaTotal());
        System.out.println("Circulos encontrados: " + visitor.getContadorCirculos());
    }
}

/*
 * ESPACIO PARA TU RESPUESTA:
 *
 * Escribe la salida en consola:
 *
 * 1. _____________________________
 * 2. _____________________________
 * 3. _____________________________
 * 4. _____________________________
 * 5. _____________________________
 * ... (continúa)
 *
 *
 * PREGUNTA CLAVE:
 * Cuando se ejecuta f.accept(visitor) donde f es un Circulo,
 * ¿qué método visit() se ejecuta y por qué?
 *
 * Respuesta: _________________________________
 *
 *
 *
 *
 *
 * SOLUCIÓN:
 *
 * === APLICANDO VISITOR ===
 * Circulo.accept() llamado
 * visit(Circulo) - Radio: 2.0
 * ---
 * Rectangulo.accept() llamado
 * visit(Rectangulo) - Area: 12.0
 * ---
 * Circulo.accept() llamado
 * visit(Circulo) - Radio: 1.0
 * ---
 * Triangulo.accept() llamado
 * visit(Triangulo) - Area: 12.0
 * ---
 * Area total: 40.566... (12.566 + 12 + 3.14 + 12)
 * Circulos encontrados: 2
 *
 * EXPLICACIÓN:
 * El "double dispatch" funciona así:
 * 1. f.accept(visitor) llama al accept() de la subclase real (Circulo)
 * 2. Dentro de accept(), v.visit(this) pasa "this" que es Circulo
 * 3. Java selecciona visit(Circulo) por el tipo de "this"
 */
