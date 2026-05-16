package ar.edu.ungs.billetera;

import java.util.ArrayList;

public class Usuario {

	private String dni;
	private String nombre;
	private String telefono;
	private String email;
	private ArrayList<Cuenta> cuentas;
	
	public Usuario(String dni, String nombre, String telefono, String email) {
        if (dni == null || dni.isEmpty() ||
        		nombre == null || nombre.isEmpty() ||
            telefono == null || telefono.isEmpty() ||
            email == null || email.isEmpty()) {
                throw new RuntimeException("Datos inválidos para crear Usuario");
            }
        
        this.dni = dni;
		this.nombre = nombre;
		this.telefono = telefono;
		this.email = email;
		this.cuentas = new ArrayList<Cuenta>();
	}

	public Cuenta crearCuenta(String alias) {
		Cuenta c = new CuentaRegular(alias);
		cuentas.add(c);
		return c;
	}
	
	public Cuenta crearCuenta(String alias, double depositoInicial) {
		Cuenta c = new CuentaPremium(alias, depositoInicial);
		cuentas.add(c);
		return c;
	}
	
	public Cuenta crearCuenta(String alias, String cuitEmpresa) {
		Cuenta c = new CuentaCorporativa(alias, cuitEmpresa);
		cuentas.add(c);
		return c;
	}
	
	public ArrayList<Cuenta> getCuentas() {
		return this.cuentas;
	}

	public boolean existeAlias(String alias) {
	    for (Cuenta c : cuentas) {
	        if (c.getAlias().equals(alias)) return true;
	    }
	    return false;
	}
	
	@Override
	public String toString() {
	    return "Usuario: [dni=" + dni + ", nombre=" + nombre + ", telefono=" + telefono + ", email=" + email + "]";
	}
}
