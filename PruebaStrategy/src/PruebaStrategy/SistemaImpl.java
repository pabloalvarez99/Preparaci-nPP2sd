package PruebaStrategy;

import java.util.ArrayList;

public class SistemaImpl implements Sistema {

	private ArrayList<Vehiculo> vehiculos;
	
	public SistemaImpl() {
		vehiculos = new ArrayList<>();
	}
	
	@Override
	public void agregarVehiculo(String tipo, String VIN, String marca,
			String modelo, int eficiencia) {
		Vehiculo v = VehiculoFactory.getVehiculo(tipo, VIN, marca, modelo, eficiencia);
		vehiculos.add(v);
	}

	@Override
	public void registrarConsumo(String VIN, String modo, int distancia) {
		Vehiculo v = this.buscarVehiculo(VIN);
		v.registrarConsumo(modo, distancia);
	}

	private Vehiculo buscarVehiculo(String VIN) {
		for (int i = 0; i < vehiculos.size(); i++) {
			if (vehiculos.get(i).getVIN().equals(VIN)) {
				return vehiculos.get(i);
			}
		}
		return null;
	}

	@Override
	public String CalcularKilometrajeYConsumo() {
		String m = "";
		
		for (int i = 0; i < vehiculos.size(); i++) {
			Vehiculo v = vehiculos.get(i);
			m += v.getMarca() + " " + v.getModelo() + " CONSUMO: " + v.getConsumo()
			+ ". ODÓMETRO: " + v.getDistanciaTotal() + " [KM] \n";
					
		}
		return m;
	}

	@Override
	public String MayoresConsumidores() {
		Visitor v = new VisitorMayorConsumo();
		
		for (int i = 0; i < vehiculos.size(); i++) {
			vehiculos.get(i).accept(v);
		}
		
		return v.ShowInfo();
	}

	

}
