/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import conexiones.Cls_Conexion_Posgres;
import java.util.ArrayList;
import modelo.periodos_carrera;
import conexiones.Cls_Conexion_base_academico;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import modelo.unidad_organi_docente;
/**
 *
 * @author Fabian
 */
public class coleccion_perio_carrera {
    
    public ArrayList<periodos_carrera> lis_peri_mate=new ArrayList<>();
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
    
      Map<Integer, periodos_carrera> map_periodos_carrera = new HashMap<Integer, periodos_carrera>();


    public ArrayList<periodos_carrera> getLis_peri_mate() {
        return lis_peri_mate;
    }

    public void setLis_peri_mate(ArrayList<periodos_carrera> lis_peri_mate) {
        this.lis_peri_mate = lis_peri_mate;
    }

    public Map<Integer, periodos_carrera> getMap_periodos_carrera() {
        return map_periodos_carrera;
    }

    public void setMap_periodos_carrera(Map<Integer, periodos_carrera> map_periodos_carrera) {
        this.map_periodos_carrera = map_periodos_carrera;
    }
    
    
    
    
    public coleccion_perio_carrera()
    {
         periodo_actual_eval();
    cargar_peir_mat();
   
    
    }
    
    
    
    
    ////////////*************************///
    
   int perio_desde_fenix=0;
   int perio_hasta_fenix=0;
  String perio_periodos_aevaluar="";
 
    
   ////*******************************////
     public int periodo_actual_eval()
   {
       int num=0;
        obj_Cone.Conectar_Base();
        String Consulta="SELECT perio_cod, perio_nom, perio_desc, perio_activo, perio_desde_fenix, perio_hasta_fenix, perio_pediodos_aevaluar \n" +
"FROM public.periodos_evalaucion where perio_activo=true";
         ResultSet rs= obj_Cone.consultar(Consulta);
        try {
           while (rs.next())
            {
              num=rs.getInt(1);
               perio_desde_fenix = rs.getInt(5);
               perio_hasta_fenix=rs.getInt(6);
              perio_periodos_aevaluar=rs.getString(7);
               
            }
       } 
        catch (Exception e) 
        {
       }
   
        return  num;
   }   
    ////*******************************////
    
    
    
    private void cargar_peir_mat()
    {
        //periodo_actual_eval();
        Cls_Conexion_base_academico conection=new Cls_Conexion_base_academico();
        conection.Conectar_Base();
        //combio de consulta 06/11/2019
        // ojo la carrere no se esta llenado deacurado alo requerido
        String SQL;
        if(perio_periodos_aevaluar == "")
        {
        SQL="SELECT  per_codigo,per_fechainicio,per_fechafin, car_descripcion,car_codigo,car_id from vperiodos_ed where   per_codigo between  '"+perio_desde_fenix+"' AND '"+perio_hasta_fenix+"' or per_codigo =1   ";    
        }else 
        {
        SQL="SELECT  per_codigo,per_fechainicio,per_fechafin, car_descripcion,car_codigo,car_id from vperiodos_ed where   per_codigo in ("+perio_periodos_aevaluar+")   "; 
        }
        
        ResultSet data= conection.consultar(SQL);
        try {
            while(data.next())
            {
                periodos_carrera obj_per_mate=new periodos_carrera();
                
                obj_per_mate.setCod_periodo(data.getInt(1));
                obj_per_mate.setFech_ini(data.getDate(2));
                 obj_per_mate.setFecha_fin(data.getDate(3));
                 obj_per_mate.setNom_carrera(data.getString(4));
                 obj_per_mate.setCar_codigo(data.getInt(5));
                 obj_per_mate.setCar_id(data.getString(6));
                 lis_peri_mate.add(obj_per_mate);
                 map_periodos_carrera.put(data.getInt(1), obj_per_mate);

            }
        } catch (Exception e) {
        }
    
    
    conection.Cerrar_Base();
    }
    
    
    // Cambio *****************************************
   // ******************************************
    public  void lista_carrreras_(int carre_cod)
    {
      //  periodo_actual_eval();
       lis_peri_mate.clear();
        Cls_Conexion_base_academico conection=new Cls_Conexion_base_academico();
        conection.Conectar_Base();
        String scrip;
        if(perio_periodos_aevaluar=="")
        {
       scrip="SELECT  per_codigo,per_fechainicio,per_fechafin, car_descripcion,car_codigo,car_id \n" +
        "from vperiodos_ed  where    per_codigo between  '"+perio_desde_fenix+"' AND '"+perio_hasta_fenix+"'  AND  car_codigo = '"+carre_cod+"' ";
        } else
        {
        scrip="SELECT  per_codigo,per_fechainicio,per_fechafin, car_descripcion,car_codigo,car_id \n" +
              "from vperiodos_ed  where    per_codigo in ("+perio_periodos_aevaluar+")  AND car_codigo =  '"+carre_cod+"'";
        }
      //scrip="SELECT  per_codigo,per_fechainicio,per_fechafin, car_descripcion,car_codigo,car_id \n" +
      // "from vperiodos_ed  where    per_codigo between 1 and 2  AND  car_codigo ='"+carre_cod+"' ";
        
        
        ResultSet data= conection.consultar(scrip);
        
        try {
            while(data.next())
            {
                periodos_carrera obj_per_mate=new periodos_carrera();
                
                obj_per_mate.setCod_periodo(data.getInt(1));
                obj_per_mate.setFech_ini(data.getDate(2));
                 obj_per_mate.setFecha_fin(data.getDate(3));
                 obj_per_mate.setNom_carrera(data.getString(4));
                 obj_per_mate.setCar_codigo(data.getInt(5));
                 obj_per_mate.setCar_id(data.getString(6));
                 lis_peri_mate.add(obj_per_mate);

            }
        } catch (Exception e) {
        }
    
    
    conection.Cerrar_Base();
    }
    
    
    
}
