package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.observer.GestorNotificaciones;
import gt.edu.umg.proyecto.sistema.bienestar.repository.UsuarioRepository;
import gt.edu.umg.proyecto.sistema.entity.Usuario;
import gt.edu.umg.proyecto.sistema.bienestar.Exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
@Transactional 
public class UsuarioService {
private final UsuarioRepository usuarioRepository;
private final AuditoriaService auditoriaService;
private final GestorNotificaciones gestorNotificaciones;
private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
     AuditoriaService auditoriaService,
     GestorNotificaciones gestorNotificaciones,
     PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.auditoriaService = auditoriaService;
        this.gestorNotificaciones = gestorNotificaciones;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario crearUsuario(Usuario usuario) {
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            throw new IllegalArgumentException("Nombre de usuario ya existe");
        }
        // Asegúrate de hashear la contraseña antes de persistir
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        Usuario guardado = usuarioRepository.save(usuario);
        auditoriaService.registrar("Usuario", "CREAR", usuario.getUsername());
        gestorNotificaciones.notificar("Usuario creado: " + usuario.getUsername());
        return guardado;
    }

    public Usuario obtenerUsuario(Long id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public void eliminarUsuario(Long id, String realizadoPor) {
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
        auditoriaService.registrar("Usuario", "ELIMINAR", realizadoPor);
        gestorNotificaciones.notificar("Usuario eliminado id=" + id);
    }
    
}
