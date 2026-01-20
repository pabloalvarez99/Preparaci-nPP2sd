package Titanes;

import Strategy.Strategy;

public abstract class Titan {

	protected float peso;
	protected float altura;
	protected float poderBase;
	protected float defensa;
	protected float resistencia;
	protected String alianza;
	
	protected Strategy calcularPoder;
	
	public Titan(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza) {
		this.peso = peso;
		this.altura = altura;
		this.poderBase = poderBase;
		this.defensa = defensa;
		this.resistencia = resistencia;
		this.alianza = alianza;
	}

	public float getPeso() {
		return peso;
	}

	public float getAltura() {
		return altura;
	}

	public float getPoderBase() {
		return poderBase;
	}

	public float getDefensa() {
		return defensa;
	}

	public float getResistencia() {
		return resistencia;
	}

	public String getAlianza() {
		return alianza;
	}
	
	public abstract double usarStrategy();
	
}

