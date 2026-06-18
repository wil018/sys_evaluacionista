/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import conexiones.Cls_Conexion_base_academico;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import modelo.datos_eval_profe;
import modelo.datos_eval_docentes;
import conexiones.Cls_Conexion_Posgres;
import java.sql.Date;

/**
 *
 * @author Fabian
 */
public class coleccion_eval_profe {
    
    int Codigo_carrera=0;
  
    
    List<datos_eval_docentes>lista_datos_eval_profe=new ArrayList<>(); 
    Map<Integer, datos_eval_docentes> map_datos_eval_profe = new HashMap<Integer, datos_eval_docentes>();
    
    
    Cls_Conexion_base_academico obj_Cone=new Cls_Conexion_base_academico();
    Cls_Conexion_Posgres obj_cone_eval=new Cls_Conexion_Posgres();
     
    
    Map<Integer, datos_eval_profe> map_eval_profe = new HashMap<Integer, datos_eval_profe>();
    
     Map<String, datos_eval_profe> map_cedula_val_profe = new HashMap<String, datos_eval_profe>();
    List<datos_eval_profe> listado_eval_profe =new ArrayList<>();  

    public Map<String, datos_eval_profe> getMap_cedula_val_profe() {
        return map_cedula_val_profe;
    }

    public void setMap_cedula_val_profe(Map<String, datos_eval_profe> map_cedula_val_profe) {
        this.map_cedula_val_profe = map_cedula_val_profe;
    }

    
    public Map<Integer, datos_eval_docentes> getMap_datos_eval_profe() {
        return map_datos_eval_profe;
    }

    public void setMap_datos_eval_profe(Map<Integer, datos_eval_docentes> map_datos_eval_profe) {
        this.map_datos_eval_profe = map_datos_eval_profe;
    }

    
    public List<datos_eval_docentes> getLista_datos_eval_profe() {
        return lista_datos_eval_profe;
    }

    public void setLista_datos_eval_profe(List<datos_eval_docentes> lista_datos_eval_profe) {
        this.lista_datos_eval_profe = lista_datos_eval_profe;
    }

    
    
    public Map<Integer, datos_eval_profe> getMap_eval_profe() {
        return map_eval_profe;
    }

    public void setMap_eval_profe(Map<Integer, datos_eval_profe> map_eval_profe) {
        this.map_eval_profe = map_eval_profe;
    }
    
    
    
    
    public List<datos_eval_profe> getListado_eval_profe() {
        return listado_eval_profe;
    }

    public void setListado_eval_profe(List<datos_eval_profe> listado_eval_profe) {
        this.listado_eval_profe = listado_eval_profe;
    }

    public int getCodigo_carrera() {
        return Codigo_carrera;
    }

    public void setCodigo_carrera(int Codigo_carrera) {
        this.Codigo_carrera = Codigo_carrera;
    }

  

    public coleccion_eval_profe() 
    {
        cargar_eval_profe();
    }
    
