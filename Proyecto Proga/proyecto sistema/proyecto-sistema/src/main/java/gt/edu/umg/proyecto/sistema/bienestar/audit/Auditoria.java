package gt.edu.umg.proyecto.sistema.bienestar.audit;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 *
 * @author Usuario
 */
@Entity
@Table(name = "auditorias")
public class Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entidad;
    private String operacion;
    private String usuario;
    private LocalDateTime fecha;

    public Auditoria() {}

    public Auditoria(String entidad, String operacion, String usuario, LocalDateTime fecha) {
        this.entidad = entidad;
        this.operacion = operacion;
        this.usuario = usuario;
        this.fecha = fecha;
    }

    // getters y setters
    public Long getId() {
        return id; }
    public String getEntidad() {
        return entidad; }
    public void setEntidad(String entidad) {
        this.entidad = entidad; }
    public String getOperacion() { 
        return operacion; }
    public void setOperacion(String operacion) { 
        this.operacion = operacion; }
    public String getUsuario() { 
        return usuario; }
    public void setUsuario(String usuario) { 
        this.usuario = usuario; }
    public java.time.LocalDateTime getFecha() { 
        return fecha; }
    public void setFecha(java.time.LocalDateTime fecha) { 
        this.fecha = fecha; }
}  

