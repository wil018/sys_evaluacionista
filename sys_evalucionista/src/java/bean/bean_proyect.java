/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;
import javax.faces.bean.ManagedBean;
import coleccion.coleccion_proyectos;
import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import modelo.proyectos;
import modelo.unidad_organi;
import org.primefaces.component.datatable.DataTable;


/**
 *
 * @author Fabian
 */
@ManagedBean
@javax.faces.bean.ViewScoped
public class bean_proyect {
 
    private  org.primefaces.component.datatable.DataTable tabla;
    int  proyec_cod;
   String proyec_nom;
   String proyect_desc;
   Date proyec_Fech_ini;
   Date proyec_fech_fin;
   String proyect_id_des;
   boolean proyec_estado;
   
   coleccion_proyectos obj_proyectos=new coleccion_proyectos();

    public DataTable getTabla() {
        return tabla;
    }

    public void setTabla(DataTable tabla) {
        this.tabla = tabla;
    }
   

    public coleccion_proyectos getObj_proyectos() {
        return obj_proyectos;
    }

    public void setObj_proyectos(coleccion_proyectos obj_proyectos) {
        this.obj_proyectos = obj_proyectos;
    }
   
   
   
   
   
   

    public int getProyec_cod() {
        return proyec_cod;
    }

    public void setProyec_cod(int proyec_cod) {
        this.proyec_cod = proyec_cod;
    }

    public String getProyec_nom() {
        return proyec_nom;
    }

    public void setProyec_nom(String proyec_nom) {
        this.proyec_nom = proyec_nom;
    }

    public String getProyect_desc() {
        return proyect_desc;
    }

    public void setProyect_desc(String proyect_desc) {
        this.proyect_desc = proyect_desc;
    }

    public Date getProyec_Fech_ini() {
        return proyec_Fech_ini;
    }

    public void setProyec_Fech_ini(Date proyec_Fech_ini) {
        this.proyec_Fech_ini = proyec_Fech_ini;
    }

    public Date getProyec_fech_fin() {
        return proyec_fech_fin;
    }

    public void setProyec_fech_fin(Date proyec_fech_fin) {
        this.proyec_fech_fin = proyec_fech_fin;
    }

    public String getProyect_id_des() {
        return proyect_id_des;
    }

    public void setProyect_id_des(String proyect_id_des) {
        this.proyect_id_des = proyect_id_des;
    }

    public boolean isProyec_estado() {
        return proyec_estado;
    }

    public void setProyec_estado(boolean proyec_estado) {
        this.proyec_estado = proyec_estado;
    }
  
    public bean_proyect() {
        
        obj_proyectos.listar();
        campos_en_blanco();

    }
    
    
     public void selec()
    {
      
        proyectos obj_proyecto=new proyectos();
         obj_proyecto =( proyectos) tabla.getRowData();
         
         this.proyec_Fech_ini=obj_proyecto.getProyec_Fech_ini();
         this.proyec_cod=obj_proyecto.getProyec_cod();
         this.proyec_estado=obj_proyecto.isProyec_estado();
         this.proyec_fech_fin=obj_proyecto.getProyec_fech_fin();
         this.proyec_nom=obj_proyecto.getProyec_nom();
         this.proyect_desc=obj_proyecto.getProyect_desc();
         this.proyect_id_des=obj_proyecto.getProyect_id_des();
      
    }
     
     public void campos_en_blanco()
     {
        this.proyec_Fech_ini=null;
         this.proyec_cod=0;
         this.proyec_estado=false;
        this.proyec_fech_fin=null;
         this.proyec_nom="";
         this.proyect_desc="";
         this.proyect_id_des="";
     
     }
     public void cheketbox()
     {
     
     }
     public boolean verifica_datos_lleandos()
     { boolean ban=true;
     
     if (proyec_nom.equals("")||proyect_desc.equals("") ||proyect_id_des.equals("") || proyec_Fech_ini == null ||  proyec_fech_fin == null )
     {
         ban=false;
     
     }else
     {
     
     }

     return ban;
     
     }
     
     public void guardar()
     {
         if(verifica_datos_lleandos())
         {
      obj_proyectos.guardar(proyec_cod,proyec_nom.toUpperCase(), proyect_desc.toUpperCase(), proyec_Fech_ini, proyec_fech_fin, proyect_id_des.toUpperCase(), proyec_estado);
     obj_proyectos.listar();
     campos_en_blanco();
         }else
         {
         FacesMessage msg=null;
            msg = new FacesMessage("Por favor compruebe","Existen campos vacios");
            FacesContext.getCurrentInstance().addMessage(null, msg); 
         }
     }
     public void borrar()
     {
     obj_proyectos.borrar(proyec_cod);
     campos_en_blanco();
     obj_proyectos.listar();
     }
     public void cancelar()
     {
     campos_en_blanco();
     
     }
    
}
