package PropertyBoss;

public class Departamento extends Propiedad {

	private int numeroDepto;
	private String letra;
	
	public Departamento(String calle, int numero, String comuna, int avaluo, int numeroDepto, String letra) {
		super(calle, numero, comuna, avaluo);
		this.numeroDepto = numeroDepto;
		this.letra = letra;
	}

	public int getNumeroDepto() {
		return numeroDepto;
	}

	public String getLetra() {
		return letra;
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}

	public int getPiso() {
		int piso = numeroDepto / 100;
		return piso;
	}
}
