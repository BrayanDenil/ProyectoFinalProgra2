package gt.edu.umg.proyecto.sistema.controller;

import gt.edu.umg.proyecto.sistema.bienestar.service.UsuarioService;
import gt.edu.umg.proyecto.sistema.entity.Usuario;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Usuario
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
 private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) { this.usuarioService = usuarioService; }

    @PostMapping
    public Usuario crear(@RequestBody Usuario u) { return usuarioService.crearUsuario(u); }

    @GetMapping("/{id}")
    public Usuario obtener(@PathVariable Long id) { return usuarioService.obtenerUsuario(id); }

    @GetMapping
    public List<Usuario> listar() { return usuarioService.listarUsuarios(); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id, @RequestHeader(value = "X-USER", required = false) String realizadoPor) {
        usuarioService.eliminarUsuario(id, realizadoPor != null ? realizadoPor : "ADMIN");
    }
    
    
    
    
    
}
