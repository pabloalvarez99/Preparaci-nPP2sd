package Nivel0_Ruteo;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================
 * EJERCICIO RUTEO 09: FACTORY ABSTRACTA (TIPO EXAMEN)
 * ============================================
 *
 * Este ejercicio es MUY similar al Problema 1 del examen real.
 * Debes seguir la ejecución y dibujar la interfaz resultante.
 *
 * INSTRUCCIONES:
 * 1. Sigue el código línea por línea
 * 2. Determina qué Factory se instancia según el número ingresado
 * 3. Dibuja la interfaz gráfica resultante
 * 4. Indica qué botón tiene el ActionListener
 *
 * SUPOSICIÓN: El usuario ingresa los dígitos 1, 2, 3, 4 (RUT: 1234)
 */

class Configurador {
    public static void preguntar() {
        // Simularemos que el usuario ingresa: 1, 2, 3, 4
        int a = 1;  // primer dígito
        int b = 2;  // segundo dígito
        int c = 3;  // tercer dígito
        int d = 4;  // cuarto dígito

        int t = a + 10*b + 100*c + 1000*d;  // t = 1 + 20 + 300 + 4000 = 4321
        int q = t % 2;  // q = 4321 % 2 = 1 (impar)

        System.out.println("t = " + t);
        System.out.println("q = " + q);

        MiFactory.configurar(q);
    }
}

abstract class MiFactory {
    private static MiFactory factory = null;

    protected MiFactory() { }

    public static void configurar(int num) {
        if ((num % 2) == 0) {
            factory = new MiFactory1();
            System.out.println("Creando MiFactory1");
        } else {
            factory = new MiFactory2();
            System.out.println("Creando MiFactory2");
        }
    }

    public static MiFactory getInstance() {
        return factory;
    }

    public abstract JPanel crearPanel();
    public abstract void agregarBoton(JPanel panel, JButton b);
}

class MiFactory1 extends MiFactory {
    private int contador = 0;

    @Override
    public JPanel crearPanel() {
        System.out.println("MiFactory1.crearPanel() - BorderLayout");
        return new JPanel(new BorderLayout());
    }

    @Override
    public void agregarBoton(JPanel panel, JButton button) {
        System.out.println("MiFactory1.agregarBoton() - contador=" + contador);
        switch(contador) {
            case 0: panel.add(button, BorderLayout.NORTH); break;
            case 1: panel.add(button, BorderLayout.SOUTH); break;
            case 2: panel.add(button, BorderLayout.EAST); break;
            case 3: panel.add(button, BorderLayout.WEST); break;
            case 4: panel.add(button, BorderLayout.CENTER); break;
        }
        contador++;
        if (contador > 4) contador = 0;
    }
}

class MiFactory2 extends MiFactory {
    @Override
    public JPanel crearPanel() {
        System.out.println("MiFactory2.crearPanel() - BoxLayout");
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.PAGE_AXIS));
        return p;
    }

    @Override
    public void agregarBoton(JPanel panel, JButton boton) {
        System.out.println("MiFactory2.agregarBoton()");
        panel.add(boton);
    }
}

public class Ruteo09_FactoryAbstracta {

    public static void main(String[] args) {
        Configurador.preguntar();

        JFrame frame = new JFrame("Prueba Ruteo");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setSize(300, 300);

        frame.getContentPane().add(createGUI());

        frame.setVisible(true);
    }

    private static JPanel createGUI() {
        JPanel panel = MiFactory.getInstance().crearPanel();

        List<String> nombres = new ArrayList<>();
        nombres.add("Btn1");
        nombres.add("Btn2");
        nombres.add("Btn3");
        nombres.add("Btn4");
        nombres.add("Btn5");

        JButton b = null;
        for (String n : nombres) {
            b = new JButton(n);
            MiFactory.getInstance().agregarBoton(panel, b);
        }

        // ActionListener solo al ÚLTIMO botón
        b.addActionListener(e -> {
            System.out.println("Hola, soy el botón");
        });

        return panel;
    }
}

/*
 * ============================================
 * PREGUNTAS A RESPONDER:
 * ============================================
 *
 * 1. Con RUT 1234, ¿qué Factory se instancia?
 *    Respuesta: _______________________
 *
 * 2. ¿Qué Layout usa el panel?
 *    Respuesta: _______________________
 *
 * 3. DIBUJA la interfaz gráfica resultante:
 *
 *    ┌─────────────────────────┐
 *    │                         │
 *    │                         │
 *    │                         │
 *    │                         │
 *    │                         │
 *    │                         │
 *    │                         │
 *    └─────────────────────────┘
 *
 * 4. ¿Qué botón tiene el ActionListener?
 *    Respuesta: _______________________
 *
 * 5. ¿Qué pasa al presionar el botón X de la ventana?
 *    Respuesta: _______________________
 *
 *
 *
 *
 *
 *
 *
 * ============================================
 * SOLUCIONES:
 * ============================================
 *
 * 1. MiFactory2 (porque q=1, que es impar)
 *
 * 2. BoxLayout con PAGE_AXIS (vertical)
 *
 * 3. Interfaz (BoxLayout vertical):
 *    ┌─────────────────────────┐
 *    │        [Btn1]           │
 *    │        [Btn2]           │
 *    │        [Btn3]           │
 *    │        [Btn4]           │
 *    │        [Btn5]           │
 *    │                         │
 *    └─────────────────────────┘
 *    (Botones apilados verticalmente)
 *
 * 4. Btn5 (el último, porque b queda con la última referencia)
 *
 * 5. DO_NOTHING_ON_CLOSE: La ventana no se cierra,
 *    no pasa nada visible.
 *
 * SALIDA EN CONSOLA:
 * t = 4321
 * q = 1
 * Creando MiFactory2
 * MiFactory2.crearPanel() - BoxLayout
 * MiFactory2.agregarBoton()
 * MiFactory2.agregarBoton()
 * MiFactory2.agregarBoton()
 * MiFactory2.agregarBoton()
 * MiFactory2.agregarBoton()
 */
