/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.umg.proyecto.sistema.controller;

import gt.edu.umg.proyecto.sistema.bienestar.service.FacturaService;
import gt.edu.umg.proyecto.sistema.entity.Cita;
import gt.edu.umg.proyecto.sistema.entity.Factura;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Usuario
 */
@RestController
@RequestMapping("/api/facturas")
public class FacturaController {
  private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) { this.facturaService = facturaService; }

    @PostMapping
    public Factura crear(@RequestBody Factura factura, @RequestHeader(value = "X-USER", required = false) String usuario) {
        Cita cita = factura.getCita();
        return facturaService.generarFactura(cita, factura.getMonto(), factura.getImpuesto(), usuario != null ? usuario : "SYSTEM");
    }

    @GetMapping("/{id}")
    public Factura obtener(@PathVariable Long id) { return facturaService.obtenerFactura(id); }

    @GetMapping
    public List<Factura> listar() { return facturaService.listarFacturas(); }

    @PutMapping("/{id}")
    public Factura actualizar(@PathVariable Long id, @RequestBody Factura f) {
        return facturaService.actualizarFactura(id, f.getMonto(), f.getImpuesto());
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { facturaService.eliminarFactura(id); }
}