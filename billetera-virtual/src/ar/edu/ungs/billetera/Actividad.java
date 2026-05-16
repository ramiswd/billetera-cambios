package ar.edu.ungs.billetera;

import java.time.LocalDate;
import java.util.ArrayList;

public class Actividad {
	private Cuenta cuentaOrigen;
	//private Usuario usuarioAsociado;
	private double monto;
	private LocalDate fecha;
	
	//public Actividad(Cuenta cuentaOrigen, Usuario usuarioAsociado, double monto, LocalDate fecha) {
	public Actividad(Cuenta cuentaOrigen, double monto, LocalDate fecha) {
		// TODO Auto-generated constructor stub
        if (cuentaOrigen == null ||
        		//usuarioAsociado == null ||
        		monto < 0 ||
        		fecha == null) {
                throw new RuntimeException("Datos inválidos para crear Usuario");
            }
        
        this.cuentaOrigen = cuentaOrigen;
		//this.usuarioAsociado = usuarioAsociado;
		this.monto = monto;
		this.fecha = fecha;
	}

}
