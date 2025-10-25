package gt.edu.umg.proyecto.sistema.bienestar.validation;

import gt.edu.umg.proyecto.sistema.entity.Factura;
import org.springframework.stereotype.Component;

/**
 *
 * @author Usuario
 */
@Component
public class FacturaValidator {
    public void validarParaCrear(Factura factura){
    
    if (factura == null) throw new IllegalArgumentException("Factura nula");
    if (factura.getCita() == null) throw new IllegalArgumentException("La cita es obligarotia");
    if (factura.getMonto() < 0) throw new IllegalArgumentException("El monto no puede ser negativo");
    if (factura.getImpuesto() <0) throw new IllegalArgumentException("El impuesto no puede ser negativo");
    }
    public void validarParaActualizar(Factura factura){
    
    validarParaCrear(factura);
    
    
    }
    
}
