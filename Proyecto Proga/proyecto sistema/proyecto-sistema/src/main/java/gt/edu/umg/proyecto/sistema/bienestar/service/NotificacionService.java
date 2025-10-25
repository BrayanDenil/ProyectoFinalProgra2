package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.observer.GestorNotificaciones;
import gt.edu.umg.proyecto.sistema.bienestar.repository.NotificacionRepository;
import gt.edu.umg.proyecto.sistema.entity.Notificacion;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
@Transactional
public class NotificacionService {
    private final NotificacionRepository repo;
    private final AuditoriaService auditoriaService;
    private final GestorNotificaciones gestorNotificaciones;

    public NotificacionService(NotificacionRepository repo, AuditoriaService audit, GestorNotificaciones gestor) {
        this.repo = repo;
        this.auditoriaService = audit;
        this.gestorNotificaciones = gestor;
    }

    public Notificacion crear(Notificacion n) {
        Notificacion guardada = repo.save(n);
        auditoriaService.registrar("Notificacion", "CREAR", n.getDestinatario() != null ? n.getDestinatario().getUsername() : "SYSTEM");
        gestorNotificaciones.notificar(n.getMensaje());
        return guardada;
    }

    public List<Notificacion> listar() { return repo.findAll(); }

    public void eliminar(Long id, String usuario) {
        repo.deleteById(id);
        auditoriaService.registrar("Notificacion", "ELIMINAR", usuario);
    }
    
}
