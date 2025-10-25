package gt.edu.umg.proyecto.sistema.bienestar.observer;

import java.util.List;
import org.springframework.stereotype.Component;

/**
 *
 * @author Usuario
 */
@Component
public class GestorNotificaciones {

private final List <ObservadorNotificacion> observadores;

public GestorNotificaciones (List<ObservadorNotificacion> observadores ){
this.observadores = observadores;


}
public void notificar (String mensaje){
observadores.forEach(o -> o.notificar(mensaje));


}

    
}
