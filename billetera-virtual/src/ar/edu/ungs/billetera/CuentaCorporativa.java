package ar.edu.ungs.billetera;

public class CuentaCorporativa extends Cuenta{
	String cuitEmpresa;
	
	public CuentaCorporativa (String alias, String cuitEmpresa) {
		super(alias);
		this.cuitEmpresa = cuitEmpresa;
	}
	
	@Override
	public String getTipo() {
		
		return "Cuenta Corpotativa";
	}

}
