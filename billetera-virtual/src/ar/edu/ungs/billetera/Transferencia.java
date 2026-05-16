package ar.edu.ungs.billetera;

import java.time.LocalDate;

public class Transferencia extends Actividad {
	
	protected Cuenta cuentaDestino;
	

//    public Transferencia(Cuenta cuentaOrigen, Usuario usuarioAsociado, double monto, LocalDate fecha, Cuenta cuentaDestino) {
//        super(cuentaOrigen, usuarioAsociado, monto, fecha);
//        this.cuentaDestino = cuentaDestino;
//    }
    
    public Transferencia(Cuenta cuentaOrigen, double monto, LocalDate fecha, Cuenta cuentaDestino) {
    		super(cuentaOrigen, monto, fecha);
        this.cuentaDestino = cuentaDestino;
    }
}