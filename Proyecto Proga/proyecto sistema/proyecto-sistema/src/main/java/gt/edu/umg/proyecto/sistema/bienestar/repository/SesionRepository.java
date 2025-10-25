package gt.edu.umg.proyecto.sistema.bienestar.repository;

import gt.edu.umg.proyecto.sistema.entity.Sesion;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Usuario
 */
@Repository
public interface SesionRepository extends JpaRepository <Sesion, Long> {
    Optional<Sesion> findByToken(String token);
    
}
