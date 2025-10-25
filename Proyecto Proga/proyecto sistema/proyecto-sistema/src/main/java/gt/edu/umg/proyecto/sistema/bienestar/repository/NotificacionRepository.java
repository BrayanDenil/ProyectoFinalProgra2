package gt.edu.umg.proyecto.sistema.bienestar.repository;

import gt.edu.umg.proyecto.sistema.entity.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Usuario
 */
@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion,Long> {
   
    
}
