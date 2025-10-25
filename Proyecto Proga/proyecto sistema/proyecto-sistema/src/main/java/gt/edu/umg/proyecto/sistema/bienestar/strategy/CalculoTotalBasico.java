package gt.edu.umg.proyecto.sistema.bienestar.strategy;

import gt.edu.umg.proyecto.sistema.entity.Factura;
import org.springframework.stereotype.Component;

/**
 *
 * @author Usuario
 */
@Component("basico")
public class CalculoTotalBasico implements CalculoTotalStrategy{

    @Override
    public double calcular(Factura factura) {
    return factura.getMonto()+ factura.getImpuesto();
    }
    
   
    
}
