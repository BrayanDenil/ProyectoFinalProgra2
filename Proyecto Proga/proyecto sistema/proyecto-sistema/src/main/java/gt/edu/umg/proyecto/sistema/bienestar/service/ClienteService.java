package gt.edu.umg.proyecto.sistema.bienestar.service;

import gt.edu.umg.proyecto.sistema.bienestar.audit.AuditoriaService;
import gt.edu.umg.proyecto.sistema.bienestar.observer.GestorNotificaciones;
import gt.edu.umg.proyecto.sistema.bienestar.repository.ClienteRepository;
import gt.edu.umg.proyecto.sistema.entity.Cliente;
import gt.edu.umg.proyecto.sistema.bienestar.Exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
@Transactional
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final AuditoriaService auditoriaService;
    private final GestorNotificaciones gestorNotificaciones;

    public ClienteService(ClienteRepository repo, AuditoriaService aSvc, GestorNotificaciones gNot) {
        this.clienteRepository = repo;
        this.auditoriaService = aSvc;
        this.gestorNotificaciones = gNot;
    }

    public Cliente crearCliente(Cliente cliente) {
        Cliente guardado = clienteRepository.save(cliente);
        auditoriaService.registrar("Cliente", "CREAR", cliente.getUsername());
        gestorNotificaciones.notificar("Cliente creado: " + cliente.getUsername());
        return guardado;
    }

    public Cliente obtenerCliente(Long id) {
        return clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente actualizarCliente(Cliente cliente) {
        if (!clienteRepository.existsById(cliente.getIdUsuario())) {
            throw new ResourceNotFoundException("Cliente no encontrado");
        }
        Cliente actualizado = clienteRepository.save(cliente);
        auditoriaService.registrar("Cliente", "ACTUALIZAR", cliente.getUsername());
        gestorNotificaciones.notificar("Cliente actualizado: " + cliente.getUsername());
        return actualizado;
    }
    
}
