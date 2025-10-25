package gt.edu.umg.proyecto.sistema.bienestar.repository;

import gt.edu.umg.proyecto.sistema.entity.Factura;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Usuario
 */
@Repository
public interface FacturaRepository extends JpaRepository<Factura,Long> {
  
    List<Factura> findByCitaIdCita(Long citaId);

    @Query("SELECT f FROM Factura f WHERE f.cita.cliente.idUsuario = :clienteId ORDER BY f.fechaEmision DESC")
    List<Factura> findFacturasPorCliente(@Param("clienteId") Long clienteId);

    List<Factura> findByFechaEmisionBetween(LocalDateTime inicio, LocalDateTime fin);

    boolean existsByCita_IdCita(Long citaId);
}

