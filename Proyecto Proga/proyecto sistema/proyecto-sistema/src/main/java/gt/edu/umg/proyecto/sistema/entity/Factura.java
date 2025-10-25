package gt.edu.umg.proyecto.sistema.entity;

import gt.edu.umg.proyecto.sistema.bienestar.estados.EstadoFactura;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 *
 * @author Usuario
 */

@Entity
@Table(name = "facturas")
public class Factura {
        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFactura;

    @OneToOne
    @JoinColumn(name = "cita_id", nullable = false)
    @NotNull(message = "La cita es obligatoria")
    private Cita cita;

    @Column(nullable = false)
    @NotNull(message = "La fecha de emisión es obligatoria")
    private LocalDateTime fechaEmision;

    @Column(nullable = false)
    @Min(value = 0)
    private double monto;

    @Column(nullable = false)
    @Min(value = 0)
    private double impuesto;

    @Column(nullable = false)
    @Min(value = 0)
    private double total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoFactura estado = EstadoFactura.PENDIENTE;

    public Factura() {}

    public Factura(Cita cita, double monto, double impuesto) {
        this.cita = cita;
        this.monto = monto;
        this.impuesto = impuesto;
        this.generarFactura();
    }

    // getters y setters
    public Long getIdFactura() { 
        return idFactura; }
    public void setIdFactura(Long idFactura) {
        this.idFactura = idFactura; }

    public Cita getCita() {
        return cita; }
    public void setCita(Cita cita) {
        this.cita = cita; }

    public LocalDateTime getFechaEmision() {
        return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { 
        this.fechaEmision = fechaEmision; }

    public double getMonto() { 
        return monto; }
    public void setMonto(double monto) {
        this.monto = monto; this.total = calcularTotal(); }

    public double getImpuesto() {
        return impuesto; }
    public void setImpuesto(double impuesto) { 
        this.impuesto = impuesto; this.total = calcularTotal(); }

    public double getTotal() { 
        return total; }
    public void setTotal(double total) {
        this.total = total; }

    public EstadoFactura getEstado() { 
        return estado; }
    public void setEstado(EstadoFactura estado) {
        this.estado = estado; }

    public double calcularTotal() { 
        return this.monto + this.impuesto; }

    public void generarFactura() {
        this.fechaEmision = LocalDateTime.now();
        this.total = calcularTotal();
    }

    @Override
    public String toString() {
        return "Factura{" +
                "idFactura=" + idFactura +
                ", cita=" + (cita != null ? cita.getIdCita() : null) +
                ", fechaEmision=" + fechaEmision +
                ", monto=" + monto +
                ", impuesto=" + impuesto +
                ", total=" + total +
                ", estado=" + estado +
                '}';
    }
}
    
    
