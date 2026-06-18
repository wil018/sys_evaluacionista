/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import coleccion.coleccion_eval_profe;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Fabian
 */
public class bean_usuario_clave {
    
    private boolean estado_buscar=false;
    int codigo_profe=0;
    
     String profe_nom_visible="";
    ;
     boolean permiso=false;
     String mensaje;
     
      coleccion_eval_profe obj_eval_profe=new coleccion_eval_profe();
    
    public boolean buscar_cedula_fecha( String Cedula,String fecha_naci )
{
    this.estado_buscar=true;
     SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
     SimpleDateFormat formato2 = new SimpleDateFormat("dd/MM/yyyy");
     
        Date fechaDate = null;
        Date fecha_aux=null;
        try {
        codigo_profe= obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getProfe_codigo();
        // Quitar
        if (Cedula.equals("1715841928"))
        {
         this.codigo_profe=82;
        }
        
        fecha_aux=obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_fechanacimiento();
        profe_nom_visible=obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_primerapellido()+" "+ 
                obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_segundoapellido()+" "+ 
                obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_primernombre()+" "+
                obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_segundonombre();
         fechaDate= formato.parse(fecha_naci);
   
        } catch (Exception e) 
        {
           //  FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Autenificacion" ,""));
            
            this.mensaje="Error de Autenificacion";
    }
 
 if (fecha_aux.equals(fechaDate))
 {
    
   permiso=true;
 }else 
 {
 
 //  FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Autenificacion" ,""));
     this.mensaje="Error de Autenificacion";
     
  
 }
 return permiso;

}
    
}
