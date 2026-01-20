package Nivel0_Ruteo;

import javax.swing.*;
import java.awt.*;

/**
 * ============================================
 * EJERCICIO RUTEO 06: GUI - BORDERLAYOUT
 * ============================================
 *
 * INSTRUCCIONES:
 * Dibuja cómo se ve la ventana después de ejecutar el código.
 *
 * RECORDATORIO DE BorderLayout:
 *
 *       ┌─────────────────────────────────┐
 *       │            NORTH                │
 *       ├───────┬─────────────┬───────────┤
 *       │       │             │           │
 *       │ WEST  │   CENTER    │   EAST    │
 *       │       │             │           │
 *       ├───────┴─────────────┴───────────┤
 *       │            SOUTH                │
 *       └─────────────────────────────────┘
 */

public class Ruteo06_BorderLayout {

    public static void main(String[] args) {
        JFrame frame = new JFrame("BorderLayout Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel(new BorderLayout());

        JButton btnNorth = new JButton("Arriba");
        JButton btnSouth = new JButton("Abajo");
        JButton btnEast = new JButton("Derecha");
        JButton btnWest = new JButton("Izquierda");
        JButton btnCenter = new JButton("Centro");

        panel.add(btnNorth, BorderLayout.NORTH);
        panel.add(btnSouth, BorderLayout.SOUTH);
        panel.add(btnEast, BorderLayout.EAST);
        panel.add(btnWest, BorderLayout.WEST);
        panel.add(btnCenter, BorderLayout.CENTER);

        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }
}

/*
 * DIBUJA LA INTERFAZ:
 *
 * ┌─────────────────────────────────────┐
 * │                                     │
 * │                                     │
 * │                                     │
 * │                                     │
 * │                                     │
 * │                                     │
 * │                                     │
 * │                                     │
 * └─────────────────────────────────────┘
 *
 *
 *
 *
 *
 * SOLUCIÓN:
 *
 * ┌─────────────────────────────────────┐
 * │           [  Arriba  ]              │
 * ├─────────┬───────────────┬───────────┤
 * │         │               │           │
 * │[Izquier-│   [Centro]    │ [Derecha] │
 * │   da]   │               │           │
 * │         │               │           │
 * ├─────────┴───────────────┴───────────┤
 * │           [  Abajo  ]               │
 * └─────────────────────────────────────┘
 *
 * NOTA: CENTER ocupa todo el espacio restante.
 */
