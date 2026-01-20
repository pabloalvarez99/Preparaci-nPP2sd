package simulacro;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class ImagePanel extends JPanel {

    private int[][][] imageMatrix;

    public void setImageMatrix(int[][][] matrix) {
        this.imageMatrix = matrix;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imageMatrix != null) {
            int height = imageMatrix.length;
            int width = imageMatrix[0].length;
            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    Color pixelColor = new Color(imageMatrix[i][j][0], imageMatrix[i][j][1], imageMatrix[i][j][2]);
                    g.setColor(pixelColor);
                    g.fillRect(j, i, 1, 1);
                }
            }
        }
    }
}