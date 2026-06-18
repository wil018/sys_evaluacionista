/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import java.util.ArrayList;
import conexiones.Cls_Conexion_Posgres;

import modelo.proyectos;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import modelo.unidad_organi;

/**
 *
 * @author Fabian
 */
public class coleccion_proyectos {
    Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();  
    ArrayList<proyectos> list_proyect=new ArrayList<>();

     Map<Integer, proyectos> map_proyect = new HashMap<>();

    public ArrayList<proyectos> getList_proyect() {
        return list_proyect;
    }

    public void setList_proyect(ArrayList<proyectos> list_proyect) {
        this.list_proyect = list_proyect;
    }
    
    public void guardar(int proyec_cod,String  proyec_nom, String proyect_desc, 
             Date proyec_fech_ini, Date proyec_fech_fin, String proyect_id_des, boolean proyec_estad)
    {
        if (proyec_cod>0)
        {
            actualizar(proyec_cod, proyec_nom, proyect_desc, proyec_fech_ini, proyec_fech_fin, proyect_id_des, proyec_estad);
        
        }else
        {
        
        
     obj_Cone.Conectar_Base();
     obj_Cone.ejecutar_sql("INSERT INTO public.proyectos(\n" +
"             proyec_nom, proyect_desc, proyec_fech_ini, proyec_fech_fin,proyect_id_des, proyec_estado)\n" +
"    VALUES ('"+proyec_nom+"', '"+proyect_desc+"', '"+proyec_fech_ini+"', '"+proyec_fech_fin+"', '"+proyect_id_des+"','"+proyec_estad+"');");
    
     obj_Cone.Cerrar_Base();
        }
    }
    
    
     public void actualizar(int proyec_cod,String  proyec_nom, String proyect_desc, 
             Date proyec_fech_ini, Date proyec_fech_fin, String proyect_id_des, boolean proyec_estad)
     {
            obj_Cone.Conectar_Base();
          obj_Cone.ejecutar_sql("UPDATE public.proyectos\n" +
     "   SET proyec_nom='"+proyec_nom+"', proyect_desc='"+proyect_desc+"', proyec_fech_ini='"+proyec_fech_ini+"', \n" +
     "       proyec_fech_fin='"+proyec_fech_fin+"', proyect_id_des='"+proyect_id_des+"', proyec_estado='"+proyec_estad+"' \n" +
     " WHERE  proyec_cod= '"+proyec_cod+"' ;");
          obj_Cone.Cerrar_Base();
     }
    

       public void borrar(int proyec_cod)
     {
       obj_Cone.Conectar_Base();
     obj_Cone.ejecutar_sql("DELETE FROM proyectos  WHERE proyec_cod='"+proyec_cod+"';");
         obj_Cone.Cerrar_Base();
             
     }
     

   public void listar()
   {
     list_proyect.clear();
      obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT proyec_cod, proyec_nom, proyect_desc, "
             + "proyec_fech_ini, proyec_fech_fin, proyect_id_des, proyec_estado  FROM public.proyectos where  proyec_cod > 12 ;");
       try {
           while(rs.next())
           {            
               proyectos obj_proyect=new proyectos();
               
               obj_proyect.setProyec_cod(rs.getInt(1));
               obj_proyect.setProyec_nom(rs.getString(2));
               obj_proyect.setProyect_desc(rs.getString(3));
               obj_proyect.setProyec_Fech_ini(rs.getDate(4));
               obj_proyect.setProyec_fech_fin(rs.getDate(5));
               obj_proyect.setProyect_id_des(rs.getString(6));
               obj_proyect.setProyec_estado(rs.getBoolean(7));
               list_proyect.add(obj_proyect);
              
               
           
           }
           
           
       } catch (Exception e) {
       }
       
       obj_Cone.Cerrar_Base();
   }
   
   public void listar_todos()
   {
     list_proyect.clear();
      map_proyect.clear();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT proyec_cod, proyec_nom, proyect_desc, "
             + "proyec_fech_ini, proyec_fech_fin, proyect_id_des, proyec_estado  FROM public.proyectos  ;");
       try {
           while(rs.next())
           {            
               proyectos obj_proyect=new proyectos();
               
               obj_proyect.setProyec_cod(rs.getInt(1));
               obj_proyect.setProyec_nom(rs.getString(2));
               obj_proyect.setProyect_desc(rs.getString(3));
               obj_proyect.setProyec_Fech_ini(rs.getDate(4));
               obj_proyect.setProyec_fech_fin(rs.getDate(5));
               obj_proyect.setProyect_id_des(rs.getString(6));
               obj_proyect.setProyec_estado(rs.getBoolean(7));
               list_proyect.add(obj_proyect);
                map_proyect.put(rs.getInt(1), obj_proyect);
               
           
           }
           
           
       } catch (Exception e) {
       }
       
       obj_Cone.Cerrar_Base();
   }
       
    
}
