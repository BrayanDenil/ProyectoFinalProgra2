package gt.edu.umg.proyecto.sistema.bienestar.strategy;

import gt.edu.umg.proyecto.sistema.entity.Factura;

/**
 *
 * @author Usuario
 */
public interface CalculoTotalStrategy {
    double calcular(Factura factura);
    
    
    
}
