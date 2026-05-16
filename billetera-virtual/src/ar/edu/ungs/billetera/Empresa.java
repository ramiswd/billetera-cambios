package ar.edu.ungs.billetera;
import java.util.HashSet;
import java.util.Set;
//clase empresa
public class Empresa {
	
	private String cuit;
    private String nombreFantasia;
    private String telefono;
    private String email;
    private String nombreContacto;
    //set se encarga de que no existan repetidos
    private Set<String>autorizados;

    public Empresa(String cuit, String nombreFantasia,String telefono, String email,String nombreContacto) {
    		
        if (cuit == null || cuit.isEmpty() ||
        		nombreFantasia == null || nombreFantasia.isEmpty() ||
            telefono == null || telefono.isEmpty() ||
            email == null || email.isEmpty() ||
            nombreContacto == null || nombreContacto.isEmpty()) {
                throw new RuntimeException("Datos inválidos para crear Empresa");
            }
        
        this.cuit = cuit;
        this.nombreFantasia = nombreFantasia;
        this.telefono = telefono;
        this.email = email;
        this.nombreContacto = nombreContacto;
        this.autorizados = new HashSet<>();
    }

    public String getCuit() {
        return cuit;
    }
    
    public void agregarAutorizado(String dni) {

        if(autorizados.contains(dni)) {
            throw new RuntimeException("Persona ya autorizada");
        }
        autorizados.add(dni);
    }
}