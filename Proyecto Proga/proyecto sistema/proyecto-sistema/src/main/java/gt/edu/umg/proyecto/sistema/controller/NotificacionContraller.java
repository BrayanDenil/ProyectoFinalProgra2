package gt.edu.umg.proyecto.sistema.controller;

import gt.edu.umg.proyecto.sistema.bienestar.service.NotificacionService;
import gt.edu.umg.proyecto.sistema.entity.Notificacion;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Usuario
 */
@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionContraller {
   private final NotificacionService servicio;

     public NotificacionContraller(NotificacionService servicio) { this.servicio = servicio; }

    @PostMapping
    public Notificacion crear(@RequestBody Notificacion n) { return servicio.crear(n); }

    @GetMapping
    public List<Notificacion> listar() { return servicio.listar(); } 
    
    
    
}
