package gt.edu.umg.proyecto.sistema.bienestar.audit;

import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
public class AuditoriaService {
    
   private final AuditoriaRepository auditoriaRepository;

    public AuditoriaService(AuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    @Transactional
    public void registrar(String entidad, String operacion, String usuario) {
        Auditoria a = new Auditoria(entidad, operacion, usuario, LocalDateTime.now());
        auditoriaRepository.save(a);
    }
}
    

