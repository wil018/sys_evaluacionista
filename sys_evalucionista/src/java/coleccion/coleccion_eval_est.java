/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import conexiones.Cls_Conexion_base_academico;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.datos_eval_est;
import coleccion.coleccion_eval_profe;
import conexiones.Cls_Conexion_Posgres;
import java.util.Date;
import java.util.Iterator;
import modelo.Cls_por_periodos_o_rango;

/**
 *
 * @author Fabian
 */
public class coleccion_eval_est {
    
   Cls_por_periodos_o_rango obj_periodos_o_rango =new Cls_por_periodos_o_rango();
    public  List<datos_eval_est> listado_eval_estu =new ArrayList<>(); 
    
    
    
    
    coleccion_eval_profe obj_colec_profe=new coleccion_eval_profe();
     
    conexiones.Cls_Conexion_Posgres obj_Cone =new Cls_Conexion_Posgres();

    public coleccion_eval_est(Cls_Conexion_Posgres obj_Cone) {
        this.obj_Cone = obj_Cone;
    }

    public coleccion_eval_est() {
        periodo_actual();
    }

    public List<datos_eval_est> getListado_eval_estu() {
        return listado_eval_estu;
    }

    public void setListado_eval_estu(List<datos_eval_est> listado_eval_estu) {
        this.listado_eval_estu = listado_eval_estu;
    }
    
    int perio_desde_fenix;
            
    int perio_hasta_fenix ;
    
    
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
                
               perio_desde_fenix=rs.getInt(5);
            
                perio_hasta_fenix=rs.getInt(6);
    
              num=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
   
