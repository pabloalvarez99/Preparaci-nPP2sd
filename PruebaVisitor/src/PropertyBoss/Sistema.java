package PropertyBoss;

public interface Sistema {

	void AgregarBienRaiz(String tipo, String calle, int numero, String comuna, int avaluo, String[] atributosExtra);

	String CalcularMesSinAdmin();

	String CalcularMesConAdmin();

}
