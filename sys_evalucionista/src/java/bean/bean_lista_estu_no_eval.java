/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import conexiones.*;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import modelo.estudiante_eval;
import modelo.carreras;
import bean.bean_usuario_clave;
import java.util.Iterator;
import modelo.Cls_por_periodos_o_rango;

@ManagedBean
@ViewScoped
public class bean_lista_estu_no_eval {
    Cls_por_periodos_o_rango Obj_periodos_o_Rango=new Cls_por_periodos_o_rango();
     Cls_Conexion_Posgres obj_evalua=new Cls_Conexion_Posgres();     
    Cls_Conexion_base_academico obj_academico=new Cls_Conexion_base_academico();
      ArrayList<estudiante_eval> Lista_estudiente_eval=new ArrayList<>();
         ArrayList<estudiante_eval> Lista_estudiente_totla=new ArrayList<>();
         
         bean_usuario_clave obj_usuario_clave=new bean_usuario_clave();
      
      String cedula ;
        String clave;
        
        boolean estado_usuario_clave=false;
         boolean lis_carreras=true;
      
      String cod_carrera;
     ArrayList<carreras> Lista_carrera=new ArrayList<>();     
 
     
     ArrayList<estudiante_eval> lista_estudiantes=new ArrayList<>();

    public boolean isEstado_usuario_clave() {
        return estado_usuario_clave;
    }

    public void setEstado_usuario_clave(boolean estado_usuario_clave) {
        this.estado_usuario_clave = estado_usuario_clave;
    }

    public boolean isLis_carreras() {
        return lis_carreras;
    }

    public void setLis_carreras(boolean lis_carreras) {
        this.lis_carreras = lis_carreras;
    }
     
     

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
     
     
     
     
     

    public String getCod_carrera() {
        return cod_carrera;
    }

    public void setCod_carrera(String cod_carrera) {
        this.cod_carrera = cod_carrera;
    }

    public ArrayList<carreras> getLista_carrera() {
        return Lista_carrera;
    }

    public void setLista_carrera(ArrayList<carreras> Lista_carrera) {
        this.Lista_carrera = Lista_carrera;
    }

    public ArrayList<estudiante_eval> getLista_estudiente_totla() {
        return Lista_estudiente_totla;
    }

    public void setLista_estudiente_totla(ArrayList<estudiante_eval> Lista_estudiente_totla) {
        this.Lista_estudiente_totla = Lista_estudiente_totla;
    }

    

    

    public bean_lista_estu_no_eval() {
       
    }
     
    public void verifica_calve()
    {
     if (obj_usuario_clave.buscar_cedula_fecha(cedula, clave))
     {
          lista_carreras();
           periodo_actual();
      estado_usuario_clave=true;
      lis_carreras=false;
     }else 
     {
     estado_usuario_clave=true;
     }
    
    }
     
 

     
     public void lista_carreras()
     {
      Lista_carrera.clear();
      
          obj_academico.Conectar_Base();
        
     ResultSet rs  = obj_academico.consultar(" Select Distinct car_codigo,  "
             + "car_descripcion \n" +
            "  FROM valumnos_ed  \n" +
            "  where  per_codigo BETWEEN 41 AND 52");
        try {
            
            while (rs.next()) 
            {
              carreras carreras=new carreras();
              
              carreras.setCod_Carrear(rs.getInt(1));
              carreras.setCar_descripcion(rs.getString(2));
              Lista_carrera.add(carreras);

            }
            
        } catch (Exception e) {
            
        }
        
        obj_academico.Cerrar_Base();
     
     }
     
     
     public void Lista_perios_o_rango()
     {

       if(Obj_periodos_o_Rango.isPeriodos_orango()) 
        {
       listar_Est_todos();
        
        }else
        {
             ArrayList<String> e=Obj_periodos_o_Rango.getLista_periodos();
            Iterator<String> nombreIterator = e.iterator();
            while(nombreIterator.hasNext())
            {
            String cod_periodo = nombreIterator.next();

        if (listar_Est_todos_por_codigo(cod_periodo))
        {
         
         break;

            }
     }
       
       
     }
       
     }
       
