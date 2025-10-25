package gt.edu.umg.proyecto.sistema.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author Usuario
 */
@Entity
@Table(name = "servicios")
public class Servicio {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idServicio;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @Column(nullable = false)
    private double precio;

    public Servicio() {
    
    
    }

    // getters y setters
    public Long getIdServicio() {
        return idServicio; }
    public void setIdServicio(Long idServicio) { 
        this.idServicio = idServicio; }

    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) {
        this.nombre = nombre; }

    public String getDescripcion() { 
        return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion; }

    public double getPrecio() { 
        return precio; }
    public void setPrecio(double precio) { 
        this.precio = precio; }
    
    
    
    
}
