package Factory;

import Titanes.*;

public class TitanFactory {
	
	public Titan getTitan(String[] partes) {
		
		String nombre = partes[0];

		float peso = Float.valueOf(partes[1]);
		float altura = Float.valueOf(partes[2]);
		float poderBase = Float.valueOf(partes[3]);
		float defensa = Float.valueOf(partes[4]);
		float resistencia = Float.valueOf(partes[5]);
		String alianza = partes[6];
		
		switch (nombre) {
		
		case "Titan Fundador":
			float NivelControl = Float.valueOf(partes[7]);
			return new Fundador(peso, altura, poderBase, defensa, resistencia, alianza, NivelControl);
		
		case "Titan Colosal":
			float PoderDestructivo = Float.valueOf(partes[7]);
			float TemperaturaCorporal = Float.valueOf(partes[8]);
			return new Colosal(peso, altura, poderBase, defensa, resistencia, alianza, PoderDestructivo, TemperaturaCorporal);
			
		case "Titan Hembra":
			float Agilidad = Float.valueOf(partes[7]);
			return new Hembra(peso, altura, poderBase, defensa, resistencia, alianza, Agilidad);
			
		case "Titan Bestia":
			float LargoBrazos = Float.valueOf(partes[7]);
			float FuerzaLanzamiento = Float.valueOf(partes[7]);
			return new Bestia(peso, altura, poderBase, defensa, resistencia, alianza, LargoBrazos, FuerzaLanzamiento);
			
		case "Titan Acorazado":
			float DurezaArmadura = Float.valueOf(partes[7]);
			return new Acorazado(peso, altura, poderBase, defensa, resistencia, alianza, DurezaArmadura);
			
		case "Titan de Ataque":
			float FuerzaDeCombate = Float.valueOf(partes[7]);
			return new DeAtaque(peso, altura, poderBase, defensa, resistencia, alianza, FuerzaDeCombate);
			
		case "Titan Mandíbula":
			float FuerzaMordida = Float.valueOf(partes[7]);
			return new Mandíbula(peso, altura, poderBase, defensa, resistencia, alianza, FuerzaMordida);
			
		case "Titan Carro":
			float VelocidadCarrera = Float.valueOf(partes[7]);
			return new Carro(peso, altura, poderBase, defensa, resistencia, alianza, VelocidadCarrera);
			
		case "Titan Martillo de Guerra":
			String arma = partes[7];
			return new MartilloDeGuerra(peso, altura, poderBase, defensa, resistencia, alianza, arma);
		}
		
		return null;
	}
}
