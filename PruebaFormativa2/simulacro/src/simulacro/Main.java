package simulacro;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		int[][][] imageMatrix = createImageFromFile("UCENIN.txt");
		
		DesplegarMenu(imageMatrix);
		
	}

	private static void DesplegarMenu(int[][][] imageMatrix) {

		System.out.println("\n--- Bienvenido al Editor de Imágenes ---");
		System.out.println("\nSelecciones una opción");
		System.out.println("C: Cargar Imagen");
		System.out.println("M: Mostrar Imagen");
		System.out.println("B: Aplicar Blur");
		System.out.println("G: Convertir a escala de grises");
		System.out.println("X: Pixelar");
		System.out.println("I: Invertir");
		System.out.println("N: Blanco y negro (nommal)");
		System.out.println("D: Blanco y negro (dither)");
		System.out.println("S: Salir");

		Scanner lector = new Scanner(System.in);

		int ver = 0;
		while (ver == 0) {
			
			System.out.print(">");
			String opcion = lector.nextLine();
			
			switch (opcion) {
			
			case "C":
				CargarImagen(lector, imageMatrix);
				break;
				
			case "M":
				MostrarImagen(imageMatrix);
				break;
				
			case "B":
				Blur(imageMatrix);
				break;
				
			case "G":
				EscalarGrises(imageMatrix);
				break;
			
			case "X":
				Pixelar(imageMatrix);
				break;
			
			case "I":
				Invertir(imageMatrix);
				break;
			
			case "N":
				ByN(imageMatrix);
				break;
			
			case "D":
				ByNDither(imageMatrix);
				break;
			
			case "S":
				ver = 1;
				break;
				
			default:
				System.out.println("Opción no válida");
			}
			
		}
		
		lector.close();
		
	}

	private static void CargarImagen(Scanner lector, int[][][] imageMatrix) {
		System.out.println("Ingrese el nombre del archivo con la imagen en txt");
		String txt = lector.nextLine();
		imageMatrix = createImageFromFile(txt);
	}

	private static void MostrarImagen(int[][][] imageMatrix) {
		if (imageMatrix == null) {
			System.out.println("Could not load the image. The program will close.");
			return;
		}
		JFrame frame = new JFrame("Image Viewer");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ImagePanel imagePanel = new ImagePanel();
		imagePanel.setPreferredSize(new Dimension(imageMatrix[0].length, imageMatrix.length));
		frame.getContentPane().add(imagePanel);
		imagePanel.setImageMatrix(imageMatrix);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);

	}

	private static void Blur(int[][][] imageMatrix) {

		for (int i = 0; i < imageMatrix.length; i++) {
			for (int j = 0; j < imageMatrix[0].length; j++) {
				BlurVerde(i,j, imageMatrix);
				BlurRojo(i,j, imageMatrix);
				BlurAzul(i,j, imageMatrix);
			}
		}
	
	}
	private static void BlurRojo(int i, int j, int[][][] imageMatrix) {
		int k = CalcularPromedioVecinos(i,j,imageMatrix, 0);
		imageMatrix[i][j][2] = (int) ((imageMatrix[i][j][0] + k) / 2);
	}

	private static void BlurVerde(int i, int j, int[][][] imageMatrix) {
		
		int k = CalcularPromedioVecinos(i,j,imageMatrix, 1);
		imageMatrix[i][j][2] = (int) ((imageMatrix[i][j][1] + k) / 2);
	}

	private static void BlurAzul(int i, int j, int[][][] imageMatrix) {
		int k = CalcularPromedioVecinos(i,j,imageMatrix, 2);
		imageMatrix[i][j][2] = (int) ((imageMatrix[i][j][2] + k) / 2);
	}

	private static int CalcularPromedioVecinos(int i, int j, int[][][] imageMatrix, int k) {
		if (i == 0) return 0;
		if (j == 0) return 0;
		if (i == imageMatrix.length-1) return 0;
		if (j == imageMatrix[0].length-1) return 0;
		
		int suma = 0;
		suma += imageMatrix[i-1][j][k];
		suma += imageMatrix[i+1][j][k];
		suma += imageMatrix[i][j-1][k];
		suma += imageMatrix[i][j+1][k];
		suma += imageMatrix[i-1][j-1][k];
		suma += imageMatrix[i+1][j+1][k];
		suma += imageMatrix[i-1][j+1][k];
		suma += imageMatrix[i+1][j-1][k];
		double prom = suma / 8;
		return (int) prom;
	}
	
	private static void EscalarGrises(int[][][] imageMatrix) {
		
		for (int i = 0; i < imageMatrix.length; i++) {
			for (int j = 0; j < imageMatrix[0].length; j++) {
				
				EscalarGris(i, j, imageMatrix);
				
			}
		}
	}

	private static void EscalarGris(int i, int j, int[][][] imageMatrix) {

		int newColor = (int) ((imageMatrix[i][j][0] * 0.21) + (imageMatrix[i][j][1] * 0.71) + (imageMatrix[i][j][2] * 0.07));

		imageMatrix[i][j][0] = newColor;
		imageMatrix[i][j][1] = newColor;
		imageMatrix[i][j][2] = newColor;
		
	}

	private static void Pixelar(int[][][] imageMatrix) {
		
		for (int i = 0; i < imageMatrix.length; i++) {
			for (int j = 0; j < imageMatrix[0].length; j++) {
				
				Pixel(i, j, imageMatrix);
				
			}
		}
		
	}

	private static void Pixel(int i, int j, int[][][] imageMatrix) {
		
		int k = CalcularPromedioVecinos(i,j,imageMatrix, 0);
		imageMatrix[i][j][0] = k;
		
		k = CalcularPromedioVecinos(i,j,imageMatrix, 1);
		imageMatrix[i][j][1] = k;
		
		k = CalcularPromedioVecinos(i,j,imageMatrix, 2);
		imageMatrix[i][j][2] = k;
	
	}

	private static void Invertir(int[][][] imageMatrix) {

		for (int i = 0; i < imageMatrix.length; i++) {
			for (int j = 0; j < imageMatrix[0].length; j++) {
				
				InvertirColor(i, j, imageMatrix);
				
			}
		}
		
	}

	private static void InvertirColor(int i, int j, int[][][] imageMatrix) {
		
		int k = imageMatrix[i][j][0];
		imageMatrix[i][j][0] = 255 - k; 
		
		k = imageMatrix[i][j][1];
		imageMatrix[i][j][1] = 255 - k; 
		
		k = imageMatrix[i][j][2];
		imageMatrix[i][j][2] = 255 - k; 
		
	}

	private static void ByN(int[][][] imageMatrix) {
		
		int promedios[] = CalcularPromedios(imageMatrix);
		System.out.println(promedios[0]);
		for (int i = 0; i < imageMatrix.length; i++) {
			for (int j = 0; j < imageMatrix[0].length; j++) {
				
				
				int color = imageMatrix[i][j][0];
				if (color >= promedios[0]) {
					imageMatrix[i][j][0] = 255;
				} else {
					imageMatrix[i][j][0] = 0;
				}
				
				color = imageMatrix[i][j][1];
				if (color >= promedios[1]) {
					imageMatrix[i][j][1] = 255;
				} else {
					imageMatrix[i][j][1] = 0;
				}
				
				color = imageMatrix[i][j][2];
				if (color >= promedios[2]) {
					imageMatrix[i][j][2] = 255;
				} else {
					imageMatrix[i][j][2] = 0;
				}
				
			}
		}
		
	}

	private static int[] CalcularPromedios(int[][][] imageMatrix) {
		
		int[] RGBsum = {0, 0, 0};
		int[] cant = {0, 0, 0};
		
		for (int i = 0; i < imageMatrix.length; i++) {
			for (int j = 0; j < imageMatrix[0].length; j++) {
				
				RGBsum[0] += imageMatrix[i][j][0];
				cant[0] += 1;
				
				RGBsum[1] += imageMatrix[i][j][1];
				cant[1] += 1;
				
				RGBsum[2] += imageMatrix[i][j][2];
				cant[2] += 1;
			}
		}
		
		int[] prom = {RGBsum[0] / cant[0], RGBsum[1] / cant[1], RGBsum[2] / cant[2]};
		
		return prom;
	}

	private static void ByNDither(int[][][] imageMatrix) {
		// TODO Auto-generated method stub
		
	}

	private static int[][][] createImageFromFile(String filePath) {
		try (Scanner scanner = new Scanner(new File(filePath))) {
			String[] dimensions = scanner.nextLine().split(" ");
			int width = Integer.parseInt(dimensions[0].trim());
			int height = Integer.parseInt(dimensions[1].trim());

			int[][][] image = new int[height][width][3];
			int currentRow = 0;

			while (scanner.hasNextLine() && currentRow < height) {
				String[] values = scanner.nextLine().replace(",", " ").trim().split("\\s+");
				for (int j = 0; j < width; j++) {
					image[currentRow][j][0] = Integer.parseInt(values[j * 3]); // R
					image[currentRow][j][1] = Integer.parseInt(values[j * 3 + 1]); // G
					image[currentRow][j][2] = Integer.parseInt(values[j * 3 + 2]); // B
				}
				currentRow++;
			}
			return image;

		} catch (IOException e) {
			System.err.println("Error reading the file: " + e.getMessage());
			return null;
		} catch (NumberFormatException e) {
			System.err.println("Error parsing a number from the file: " + e.getMessage());
			return null;
		}
	}
}