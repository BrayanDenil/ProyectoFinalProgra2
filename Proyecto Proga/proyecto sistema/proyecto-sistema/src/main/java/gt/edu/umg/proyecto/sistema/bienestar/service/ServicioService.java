package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.observer.GestorNotificaciones;
import gt.edu.umg.proyecto.sistema.bienestar.repository.ServicioRepository;
import gt.edu.umg.proyecto.sistema.entity.Servicio;
import gt.edu.umg.proyecto.sistema.bienestar.Exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
@Transactional
public class ServicioService {
    private final ServicioRepository servicioRepository;
    private final AuditoriaService auditoriaService;
    private final GestorNotificaciones gestorNotificaciones;

    public ServicioService(ServicioRepository repo, AuditoriaService audit, GestorNotificaciones notif) {
        this.servicioRepository = repo;
        this.auditoriaService = audit;
        this.gestorNotificaciones = notif;
    }

    public Servicio crearServicio(Servicio s, String usuario) {
        Servicio guardado = servicioRepository.save(s);
        auditoriaService.registrar("Servicio", "CREAR", usuario);
        gestorNotificaciones.notificar("Servicio creado: " + s.getNombre());
        return guardado;
    }

    public Servicio obtenerServicio(Long id) {
        return servicioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));
    }

    public List<Servicio> listarServicios() { return servicioRepository.findAll(); }

    public void eliminarServicio(Long id, String usuario) {
        if (!servicioRepository.existsById(id)) throw new ResourceNotFoundException("Servicio no encontrado");
        servicioRepository.deleteById(id);
        auditoriaService.registrar("Servicio", "ELIMINAR", usuario);
        gestorNotificaciones.notificar("Servicio eliminado id=" + id);
    }
}
