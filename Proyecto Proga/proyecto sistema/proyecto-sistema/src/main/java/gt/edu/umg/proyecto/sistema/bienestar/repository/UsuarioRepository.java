package gt.edu.umg.proyecto.sistema.bienestar.repository;

import gt.edu.umg.proyecto.sistema.entity.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Usuario
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
  
    Optional<Usuario> findByUsername(String username);
    boolean existsByUsername(String username);
    
}
