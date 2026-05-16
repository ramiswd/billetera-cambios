package ar.edu.ungs.billetera;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class Billetera implements IBilletera {
	//dni, Usuario
	HashMap<String, Usuario> usuarios;
	//cvu, Cuenta
	HashMap<String, Cuenta> cuentas;
//	ArrayList<Actividad> historialGlobal;
//	ArrayList<Cuenta> top10cuentas;
	//cuit,Empresa
	HashMap<String,Empresa>empresas;
	
	public Billetera() {
		this.usuarios = new HashMap<String,Usuario>();
		this.cuentas = new HashMap<String,Cuenta>();
		this.empresas=new HashMap<String,Empresa>();
//	    this.historialGlobal = new ArrayList<Actividad>();
//	    this.top10cuentas = new ArrayList<Cuenta>();
	}

	@Override
	public void registrarEmpresa(String cuit, String nombreFantasia, String telefono, String email,
			String nombreContacto) {
		
		try {
		if(empresas.containsKey(cuit)) {
			throw new RuntimeException ("Cuit de empresa ya registrado");
		}
		
		Empresa nueva = new Empresa(cuit, nombreFantasia, telefono, email, nombreContacto);
		empresas.put(cuit, nueva);
		} catch (RuntimeException e){
			System.out.println("Error: " + e.getMessage());
		}
	}
	
	//metodo aux para validar Strings
	private boolean validar(String string) {
		return (string == null || string.isEmpty());
	}

	@Override
	public void agregarPersonaAutorizada(String cuitEmpresa, String dniAutorizado) {
		Empresa empresa = empresas.get(cuitEmpresa);
		
		try {
			if(validar(cuitEmpresa) ||
					validar(dniAutorizado))
			{
			throw new RuntimeException("Datos invalidos");}
			
			if(empresa==null) {
			throw new RuntimeException("Empresa no registrada");
		}
		empresa.agregarAutorizado(dniAutorizado);
		} catch (RuntimeException e) {
	        System.out.println("Error: " + e.getMessage());
		}
	}

	@Override
	public void registrarUsuario(String dni, String nombre, String telefono, String email) {
		
		try {
		usuarios.put(dni, new Usuario(dni, nombre, telefono, email));
		System.out.println(usuarios.get(dni));
		} catch (RuntimeException e) {
	        System.out.println("Error: " + e.getMessage());
		}
	}

	@Override
	public String crearCuentaRegular(String dniUsuario, String alias) {
	    try {
	    		Usuario cliente = validarUsuario(dniUsuario);
	        if (cliente.existeAlias(alias)) {
	            throw new RuntimeException("Alias " + alias + " ya registrado.");
	        }
	        
	        //devuelve una Cuenta
	        Cuenta nueva = cliente.crearCuenta(alias);
	        cuentas.put(nueva.getCvu(), nueva);

	        return nueva.getCvu();

	    } catch (RuntimeException e) {
	        System.out.println("Imposible crear cuenta. " + e.getMessage());
	        return null;
	    }
	}

	@Override
	public String crearCuentaPremium(String dniUsuario, String alias, double depositoInicial) {
	    try {
	    		Usuario cliente = validarUsuario(dniUsuario);
	        if (cliente.existeAlias(alias)) {
	            throw new RuntimeException("Alias " + alias + " ya registrado.");
	        }
	        
	        //devuelve una Cuenta
	        Cuenta nueva = cliente.crearCuenta(alias, depositoInicial);
	        cuentas.put(nueva.getCvu(), nueva);
	
	        return nueva.getCvu();
	
	    } catch (RuntimeException e) {
	        System.out.println("Imposible crear cuenta. " + e.getMessage());
	        return null;
	    }
	}

	@Override
	public String crearCuentaCorporativa(String dniUsuario, String alias, String cuitEmpresa) {
	    try {
    		Usuario cliente = validarUsuario(dniUsuario);
        if (cliente.existeAlias(alias)) {
            throw new RuntimeException("Alias " + alias + " ya registrado.");
        }
        
        //devuelve una Cuenta
        Cuenta nueva = cliente.crearCuenta(alias, cuitEmpresa);
        cuentas.put(nueva.getCvu(), nueva);

        return nueva.getCvu();

    } catch (RuntimeException e) {
        System.out.println("Imposible crear cuenta. " + e.getMessage());
        return null;
    }
}
	//metodo agregado
	private Usuario validarUsuario(String dniUsuario) {
	    Usuario cliente = usuarios.get(dniUsuario);
	    if (cliente == null) {
	        throw new RuntimeException("Usuario con DNI " + dniUsuario + " no existe.");
	    }
	    return cliente;
	}
	
	@Override
	public List<String> obtenerCuentas(String dniUsuario) {
		try {
    		Usuario u = validarUsuario(dniUsuario);

		List<String> cvus = new ArrayList<>();
		
		for (Cuenta c : u.getCuentas()) {
			StringBuilder sb = new StringBuilder();
	        	sb.append(c.getTipo());
	        	sb.append(": ");
	        	sb.append(c.getAlias());
            		sb.append(" (");
            		sb.append(c.getCvu());
            		sb.append(")");
            		cvus.add(sb.toString());
		}

            	 return cvus;
	    
		} catch (RuntimeException e) {
	        System.out.println("Error al obtener cuentas: " + e.getMessage());
	        return new ArrayList<>();
		}
	}
	
	public double obtenerSaldoDisponible(String cvu) {
	    if (!cuentas.containsKey(cvu)) {
	        System.out.println("Error: el CVU " + cvu + " no está registrado.");
	        
	        //devolvemos saldo negativo para demostrar cuenta inexistente
	        return -1.0;
	    }
	    return cuentas.get(cvu).getSaldoDisponible();
	}

	@Override
	public void realizarTransferencia(String cvuOrigen, String cvuDestino, double monto) {
		try {
	        if (!cuentas.containsKey(cvuOrigen))
	            throw new RuntimeException("Cuenta origen no registrada");
	        if (!cuentas.containsKey(cvuDestino))
	            throw new RuntimeException("Cuenta destino no registrada");
	        if (cvuOrigen.equals(cvuDestino))
	            throw new RuntimeException("Las cuentas origen y destino deben ser distintas");
	        if (monto <= 0)
	            throw new RuntimeException("Monto inválido");

	        Cuenta cuentaOrigen  = cuentas.get(cvuOrigen);
	        Cuenta cuentaDestino = cuentas.get(cvuDestino);

	        cuentaOrigen.extraer(monto);
	        cuentaDestino.acreditar(monto);

	        //Usuario usuario = buscarUsuarioPorCvu(cvuOrigen);
	        //Transferencia t = new Transferencia(cuentaOrigen, usuario, monto, Utilitarios.hoy(), cuentaDestino);
	        Transferencia t = new Transferencia(cuentaOrigen, monto, Utilitarios.hoy(), cuentaDestino);
	        cuentaOrigen.agregarActividad(t);

	    } catch (RuntimeException e) {
	        System.out.println("Error al realizar transferencia: " + e.getMessage());
	    }
	}
	//metodo aux(recorro usuarios para encontrar el cvu)
//	private Usuario buscarUsuarioPorCvu(String cvu) {
//	    Iterator<Usuario> itUsuarios = usuarios.values().iterator();
//	    while (itUsuarios.hasNext()) {
//	        Usuario u = itUsuarios.next();
//	        for (Cuenta c : u.getCuentas()) {
//	            if (c.getCvu().equals(cvu)) {
//	                return u;
//	            }
//	        }
//	    }
//	    return null;
//	}

	@Override
	public int realizarInversionRentaFija(String dni, String cvu, double monto, int plazoDias) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int realizarInversionDivisa(String dni, String cvu, double monto, int plazoDias, String divisa,
			double tasa) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int realizarInversionLiquidez(String dni, String cvu, double monto, int plazoDias) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void precancelarInversion(String dni, String cvu, int idInversion) {
		// TODO Auto-generated method stub

	}

	@Override
	public String consultarCvu(String alias) {
	    //Iterator para el HashMap
		Iterator<Usuario> itUsuarios = usuarios.values().iterator();
	    while (itUsuarios.hasNext()) {
	        Usuario u = itUsuarios.next();
	        
	        //cuentas es un ArrayList
	        for (Cuenta c : u.getCuentas()) {
	            if (c.getAlias().equals(alias)) {
	                return c.getCvu();
	            }
	        }
	    }
	    System.out.println("No existe ninguna cuenta con alias: " + alias);
	    return null;
	}

	@Override
	public List<String> consultarHistorialGlobal() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<String> consultarHistorialCuenta(String cvu) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<String> consultarHistorialUsuario(String dniUsuario) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double obtenerTotalInvertido(String dniUsuario) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<String> cuentasConMayorVolumen(int cantidadTop) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