     public void cargar_eval_profe()
     {    
         
        Date fechaDate = null;
        
      map_eval_profe.clear();
      map_cedula_val_profe.clear();
      listado_eval_profe.clear();
      
    // ))--- ya esta cambioado---((
   String eval_profe="SELECT    \n" +
"pro_codigo,  \n" +
"per_identificacion,   \n" +
"per_primerapellido,   \n" +
"per_segundoapellido,   \n" +
"per_primernombre,   \n" +
"per_segundonombre,  \n" +
"per_celular,  \n" +
"per_correo, \n" +
"per_fechanacimiento \n" +
"FROM   \n" +
"vdocentes_ed\n" +
" \n" +
"ORDER BY  per_primerapellido ASC" ;
    
//     eval_profe="SELECT  " +
//"  profesores.pro_codigo," +
//"  personas.per_identificacion, " +
//"  personas.per_primerapellido, " +
//"  personas.per_segundoapellido, " +
//"  personas.per_primernombre, " +
//"  personas.per_segundonombre," +
//"  personas.per_celular," +
//"  personas.per_correo, " +
//    "per_fechanacimiento "+
//"FROM " +
//"  public.profesores, " +
//"  public.personas" +
//" WHERE " +
//"   profesores.pro_persona = personas.per_codigo " +
//"" +
//"ORDER BY" +
//"  personas.per_primerapellido ASC;" ;

     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar( eval_profe);
     try {
        while (rs.next()) {
           datos_eval_profe  obj_eval_profe=new datos_eval_profe();
           int cod=rs.getInt(1);
       obj_eval_profe.setProfe_codigo(rs.getInt(1));
       obj_eval_profe.setPer_identificacion(rs.getString(2));
       obj_eval_profe.setPer_primerapellido(rs.getString(3));
        obj_eval_profe.setPer_segundoapellido(rs.getString(4));
        obj_eval_profe.setPer_primernombre(rs.getString(5));
        obj_eval_profe.setPer_segundonombre(rs.getString(6));
        obj_eval_profe.setPer_celular(rs.getString(7));
       obj_eval_profe.setPer_correo(rs.getString(8));
            try {
                   fechaDate=rs.getDate(9);
                    obj_eval_profe.setPer_fechanacimiento(rs.getDate(9));
            } catch (Exception e) {
            }
        map_eval_profe.put(rs.getInt(1), obj_eval_profe);
        listado_eval_profe.add(obj_eval_profe);
        map_cedula_val_profe.put(rs.getString(2), obj_eval_profe);
            }
         } catch (SQLException e) {
             int a=1;
         }
       obj_Cone.Cerrar_Base();
     }
    
    
     
