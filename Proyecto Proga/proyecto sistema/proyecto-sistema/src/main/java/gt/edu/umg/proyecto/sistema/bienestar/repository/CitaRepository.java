/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gt.edu.umg.proyecto.sistema.bienestar.repository;

import gt.edu.umg.proyecto.sistema.entity.Cita;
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
public interface CitaRepository extends JpaRepository <Cita, Long>{
    
    @Query("SELECT c FROM Cita c WHERE c.cliente.idUsuario = :clienteId")
    List<Cita> findByClienteId(@Param("clienteId") Long clienteId);
    List <Cita> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);
    
}
