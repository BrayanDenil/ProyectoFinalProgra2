package gt.edu.umg.proyecto.sistema.bienestar.observer;

/**
 *
 * @author Usuario
 */
public class NotificadorSMS implements ObservadorNotificacion {

    @Override
    public void notificar(String mensaje) {
    System.out.println("SMS"+ mensaje);
    
    }
    
}
