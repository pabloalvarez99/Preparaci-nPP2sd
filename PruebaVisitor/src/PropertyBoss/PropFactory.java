package PropertyBoss;

public class PropFactory {

	public static Propiedad getPropiedad(String tipo, String calle, int numero, 
			String comuna, int avaluo, String[] atributosExtra) {
		Propiedad p = null;
		
		switch (tipo) {
		case "Casa Independiente":
			int costoAseoMunicipal = Integer.valueOf(atributosExtra[0]);
			p = new Independiente(calle, numero, comuna, avaluo, costoAseoMunicipal);
			return p;
			
		case "Casa de Uso Comercial":
			String TipoPatente = atributosExtra[0];
			p = new UsoComercial(calle, numero, comuna, avaluo, TipoPatente);
			return p;
			
		case "Casa en Condominio":
			String letra = atributosExtra[0];
			int costoGastosComunes = Integer.valueOf(atributosExtra[1]);
			p = new Condominio(calle, numero, comuna, avaluo, letra, costoGastosComunes);
			return p;
			
		case "Departamento":
			int numeroDepto = Integer.valueOf(atributosExtra[1]);
			letra = atributosExtra[0];
			p = new Departamento(calle, numero, comuna, avaluo, numeroDepto, letra);
			return p;
			
		case "Espacio Comercial":
			int numeroLocal = Integer.valueOf(atributosExtra[0]);
			TipoPatente = atributosExtra[1];
			p = new Tienda(calle, numero, comuna, avaluo, numeroLocal, TipoPatente);
			return p;
		}
		return p;
	}
}
