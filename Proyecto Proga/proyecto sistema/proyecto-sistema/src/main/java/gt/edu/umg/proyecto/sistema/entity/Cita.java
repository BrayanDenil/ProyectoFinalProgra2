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
@Table(name = "citas")
public class Cita {
    
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "servicio_id", nullable = false)
    private Servicio servicio;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private double costo;

    @Column(nullable = false)
    private boolean confirmada = false;

    public Cita() {}

    // getters y setters
    public Long getIdCita() { 
        return idCita; }
    public void setIdCita(Long idCita) {
        this.idCita = idCita; }

    public Cliente getCliente() {
        return cliente; }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente; }

    public Servicio getServicio() {
        return servicio; }
    public void setServicio(Servicio servicio) {
        this.servicio = servicio; }

    public LocalDateTime getFecha() { 
        return fecha; }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha; }

    public double getCosto() { 
        return costo; }
    public void setCosto(double costo) {
        this.costo = costo; }

    public boolean isConfirmada() {
        return confirmada; }
    public void setConfirmada(boolean confirmada) {
        this.confirmada = confirmada; }
}   
    
    
    

