package gt.edu.umg.proyecto.sistema.controller;

import gt.edu.umg.proyecto.sistema.bienestar.service.ServicioService;
import gt.edu.umg.proyecto.sistema.entity.Servicio;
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
@RequestMapping("/api/servicios")
public class ServicioController {
   private final ServicioService servicioService;
    public ServicioController(ServicioService servicioService) { this.servicioService = servicioService; }

    @PostMapping
    public Servicio crear(@RequestBody Servicio s, @RequestHeader(value = "X-USER", required = false) String usuario) {
        return servicioService.crearServicio(s, usuario != null ? usuario : "SYSTEM");
    }

    @GetMapping("/{id}")
    public Servicio obtener(@PathVariable Long id) { return servicioService.obtenerServicio(id); }

    @GetMapping
    public List<Servicio> listar() { return servicioService.listarServicios(); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id, @RequestHeader(value = "X-USER", required = false) String usuario) {
        servicioService.eliminarServicio(id, usuario != null ? usuario : "ADMIN");
    } 
    
    
    
}
