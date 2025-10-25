package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.repository.SesionRepository;
import gt.edu.umg.proyecto.sistema.entity.Sesion;
import gt.edu.umg.proyecto.sistema.entity.Usuario;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
@Transactional
public class SesionService {
  private final SesionRepository sesionRepository;
    private final AuditoriaService auditoriaService;

    public SesionService(SesionRepository sesionRepository, AuditoriaService auditoriaService) {
        this.sesionRepository = sesionRepository;
        this.auditoriaService = auditoriaService;
    }

    public Sesion crearSesion(Usuario usuario, String token) {
        Sesion s = new Sesion();
        s.setUsuario(usuario);
        s.setInicio(LocalDateTime.now());
        s.setToken(token);
        Sesion guardada = sesionRepository.save(s);
        auditoriaService.registrar("Sesion", "INICIAR", usuario.getUsername());
        return guardada;
    }

    public void cerrarSesion(String token) {
        Optional<Sesion> os = sesionRepository.findByToken(token);
        if (os.isPresent()) {
            Sesion s = os.get();
            s.setFin(LocalDateTime.now());
            sesionRepository.save(s);
            auditoriaService.registrar("Sesion", "CERRAR", s.getUsuario().getUsername());
        }
    } 
    
    
    
}