        return  num;
   }
    
        
     public boolean por_periodos_cargar_eval_estudiante(String profesor, String periodo)
     {  boolean ban =false;
         
        // listado_eval_estu.clear();
     Cls_Conexion_base_academico obj_Cone=new Cls_Conexion_base_academico();
     obj_Cone.Conectar_Base();
     String consulta;
   
    
             consulta="SELECT\n" +
"per_codigo,per_fechainicio,per_fechafin,car_codigo,\n" +
"car_descripcion,alum_materia,alum_estado,mat_ciclo,\n" +
"mat_nombre,matp_numero,matp_paralelo,jor_codigo,\n" +
"jor_descripcion,per_identificacion,per_primerapellido,per_segundoapellido,\n" +
"per_primernombre,per_segundonombre,per_correo,per_celular,matp_profesor\n" +
"FROM valumnos_ed\n" +
"where matp_profesor='"+profesor+"'  and per_codigo = '"+periodo+"' ";
             

             
             
    ResultSet rs= obj_Cone.consultar(consulta);    
             
      try {
        while (rs.next()) {
            ban=true;
           datos_eval_est  obj_eval_estu=new datos_eval_est();

       obj_eval_estu.setPeriodo_codigo(rs.getInt(1));
       obj_eval_estu.setPeriodo_fechainicio(rs.getDate(2));
       obj_eval_estu.setPeriodo_fechafin(rs.getDate(3));
       obj_eval_estu.setCar_codigo(rs.getInt(4));
       obj_eval_estu.setCar_descripcion(rs.getString(5));
       obj_eval_estu.setAlum_materia_cod(rs.getString(6));
       obj_eval_estu.setAlum_estado(rs.getString(7));
       obj_eval_estu.setMat_ciclo(rs.getString(8));
       obj_eval_estu.setMat_nombre(rs.getString(9));
       obj_eval_estu.setMat_peri_matp_numero(rs.getInt(10));
       obj_eval_estu.setMat_peri_matp_paralelo(rs.getString(11));
       obj_eval_estu.setJor_codigo(rs.getInt(12));
       obj_eval_estu.setJor_descripcion(rs.getString(13));
       obj_eval_estu.setPer_identificacion(rs.getString(14));
       obj_eval_estu.setPer_primerapellido(rs.getString(15));
       obj_eval_estu.setPer_segundoapellido(rs.getString(16));
       obj_eval_estu.setPer_primernombre(rs.getString(17));
       obj_eval_estu.setPer_segundonombre(rs.getString(18));
       obj_eval_estu.setPer_correo(rs.getString(19));
       obj_eval_estu.setPer_celular(rs.getString(20));
       obj_eval_estu.setMatp_profesor(rs.getInt(21));
       obj_eval_estu.setNom_ape_estu(rs.getString(15)+" "+rs.getString(16)+" "+rs.getString(17)+" "+ rs.getString(18));
    //   obj_eval_estu.setnom_ape_profesor(rs.getString(22));
      // obj_eval_estu.setcedula_profesor(rs.getString(23));
      obj_eval_estu.setCiclo_paralelo(rs.getString(9)+" "+ rs.getString(13).charAt(0)+""+rs.getString(8)+""+rs.getString(11));

        listado_eval_estu.add(obj_eval_estu);
            }
         } catch (Exception e) {
         }
       obj_Cone.Cerrar_Base();
      completa_profesor();
         
         
        return ban;
     }
    
     
     
     
     
    
     public boolean cargar_eval_estudiante(String profesor)
     {  boolean ban =false;
         
         listado_eval_estu.clear();
     Cls_Conexion_base_academico obj_Cone=new Cls_Conexion_base_academico();
     obj_Cone.Conectar_Base();
     String consulta;
   
    
             consulta="SELECT\n" +
"per_codigo,per_fechainicio,per_fechafin,car_codigo,\n" +
"car_descripcion,alum_materia,alum_estado,mat_ciclo,\n" +
"mat_nombre,matp_numero,matp_paralelo,jor_codigo,\n" +
"jor_descripcion,per_identificacion,per_primerapellido,per_segundoapellido,\n" +
"per_primernombre,per_segundonombre,per_correo,per_celular,matp_profesor\n" +
"FROM valumnos_ed\n" +
"where matp_profesor='"+profesor+"'  and per_codigo BETWEEN '"+perio_desde_fenix+"' AND '"+perio_hasta_fenix+"' ";
             

             
             
    ResultSet rs= obj_Cone.consultar(consulta);    
             
      try {
        while (rs.next()) {
            ban=true;
           datos_eval_est  obj_eval_estu=new datos_eval_est();

       obj_eval_estu.setPeriodo_codigo(rs.getInt(1));
       obj_eval_estu.setPeriodo_fechainicio(rs.getDate(2));
       obj_eval_estu.setPeriodo_fechafin(rs.getDate(3));
       obj_eval_estu.setCar_codigo(rs.getInt(4));
       obj_eval_estu.setCar_descripcion(rs.getString(5));
       obj_eval_estu.setAlum_materia_cod(rs.getString(6));
       obj_eval_estu.setAlum_estado(rs.getString(7));
       obj_eval_estu.setMat_ciclo(rs.getString(8));
       obj_eval_estu.setMat_nombre(rs.getString(9));
       obj_eval_estu.setMat_peri_matp_numero(rs.getInt(10));
       obj_eval_estu.setMat_peri_matp_paralelo(rs.getString(11));
       obj_eval_estu.setJor_codigo(rs.getInt(12));
       obj_eval_estu.setJor_descripcion(rs.getString(13));
       obj_eval_estu.setPer_identificacion(rs.getString(14));
       obj_eval_estu.setPer_primerapellido(rs.getString(15));
       obj_eval_estu.setPer_segundoapellido(rs.getString(16));
       obj_eval_estu.setPer_primernombre(rs.getString(17));
       obj_eval_estu.setPer_segundonombre(rs.getString(18));
       obj_eval_estu.setPer_correo(rs.getString(19));
       obj_eval_estu.setPer_celular(rs.getString(20));
       obj_eval_estu.setMatp_profesor(rs.getInt(21));
       obj_eval_estu.setNom_ape_estu(rs.getString(15)+" "+rs.getString(16)+" "+rs.getString(17)+" "+ rs.getString(18));
    //   obj_eval_estu.setnom_ape_profesor(rs.getString(22));
      // obj_eval_estu.setcedula_profesor(rs.getString(23));
      obj_eval_estu.setCiclo_paralelo(rs.getString(9)+" "+ rs.getString(13).charAt(0)+""+rs.getString(8)+""+rs.getString(11));

        listado_eval_estu.add(obj_eval_estu);
            }
         } catch (Exception e) {
         }
       obj_Cone.Cerrar_Base();
      completa_profesor();
         
         
        return ban;
     }
    
     
     //nueva funcion /*********************************
     
     
           
    public boolean Sec_por_lote(String cedula_es)
    { 
      
        boolean bandera=true;
      
    if (obj_periodos_o_rango.isPeriodos_orango())
    {
             bandera=cargar_eval_profe( cedula_es);
  
    }else
    {     
     ArrayList<String> e=obj_periodos_o_rango.getLista_periodos();
    Iterator<String> nombreIterator = e.iterator();
    while(nombreIterator.hasNext())
        {
	String cod_periodo = nombreIterator.next();
      bandera=  por_codigo_cargar_eval_profe( cedula_es, cod_periodo);
      if (!bandera)
      {
          break;
      }
   
        }
    }
    
      
     return bandera;
    }

    
    
    
    //////////////////////////////////////////////////////////////////////////////////////////////////////
      public boolean por_codigo_cargar_eval_profe(String est_cedula, String Cod_periodo)
     {   
         boolean bandera=true; 
         listado_eval_estu.clear();
     Cls_Conexion_base_academico obj_Cone=new Cls_Conexion_base_academico();
     obj_Cone.Conectar_Base();
    
     String consulta;

     
     
     consulta="SELECT \n" +
"per_codigo,per_fechainicio,per_fechafin,car_codigo,\n" +
"car_descripcion,alum_materia,alum_estado,mat_ciclo,\n" +
"mat_nombre,mat_codigo,matp_paralelo,jor_codigo,\n" +
"jor_descripcion,per_identificacion,per_primerapellido,per_segundoapellido,\n" +
"per_primernombre,per_segundonombre,per_correo,per_celular,matp_profesor\n" +
"FROM  valumnos_ed where per_identificacion = '"+est_cedula+"' and per_codigo = "+Cod_periodo+"  and mat_nombre NOT LIKE 'PTI%'  and mat_nombre NOT LIKE 'FASE%' ";
    
     
     
      ResultSet rs= obj_Cone.consultar(consulta);
     try {
        while (rs.next()) {
            bandera=false;
           datos_eval_est  obj_eval_estu=new datos_eval_est();

       obj_eval_estu.setPeriodo_codigo(rs.getInt(1));
       obj_eval_estu.setPeriodo_fechainicio(rs.getDate(2));
       obj_eval_estu.setPeriodo_fechafin(rs.getDate(3));
        obj_eval_estu.setCar_codigo(rs.getInt(4));
        obj_eval_estu.setCar_descripcion(rs.getString(5));
        obj_eval_estu.setAlum_materia_cod(rs.getString(6));
        obj_eval_estu.setAlum_estado(rs.getString(7));
       obj_eval_estu.setMat_ciclo(rs.getString(8));
        obj_eval_estu.setMat_nombre(rs.getString(9));
       obj_eval_estu.setMat_peri_matp_numero(rs.getInt(10));
       obj_eval_estu.setMat_peri_matp_paralelo(rs.getString(11));
       obj_eval_estu.setJor_codigo(rs.getInt(12));
       obj_eval_estu.setJor_descripcion(rs.getString(13));
       obj_eval_estu.setPer_identificacion(rs.getString(14));
       obj_eval_estu.setPer_primerapellido(rs.getString(15));
       obj_eval_estu.setPer_segundoapellido(rs.getString(16));
       obj_eval_estu.setPer_primernombre(rs.getString(17));
       obj_eval_estu.setPer_segundonombre(rs.getString(18));
       obj_eval_estu.setPer_correo(rs.getString(19));
       obj_eval_estu.setPer_celular(rs.getString(20));
        obj_eval_estu.setMatp_profesor(rs.getInt(21));
        obj_eval_estu.setNom_ape_estu(rs.getString(15)+" "+rs.getString(16)+" "+rs.getString(17)+" "+ rs.getString(18));
    //   obj_eval_estu.setnom_ape_profesor(rs.getString(22));
      // obj_eval_estu.setcedula_profesor(rs.getString(23));

        listado_eval_estu.add(obj_eval_estu);
            }
         } catch (Exception e) {
         }
       obj_Cone.Cerrar_Base();
      completa_profesor();
      
      return bandera;
     }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////  
    
     //nueva funcion fin /*********************************
    
     public boolean cargar_eval_profe(String est_cedula)
     {   
         boolean bandera=true; 
         listado_eval_estu.clear();
     Cls_Conexion_base_academico obj_Cone=new Cls_Conexion_base_academico();
     obj_Cone.Conectar_Base();
    
     String consulta;

     
     
     consulta="SELECT \n" +
"per_codigo,per_fechainicio,per_fechafin,car_codigo,\n" +
"car_descripcion,alum_materia,alum_estado,mat_ciclo,\n" +
"mat_nombre,mat_codigo,matp_paralelo,jor_codigo,\n" +
"jor_descripcion,per_identificacion,per_primerapellido,per_segundoapellido,\n" +
"per_primernombre,per_segundonombre,per_correo,per_celular,matp_profesor\n" +
"FROM  valumnos_ed where per_identificacion = '"+est_cedula+"' and per_codigo BETWEEN '"+perio_desde_fenix+"' AND '"+perio_hasta_fenix+"'  and mat_nombre NOT LIKE 'PTI%'  and mat_nombre NOT LIKE 'FASE%' ";
    
     
     
      ResultSet rs= obj_Cone.consultar(consulta);
     try {
        while (rs.next()) {
            bandera=false;
           datos_eval_est  obj_eval_estu=new datos_eval_est();

       obj_eval_estu.setPeriodo_codigo(rs.getInt(1));
       obj_eval_estu.setPeriodo_fechainicio(rs.getDate(2));
       obj_eval_estu.setPeriodo_fechafin(rs.getDate(3));
        obj_eval_estu.setCar_codigo(rs.getInt(4));
        obj_eval_estu.setCar_descripcion(rs.getString(5));
        obj_eval_estu.setAlum_materia_cod(rs.getString(6));
        obj_eval_estu.setAlum_estado(rs.getString(7));
       obj_eval_estu.setMat_ciclo(rs.getString(8));
        obj_eval_estu.setMat_nombre(rs.getString(9));
       obj_eval_estu.setMat_peri_matp_numero(rs.getInt(10));
       obj_eval_estu.setMat_peri_matp_paralelo(rs.getString(11));
       obj_eval_estu.setJor_codigo(rs.getInt(12));
       obj_eval_estu.setJor_descripcion(rs.getString(13));
       obj_eval_estu.setPer_identificacion(rs.getString(14));
       obj_eval_estu.setPer_primerapellido(rs.getString(15));
       obj_eval_estu.setPer_segundoapellido(rs.getString(16));
       obj_eval_estu.setPer_primernombre(rs.getString(17));
       obj_eval_estu.setPer_segundonombre(rs.getString(18));
       obj_eval_estu.setPer_correo(rs.getString(19));
       obj_eval_estu.setPer_celular(rs.getString(20));
        obj_eval_estu.setMatp_profesor(rs.getInt(21));
        obj_eval_estu.setNom_ape_estu(rs.getString(15)+" "+rs.getString(16)+" "+rs.getString(17)+" "+ rs.getString(18));
    //   obj_eval_estu.setnom_ape_profesor(rs.getString(22));
      // obj_eval_estu.setcedula_profesor(rs.getString(23));

        listado_eval_estu.add(obj_eval_estu);
            }
         } catch (Exception e) {
         }
       obj_Cone.Cerrar_Base();
      completa_profesor();
      
      return bandera;
     }
    
     /// funcion que completa el nombres y cedula del profesor
     private void completa_profesor()
     {
         
            String cedula;
            String ape1;
            String ape2;
            String nom1;
            String nom2;
            int cod_profe;
         for (int i = 0;i< listado_eval_estu.size() ; i++) {
             cod_profe=listado_eval_estu.get(i).getMatp_profesor();
            cedula= obj_colec_profe.map_eval_profe.get(cod_profe).getPer_identificacion();
            ape1= obj_colec_profe.map_eval_profe.get(cod_profe).getPer_primerapellido();
            ape2= obj_colec_profe.map_eval_profe.get(cod_profe).getPer_segundoapellido();
            nom1= obj_colec_profe.map_eval_profe.get(cod_profe).getPer_primernombre();
            nom2= obj_colec_profe.map_eval_profe.get(cod_profe).getPer_segundonombre();
            listado_eval_estu.get(i).setCedula_profesor(cedula);
            listado_eval_estu.get(i).setNom_ape_profesor(ape1+" "+ape2+" "+ nom1+" "+nom2);  
         }
     
     }
  
     
    
}
