package gt.edu.umg.proyecto.sistema.controller;

import gt.edu.umg.proyecto.sistema.bienestar.service.CitaService;
import gt.edu.umg.proyecto.sistema.entity.Cita;
import java.util.List;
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
  @RequestMapping("/api/citas")
  
public class CitaController {
 private final CitaService citaService;
    public CitaController(CitaService citaService) { this.citaService = citaService; }

    @PostMapping
    public Cita crear(@RequestBody Cita c) { return citaService.crearCita(c); }

    @GetMapping("/{id}")
    public Cita obtener(@PathVariable Long id) { return citaService.obtenerCita(id); }

    @GetMapping
    public List<Cita> listar() { return citaService.listarCitas(); }

    @GetMapping("/por-cliente/{clienteId}")
    public List<Cita> porCliente(@PathVariable Long clienteId) { return citaService.obtenerCitasPorCliente(clienteId); }

    @PostMapping("/confirmar/{id}")
    public Cita confirmar(@PathVariable Long id, @RequestHeader(value = "X-USER", required = false) String usuario) {
        return citaService.confirmarCita(id, usuario != null ? usuario : "ADMIN");
    }
}
