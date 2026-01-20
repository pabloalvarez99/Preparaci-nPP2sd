package PropertyBoss;

public abstract class Propiedad {

	private String calle;
	private int numero; 
	private String comuna;
	private int avaluo;

	public Propiedad(String calle, int numero, String comuna, int avaluo) {
		this.calle = calle;
		this.numero = numero;
		this.comuna = comuna;
		this.avaluo = avaluo;
	}
	
	public String getCalle() {
		return calle;
	}


	public int getNumero() {
		return numero;
	}


	public String getComuna() {
		return comuna;
	}


	public int getAvaluo() {
		return avaluo;
	}

	public abstract void accept(Visitor v);
	
}
