package gt.edu.umg.proyecto.sistema.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 *
 * @author Usuario
 */
@Entity
@Table(name = "clientes")
public class Cliente extends Usuario {
    
 @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String correo;

    private String telefono;

    public Cliente() {
        super(); 
    
    }

    // getters y setters
    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) { 
        this.nombre = nombre; }

    public String getCorreo() { 
        return correo; }
    public void setCorreo(String correo) { 
        this.correo = correo; }

    public String getTelefono() {
        return telefono; }
    public void setTelefono(String telefono) {
        this.telefono = telefono; }
}  
    
    
    
