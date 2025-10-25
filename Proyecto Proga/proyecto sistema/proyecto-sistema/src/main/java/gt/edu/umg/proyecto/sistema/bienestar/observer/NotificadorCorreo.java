package gt.edu.umg.proyecto.sistema.bienestar.observer;

/**
 *
 * @author Usuario
 */
public class NotificadorCorreo implements ObservadorNotificacion{

    @Override
    public void notificar(String mensaje) {
        System.out.println("denilsonelias98@gmail.com" + mensaje);
        
        
        }
    
}
