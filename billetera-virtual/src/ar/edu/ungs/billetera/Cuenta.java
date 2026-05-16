package ar.edu.ungs.billetera;

import java.util.ArrayList;
import java.util.HashMap;

public class Cuenta {
	
	protected String alias;
	protected String cvu;
	protected ArrayList<Actividad> actividades;
	protected double saldoDisponible = 0;
	
	public Cuenta(String alias) {
		this.alias = alias;
		this.cvu = Utilitarios.generarSiguienteCvu();
		this.actividades = new ArrayList<>();
		this.saldoDisponible = saldoDisponible;
	}
	
	public String getAlias() {
		return this.alias;
	}
	
	public String getCvu() {
		return this.cvu;
	}
	
	public double getSaldoDisponible() {
		return this.saldoDisponible;
	}
	
	public void acreditar(double deposito) {
		saldoDisponible += deposito;
	}
	
	public void extraer(double monto) {

	    if(monto > saldoDisponible) {
	        throw new RuntimeException("Saldo insuficiente");
	    }
	    saldoDisponible -= monto;
	}
	
	public void agregarActividad(Actividad actividad) {
		this.actividades.add(actividad);
	}
	
	public String getTipo() {
		return "Clase";
	}
	
//	public void depositar(double monto) {
//	    if (monto < 0) throw new RuntimeException ("No se puede depositar un valor negativo");
//	    
//	    	saldoDisponible += monto;
//	}
		

}
