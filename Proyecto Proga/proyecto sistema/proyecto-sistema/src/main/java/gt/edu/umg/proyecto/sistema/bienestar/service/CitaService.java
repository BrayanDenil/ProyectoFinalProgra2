package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.observer.GestorNotificaciones;
import gt.edu.umg.proyecto.sistema.bienestar.repository.CitaRepository;
import gt.edu.umg.proyecto.sistema.entity.Cita;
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
public class CitaService {
     private final CitaRepository citaRepository;
    private final AuditoriaService auditoriaService;
    private final GestorNotificaciones gestorNotificaciones;

    public CitaService(CitaRepository repo, AuditoriaService audit, GestorNotificaciones notif) {
        this.citaRepository = repo;
        this.auditoriaService = audit;
        this.gestorNotificaciones = notif;
    }

    public Cita crearCita(Cita cita) {
        cita.setConfirmada(false);
        Cita guardada = citaRepository.save(cita);
        auditoriaService.registrar("Cita", "CREAR", cita.getCliente().getUsername());
        gestorNotificaciones.notificar("Cita creada para cliente: " + cita.getCliente().getUsername());
        return guardada;
    }

    public Cita obtenerCita(Long id) {
        return citaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
    }

    public List<Cita> listarCitas() { return citaRepository.findAll(); }

    public List<Cita> obtenerCitasPorCliente(Long clienteId) {
        return citaRepository.findByClienteId(clienteId);
    }

    public List<Cita> obtenerCitasPorRango(LocalDateTime inicio, LocalDateTime fin) {
        return citaRepository.findByFechaBetween(inicio, fin);
    }

    public Cita confirmarCita(Long id, String usuario) {
        Cita c = obtenerCita(id);
        c.setConfirmada(true);
        Cita actualizada = citaRepository.save(c);
        auditoriaService.registrar("Cita", "CONFIRMAR", usuario);
        gestorNotificaciones.notificar("Cita confirmada id=" + id);
        return actualizada;
    }

    public void eliminarCita(Long id, String usuario) {
        if (!citaRepository.existsById(id)) throw new ResourceNotFoundException("Cita no encontrada");
        citaRepository.deleteById(id);
        auditoriaService.registrar("Cita", "ELIMINAR", usuario);
        gestorNotificaciones.notificar("Cita eliminada id=" + id);
    } 
    
    
    
}
