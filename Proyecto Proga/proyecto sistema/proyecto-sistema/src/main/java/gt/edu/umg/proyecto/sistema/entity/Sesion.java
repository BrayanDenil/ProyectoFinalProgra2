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
@Table(name = "sesiones")
public class Sesion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSesion;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private LocalDateTime inicio;
    private LocalDateTime fin;

    @Column(length = 500)
    private String token; // JWT

    public Sesion() {}

    // getters y setters
    public Long getIdSesion() { 
        return idSesion; }
    public void setIdSesion(Long idSesion) {
        this.idSesion = idSesion; }

    public Usuario getUsuario() {
        return usuario; }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario; }

    public LocalDateTime getInicio() {
        return inicio; }
    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio; }

    public LocalDateTime getFin() {
        return fin; }
    public void setFin(LocalDateTime fin) {
        this.fin = fin; }

    public String getToken() { 
        return token; }
    public void setToken(String token) {
        this.token = token; }
}