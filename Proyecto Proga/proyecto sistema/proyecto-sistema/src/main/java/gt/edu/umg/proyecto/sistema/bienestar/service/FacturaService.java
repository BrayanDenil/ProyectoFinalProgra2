package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.observer.GestorNotificaciones;
import gt.edu.umg.proyecto.sistema.bienestar.repository.FacturaRepository;
import gt.edu.umg.proyecto.sistema.bienestar.strategy.CalculoTotalStrategy;
import gt.edu.umg.proyecto.sistema.bienestar.validation.FacturaValidator;
import gt.edu.umg.proyecto.sistema.entity.Cita;
import gt.edu.umg.proyecto.sistema.entity.Factura;
import gt.edu.umg.proyecto.sistema.bienestar.Exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
@Transactional
public class FacturaService {
    private final FacturaRepository facturaRepository;
    private final FacturaValidator facturaValidator;
    private final CalculoTotalStrategy calculoTotalStrategy;
    private final GestorNotificaciones gestorNotificaciones;
    private final AuditoriaService auditoriaService;

    public FacturaService(FacturaRepository facturaRepository,
                          FacturaValidator facturaValidator,
                          CalculoTotalStrategy calculoTotalStrategy,
                          GestorNotificaciones gestorNotificaciones,
                          AuditoriaService auditoriaService) {
        this.facturaRepository = facturaRepository;
        this.facturaValidator = facturaValidator;
        this.calculoTotalStrategy = calculoTotalStrategy;
        this.gestorNotificaciones = gestorNotificaciones;
        this.auditoriaService = auditoriaService;
    }

    public Factura generarFactura(Cita cita, double monto, double impuesto, String usuario) {
        Factura factura = new Factura(cita, monto, impuesto);
        facturaValidator.validarParaCrear(factura);

        if (facturaRepository.existsByCita_IdCita(cita.getIdCita())) {
            throw new IllegalArgumentException("Ya existe una factura para esta cita");
        }

        factura.setTotal(calculoTotalStrategy.calcular(factura));
        factura.setFechaEmision(LocalDateTime.now());

        Factura guardada = facturaRepository.save(factura);
        auditoriaService.registrar("Factura", "CREAR", usuario);
        gestorNotificaciones.notificar("Factura creada id=" + guardada.getIdFactura());
        return guardada;
    }

    public Factura obtenerFactura(Long idFactura) {
        return facturaRepository.findById(idFactura)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con ID: " + idFactura));
    }

    public List<Factura> listarFacturas() { 
    return facturaRepository.findAll(); 
}

    public List<Factura> obtenerFacturasPorCita(Long citaId) {
        return facturaRepository.findByCitaIdCita(citaId);
    }

  public List<Factura> obtenerFacturasPorCliente(Long clienteId) {
    return facturaRepository.findFacturasPorCliente(clienteId);
}

    public List<Factura> obtenerFacturasPorFecha(LocalDateTime inicio, LocalDateTime fin) {
        return facturaRepository.findByFechaEmisionBetween(inicio, fin);
    }

    public Factura actualizarFactura(Long idFactura, double monto, double impuesto) {
        Factura factura = obtenerFactura(idFactura);
        factura.setMonto(monto);
        factura.setImpuesto(impuesto);
        factura.setTotal(calculoTotalStrategy.calcular(factura));
        facturaValidator.validarParaActualizar(factura);

        Factura actualizada = facturaRepository.save(factura);
        auditoriaService.registrar("Factura", "ACTUALIZAR", "SYSTEM");
        return actualizada;
    }

    public void eliminarFactura(Long idFactura) {
        if (!facturaRepository.existsById(idFactura)) {
            throw new ResourceNotFoundException("Factura no encontrada con ID: " + idFactura);
        }
        facturaRepository.deleteById(idFactura);
        auditoriaService.registrar("Factura", "ELIMINAR", "SYSTEM");
    }
    
    
}
