package gt.edu.umg.proyecto.sistema.bienestar.audit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Usuario
 */
@Repository
public interface AuditoriaRepository extends JpaRepository <Auditoria, Long> {
    
    
    
}
