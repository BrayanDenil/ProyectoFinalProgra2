package gt.edu.umg.proyecto.sistema.controller;

import gt.edu.umg.proyecto.sistema.bienestar.service.ClienteService;
import gt.edu.umg.proyecto.sistema.entity.Cliente;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Usuario
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteService clienteService;
    public ClienteController(ClienteService clienteService) { this.clienteService = clienteService; }

    @PostMapping
    public Cliente crear(@RequestBody Cliente c) { return clienteService.crearCliente(c); }

    @GetMapping("/{id}")
    public Cliente obtener(@PathVariable Long id) { return clienteService.obtenerCliente(id); }

    @GetMapping
    public List<Cliente> listar() { return clienteService.listarClientes(); }

    @PutMapping
    public Cliente actualizar(@RequestBody Cliente c) { return clienteService.actualizarCliente(c); }
}