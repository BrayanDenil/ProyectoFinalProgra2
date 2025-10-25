package gt.edu.umg.proyecto.sistema.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 *
 * @author Usuario
 */


@Entity
@Table(name = "administradores")
public class Administrador extends Usuario {
      
    @Column(name = "area_responsable")
    private String areaResponsable;
    
    public Administrador(){
    super();
    
    } 
    
    public String getAreaResponsable(){ 
        return areaResponsable; }
    
    public void setAreaResponsable(String areaResponsable) {
        this.areaResponsable = areaResponsable; }  
    
    
    
}
