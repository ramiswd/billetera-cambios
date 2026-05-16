package ar.edu.ungs.billetera;

public class CuentaRegular extends Cuenta {

	public CuentaRegular(String alias) {
		super(alias);
	}
	
	@Override
	public String getTipo() {
		
		return "Cuenta Regular";
	}
}
