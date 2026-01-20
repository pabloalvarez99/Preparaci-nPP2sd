package Strategy;

public class FundadorStrategy implements Strategy {

	private static FundadorStrategy instance;
	
	private FundadorStrategy(float poderBase, float nivelControl) {
		this.poderBase = poderBase;
		this.nivelControl = nivelControl;
	}
	
	public static Strategy getInstance(float poderBase, float nivelControl) {
		if (instance == null) {
			instance = new FundadorStrategy(poderBase, nivelControl);
		}
		return instance;
	}
	
	private float poderBase;
	private float nivelControl;

	@Override
	public double getCalculo() {
		return Math.pow(poderBase * nivelControl, 2);
	}

	

}