     public void cargar_datos_eval_profe(int profe_cod,boolean ban, int unidad_orga_ref_nivel)
     {    
         int tip_eval=0;
         int index_item=0;
          lista_datos_eval_profe.clear();
         
          
          String consulta="";
          boolean ban_1=false;
          // normal parra auto evalaucion 
       if (unidad_orga_ref_nivel==0)  
       {
          consulta="Select profe_cod, direccio_gestion_cod, unidad_orga_nom,tipo_componente.tipo_compo_cod,componetes.compo_cod,tipo_componente.tipo_compo_des,compo_nom, compo_des ,designa_actividades.activ_tipo\n" +
"  from unidad_organi, designa_actividades,tipo_componente, componetes\n" +
"where unidad_organi.unidad_orga_cod =designa_actividades.direccio_gestion_cod and componetes.tipo_compo_cod=unidad_organi.tipo_compo_cod  \n" +
"and  unidad_organi.tipo_compo_cod=tipo_componente.tipo_compo_cod and tipo_evalua_cod=2 and  profe_cod='"+profe_cod+"' and designa_actividades.perio_cod= '"+ periodo_actual()+"' ";
         ban_1=true; 
       tip_eval=3;
       }else {
          //  evlacuacion directivos 
          
          consulta="Select profe_cod, direccio_gestion_cod, unidad_orga_nom,tipo_componente.tipo_compo_cod,unidad_organi.compo_cod,tipo_componente.tipo_compo_des,compo_nom, compo_des ,designa_actividades.activ_tipo\n" +
"  from unidad_organi, designa_actividades,tipo_componente, componetes\n" +
"where unidad_organi.unidad_orga_cod =designa_actividades.direccio_gestion_cod and componetes.tipo_compo_cod=unidad_organi.tipo_compo_cod  \n" +
"and  unidad_organi.tipo_compo_cod=tipo_componente.tipo_compo_cod and tipo_evalua_cod=4 and  profe_cod='"+profe_cod+"' and unidad_orga_ref_nivel = '"+unidad_orga_ref_nivel+"' and designa_actividades.perio_cod= '"+ periodo_actual()+"' " ;
       tip_eval=7;
       }
         obj_cone_eval.Conectar_Base();  
     ResultSet rs= obj_cone_eval.consultar(consulta);
     
         try {
              while (rs.next()) {
                  datos_eval_docentes obj_datos_eval_profe=new datos_eval_docentes();
                  index_item++;
                  obj_datos_eval_profe.setProfe_cod(rs.getInt(1));
                  obj_datos_eval_profe.setDireccio_gestion_cod(rs.getInt(2));
                  obj_datos_eval_profe.setUnidad_orga_nom(rs.getString(3));
                  obj_datos_eval_profe.setTipo_compo_cod(rs.getInt(4));
                  obj_datos_eval_profe.setCompo_cod(rs.getInt(5));
                  obj_datos_eval_profe.setTipo_compo_des(rs.getString(6));
                  obj_datos_eval_profe.setCompo_nom(rs.getString(7));
                  obj_datos_eval_profe.setCompo_des(rs.getString(8));
                  obj_datos_eval_profe.setProyec_cod(rs.getInt(9));
                  obj_datos_eval_profe.setIndex(index_item);
                  
                  
                  /// Aqui se debe crear
                  int cod_proyecto=rs.getInt(9);
                 String Unidad_gestion=rs.getString(3);
                 
                 if(Unidad_gestion.equals("SUBCOORDINADOR DE CARRERA") || Unidad_gestion.equals("FORMACIÓN DUAL"))
                 {
                     if (cod_proyecto==this.Codigo_carrera || ban_1==true)
                     {
                  lista_datos_eval_profe.add(obj_datos_eval_profe);
                  map_datos_eval_profe.put(index_item, obj_datos_eval_profe);
                     }
                 }else 
                 {
                     
                  lista_datos_eval_profe.add(obj_datos_eval_profe);
                  map_datos_eval_profe.put(index_item, obj_datos_eval_profe);
                 }
                  
              }
         } catch (Exception e) {
         }
         
         if (ban)
         {
         cargar_datos_eval_profe_docencia(profe_cod, index_item, tip_eval);
         }
      obj_cone_eval.Cerrar_Base();
     
     }
     public void cargar_datos_eval_profe_docencia(int profe_cod, int index_item, int tip_eval )
     {
    
          obj_cone_eval.Conectar_Base();
     ResultSet rs= obj_cone_eval.consultar("SELECT '0' as profe_cod,'0' as direccio_gestion_cod,'CARRERAS' as unidad_orga_nom,componetes.tipo_compo_cod, compo_cod,tipo_compo_des ,compo_nom ,compo_des  \n" +
    "FROM public.componetes, tipo_componente \n" +
    "where     tipo_componente.tipo_compo_cod=componetes.tipo_compo_cod and   compo_cod  ='"+tip_eval+"'");
     
     try {
              while (rs.next()) {
                  datos_eval_docentes obj_datos_eval_profe=new datos_eval_docentes();
                  index_item++;
                  obj_datos_eval_profe.setProfe_cod(profe_cod);
                  obj_datos_eval_profe.setDireccio_gestion_cod(rs.getInt(2));
                  obj_datos_eval_profe.setUnidad_orga_nom(rs.getString(3));
                  obj_datos_eval_profe.setTipo_compo_cod(rs.getInt(4));
                  obj_datos_eval_profe.setCompo_cod(rs.getInt(5));
                  obj_datos_eval_profe.setTipo_compo_des(rs.getString(6));
                  obj_datos_eval_profe.setCompo_nom(rs.getString(7));
                  obj_datos_eval_profe.setCompo_des(rs.getString(8));
                  obj_datos_eval_profe.setIndex(index_item);
                  lista_datos_eval_profe.add(obj_datos_eval_profe);
                   map_datos_eval_profe.put(index_item, obj_datos_eval_profe);
              }
         } catch (Exception e) {
             
         }
         
     obj_cone_eval.Cerrar_Base();
     }
     
    
      public int periodo_actual()
   {
       int num=0;
        obj_cone_eval.Conectar_Base();
        String Consulta="SELECT perio_cod, perio_nom, perio_desc, perio_activo, perio_desde_fenix, perio_hasta_fenix \n" +
    "FROM public.periodos_evalaucion where perio_activo=true";
         ResultSet rs= obj_cone_eval.consultar(Consulta);
        try {
           while (rs.next())
            {
              num=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
  obj_cone_eval.Cerrar_Base();
        return  num;
   }
    
}
