package ar.edu.ungs.billetera;

public class CuentaPremium  extends Cuenta {
	
	private double depositoInicial;
	private double minimoEnCuenta = 500000;

	public CuentaPremium(String alias, double depositoInicial) {
		super(alias);
        if (depositoInicial < minimoEnCuenta) {
            throw new RuntimeException("Depósito inicial menor al mínimo para crear Cuenta Premium");
        }
        
        this.depositoInicial = depositoInicial;
        acreditar(depositoInicial);
	}
	
	@Override
	public String getTipo() {
		
		return "Cuenta Premium";
	}
}