       public boolean listar_Est_todos_por_codigo(String preiodo)
    {    
        boolean bandera=false;
       Lista_estudiente_totla.clear();
    obj_academico.Conectar_Base();
    
   String consulta=" SELECT  per_identificacion,  apes_noms , mat_ciclo, matp_paralelo, \n" +
"   jor_descripcion, car_codigo, car_descripcion,per_correo,per_celular,per_codigo  \n" +
"   FROM valumnos_mp where   car_codigo = '"+this.cod_carrera+"'  and per_codigo = '"+preiodo+"' order by jor_descripcion,mat_ciclo,matp_paralelo";
        
     ResultSet rs  = obj_academico.consultar(consulta);    
     try {
            
            while (rs.next()) 
            {
                bandera=true;
              estudiante_eval estudiante=new estudiante_eval();
              
             if ( elimnar_eveluados(rs.getString(1)))
             {
              estudiante.setCedula(rs.getString(1));
              estudiante.setApes_Noms(rs.getString(2));
              estudiante.setMat_ciclo(rs.getInt(3));
              estudiante.setMatp_paralelo(rs.getString(4));
              estudiante.setJor_descripcion(rs.getString(5));
              estudiante.setCar_codigo(rs.getString(6));
              estudiante.setCar_descripcion(rs.getString(7));
              estudiante.setPer_correo(rs.getString(8));
              estudiante.setPer_celular(rs.getString(9));
              
             
              Lista_estudiente_totla.add(estudiante);
              
             }       
            
            }
            
        } catch (Exception e) {
            
        }
        
        obj_academico.Cerrar_Base();
        return bandera;
    }
       
       
       
     

    
    public void listar_Est_todos()
    {    
       Lista_estudiente_totla.clear();
    obj_academico.Conectar_Base();
    
   String consulta=" SELECT  per_identificacion,  apes_noms , mat_ciclo, matp_paralelo, \n" +
"   jor_descripcion, car_codigo, car_descripcion,per_correo,per_celular,per_codigo  \n" +
"   FROM valumnos_mp where   car_codigo = '"+this.cod_carrera+"'  and per_codigo BETWEEN '"+perio_init+"' AND '"+perio_fin+"' order by jor_descripcion,mat_ciclo,matp_paralelo";
        
     ResultSet rs  = obj_academico.consultar(consulta);    
     try {
            
            while (rs.next()) 
            {
              estudiante_eval estudiante=new estudiante_eval();
              
             if ( elimnar_eveluados(rs.getString(1)))
             {
              estudiante.setCedula(rs.getString(1));
              estudiante.setApes_Noms(rs.getString(2));
              estudiante.setMat_ciclo(rs.getInt(3));
              estudiante.setMatp_paralelo(rs.getString(4));
              estudiante.setJor_descripcion(rs.getString(5));
              estudiante.setCar_codigo(rs.getString(6));
              estudiante.setCar_descripcion(rs.getString(7));
              estudiante.setPer_correo(rs.getString(8));
              estudiante.setPer_celular(rs.getString(9));
              
             
              Lista_estudiente_totla.add(estudiante);
              
             }       
            
            }
            
        } catch (Exception e) {
            
        }
        
        obj_academico.Cerrar_Base();
        
    }
    
    
    public void lista_estu_evaluan()
    {
        Lista_estudiente_eval.clear();
        
        obj_evalua.Conectar_Base();
        
     ResultSet rs  = obj_evalua.consultar("SELECT distinct est_ced, est_nom_ape,  carre_cod,carre_des FROM evaluaciones where perio_cod= "+periodo+" and carre_cod='"+this.cod_carrera+"'");
        try {
            
            while (rs.next()) 
            {
               estudiante_eval estudiante=new estudiante_eval();
              
              estudiante.setCedula(rs.getString(1));
              estudiante.setApes_Noms(rs.getString(2));
              estudiante.setCar_codigo(rs.getString(3));
              estudiante.setCar_descripcion(rs.getString(4));
              Lista_estudiente_eval.add(estudiante);
            
            }
            
        } catch (Exception e) {
            
        }
        
        obj_evalua.Cerrar_Base();

    
    }
    
    
    int num_totla;
    public boolean elimnar_eveluados(String cedula)
    {
        boolean bandera =true;
        
       
           num_totla = Lista_estudiente_eval.size();
            for(int j=0; j<num_totla; j++) 
                {
                    
                    if (Lista_estudiente_eval.get(j).getCedula().equals(cedula))
                    {
                    bandera =false;
                
                    }
       
                }
       
       return bandera;
       


      
    }
    
    public void listar_por_carrera()
    {
      
        lista_estu_evaluan();
        Lista_perios_o_rango();
        
      
    
    
    }
    
  int perio_init;
  int perio_fin;
  int periodo;
     conexiones.Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
    
       public int periodo_actual()
   {
       int num=0;
        obj_Cone.Conectar_Base();
        String Consulta="SELECT perio_cod, perio_nom, perio_desc, perio_activo, perio_desde_fenix, perio_hasta_fenix \n" +
    "FROM public.periodos_evalaucion where perio_activo=true";
         ResultSet rs= obj_Cone.consultar(Consulta);
        try {
           while (rs.next())
            {
              periodo=rs.getInt(1);
             perio_init=rs.getInt(5);
            perio_fin=rs.getInt(6);
            }
       } 
        catch (Exception e) 
        {
       }
   obj_Cone.Cerrar_Base();
        return  num;
   }
    
}
