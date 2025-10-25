
package gt.edu.umg.proyecto.sistema.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 *
 * @author Usuario
 */
@Entity
@Table(name = "notificaciones")
public class Notificacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNotificacion;

    @Column(nullable = false, length = 1000)
    private String mensaje;

    @Column(nullable = false)
    private LocalDateTime fechaEnvio = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario destinatario;

    public Notificacion() {}

    // getters y setters
    public Long getIdNotificacion() {
        return idNotificacion; }
    public void setIdNotificacion(Long idNotificacion) {
        this.idNotificacion = idNotificacion; }

    public String getMensaje() {
        return mensaje; }
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje; }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio; }
    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio; }

    public Usuario getDestinatario() {
        return destinatario; }
    public void setDestinatario(Usuario destinatario) {
        this.destinatario = destinatario; }
}