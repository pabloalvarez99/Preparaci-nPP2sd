package IntensivaPrincipal;

import java.util.ArrayList;

import Factory.*;
import Titanes.*;

public class SistemaImpl implements Sistema{

	private static SistemaImpl instancia;
	
	private SistemaImpl() {}

	public static Sistema getInstance() {
		
		if (instancia == null) {
			instancia = new SistemaImpl();
		} 
		return instancia;
		
	}

	private ArrayList<Titan> titanes = new ArrayList<>();
	
	@Override
	public void CargarDato(String[] partes) {
		
		TitanFactory factory = new TitanFactory();
		Titan t = factory.getTitan(partes);
		
		titanes.add(t);

	}

	/*
	Poder por nación (debe poder imprimir el poder total de cada nación y cual mantiene una ventaja militar). 
	Poder de cada titan y titan más fuerte (debe imprimir los 9 titanes y su poder militar, y ver cual es el mas fuerte).
	*/
	
	@Override
	public String CalcularPoderNacion() {
		
		double poderM = 0;
		double poderE = 0;
		
		for (Titan t : titanes) {
			switch (t.getAlianza()) {
			case "Marley":
				poderM += t.usarStrategy();
			case "Eldia":
				poderE += t.usarStrategy();
			}
		}
		
		return null;
	}

	@Override
	public String CalcularPoderTitan() {
		
		for (int i = 0; i < titanes.size(); i++) {
			
		}
		
		return null;
	}

	
	
}
