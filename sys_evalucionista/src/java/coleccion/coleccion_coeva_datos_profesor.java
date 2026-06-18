/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;
import java.util.ArrayList;
import modelo.datos_eval_profe;
import conexiones.Cls_Conexion_base_academico;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import modelo.unidad_organi;
import conexiones.Cls_Conexion_Posgres;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Fabian
 */
public class coleccion_coeva_datos_profesor {
    Cls_Conexion_base_academico obj_conexion=new Cls_Conexion_base_academico();
    Cls_Conexion_Posgres obj_conex_eval=new Cls_Conexion_Posgres();

    public ArrayList<datos_eval_profe> lis_peri_mate=new ArrayList<>();
    public ArrayList<datos_eval_profe> lis_peri_mate_coeval=new ArrayList<>();
      public ArrayList<datos_eval_profe> lista_todos_docentes=new ArrayList<>();
       

    public ArrayList<datos_eval_profe> getLis_peri_mate() {
        return lis_peri_mate;
    }
    
      Map<Integer, datos_eval_profe> map__datos_eval_profe = new HashMap<Integer, datos_eval_profe>();

    public ArrayList<datos_eval_profe> getLista_todos_docentes() {
        return lista_todos_docentes;
    }

    public void setLista_todos_docentes(ArrayList<datos_eval_profe> lista_todos_docentes) {
        this.lista_todos_docentes = lista_todos_docentes;
    }

      
      
    public Map<Integer, datos_eval_profe> getMap__datos_eval_profe() {
        return map__datos_eval_profe;
    }

    public void setMap__datos_eval_profe(Map<Integer, datos_eval_profe> map__datos_eval_profe) {
        this.map__datos_eval_profe = map__datos_eval_profe;
    }

    public void setLis_peri_mate(ArrayList<datos_eval_profe> lis_peri_mate) {
        this.lis_peri_mate = lis_peri_mate;
    }

    public ArrayList<datos_eval_profe> getLis_peri_mate_coeval() {
        return lis_peri_mate_coeval;
    }

    public void setLis_peri_mate_coeval(ArrayList<datos_eval_profe> lis_peri_mate_coeval) {
        this.lis_peri_mate_coeval = lis_peri_mate_coeval;
    }
    
     ///cambiar para la proxima periodo

     public void cargar_profe_carrera(int id_periodo)
     {
//         if (id_periodo==15)
//         {
//         id_periodo=18;
//         }
         
      lis_peri_mate.clear();

         obj_conexion.Conectar_Base();
         
         //cambio de consulta 11/11/2019
         String consulta;
       /*  consulta="Select DISTINCT (matp_profesor) , per_primerapellido, per_segundoapellido,  \n" +
"per_primernombre, per_segundonombre, matp_periodolectivo, matp_profesor,per_identificacion,car_codigo  \n" +
"from personas, profesores,materiaperiodos,materias,carreras \n" +
"where personas.per_codigo= profesores.pro_persona and  \n" +
"materiaperiodos.matp_profesor=profesores.pro_codigo and materiaperiodos.matp_materia=materias.mat_codigo  \n" +
"and carreras.car_codigo= materias.mat_carrera   \n" +
"and  matp_periodolectivo = '"+id_periodo+"'";
         */
         
         
consulta="Select  DISTINCT (matp_profesor), vdocentes_ed.per_primerapellido, vdocentes_ed.per_segundoapellido,  \n" +
"vdocentes_ed.per_primernombre, vdocentes_ed.per_segundonombre, per_codigo as matp_periodolectivo, \n" +
"matp_profesor, per_codigo as per_identificacion,  car_codigo  \n" +
"\n" +
"from vdocentes_ed, valumnos_ed \n" +
"where  per_codigo='"+id_periodo+"'  and pro_codigo=matp_profesor\n" +
"order by vdocentes_ed.per_primerapellido";
         
         
         ResultSet dato=obj_conexion.consultar(consulta);
         try {
           while(dato.next())
     {
         datos_eval_profe obj_prefesor=new datos_eval_profe();
         
         obj_prefesor.setProfe_codigo(dato.getInt(1));
         obj_prefesor.setPer_primerapellido(dato.getString(2));
         obj_prefesor.setPer_segundoapellido(dato.getString(3));
         obj_prefesor.setPer_primernombre(dato.getString(4));
         obj_prefesor.setPer_segundonombre(dato.getString(5));
         obj_prefesor.setPer_identificacion(dato.getString(8));
         obj_prefesor.setCar_codigo(dato.getInt(9));
         obj_prefesor.setApes_noms(dato.getString(2)+" "+dato.getString(3)+" "+dato.getString(4)+" "+dato.getString(5));
         obj_prefesor.setTipo_copmo_cod(7);
         
         lis_peri_mate.add(obj_prefesor);
        map__datos_eval_profe.put(dato.getInt(1), obj_prefesor); 
        
     }  
         } catch (Exception e) {
         }
        obj_conexion.Cerrar_Base();
     }
     
     public void cargar_profe_todos()
     {
     lis_peri_mate.clear();
       map__datos_eval_profe.clear();
         
        // PRUEBAS 29/10/2019 OK
         obj_conexion.Conectar_Base();
         
         
         String consulta="Select DISTINCT (pro_codigo) as matp_profesor, per_primerapellido, per_segundoapellido, \n" +
"per_primernombre, per_segundonombre,  '0'as matp_periodolectivo,pro_codigo as matp_profesor, per_identificacion\n" +
"from personas, profesores,materias,carreras\n" +
"where personas.per_codigo= profesores.pro_persona \n" +
"and carreras.car_codigo= materias.mat_carrera order by per_primerapellido ";
         
         consulta="Select DISTINCT (pro_codigo) as matp_profesor, per_primerapellido, per_segundoapellido, \n" +
"per_primernombre, per_segundonombre,  '0'as matp_periodolectivo,pro_codigo as matp_profesor, per_identificacion\n" +
"from vdocentes_ed  order by per_primerapellido  ";
         
         
         ResultSet dato=obj_conexion.consultar(consulta);
         try {
           while(dato.next())
     {
         datos_eval_profe obj_prefesor=new datos_eval_profe();
         obj_prefesor.setProfe_codigo(dato.getInt(1));
         obj_prefesor.setPer_primerapellido(dato.getString(2));
         obj_prefesor.setPer_segundoapellido(dato.getString(3));
         obj_prefesor.setPer_primernombre(dato.getString(4));
         obj_prefesor.setPer_segundonombre(dato.getString(5));
         obj_prefesor.setApes_noms(dato.getString(2) +" "+ dato.getString(3)+" "+dato.getString(4) +" "+dato.getString(5));
         obj_prefesor.setPer_identificacion(dato.getString(8));
         lis_peri_mate.add(obj_prefesor);
         map__datos_eval_profe.put(dato.getInt(1), obj_prefesor);
     
     }  
         } catch (Exception e) {
             int a=0;
         }
            obj_conexion.Cerrar_Base();
     
     }
     
     
   public void cargar_profe_carrera()
     {
      lis_peri_mate.clear();
       map__datos_eval_profe.clear();
         
        
         obj_conexion.Conectar_Base();
         ResultSet dato=obj_conexion.consultar("Select DISTINCT (matp_profesor) , per_primerapellido, per_segundoapellido,  \n" +
"per_primernombre, per_segundonombre,  '0'as matp_periodolectivo, matp_profesor \n" +
"from personas, profesores,materiaperiodos,materias,carreras \n" +
"where personas.per_codigo= profesores.pro_persona and  \n" +
"materiaperiodos.matp_profesor=profesores.pro_codigo and materiaperiodos.matp_materia=materias.mat_codigo  \n" +
"and carreras.car_codigo= materias.mat_carrera order by matp_profesor   ");
         try {
           while(dato.next())
     {
         datos_eval_profe obj_prefesor=new datos_eval_profe();
         
         obj_prefesor.setProfe_codigo(dato.getInt(1));
         obj_prefesor.setPer_primerapellido(dato.getString(2));
         obj_prefesor.setPer_segundoapellido(dato.getString(3));
         obj_prefesor.setPer_primernombre(dato.getString(4));
         obj_prefesor.setPer_segundonombre(dato.getString(5));
         lis_peri_mate.add(obj_prefesor);
         map__datos_eval_profe.put(dato.getInt(1), obj_prefesor);
     
     }  
         } catch (Exception e) {
             int a=0;
         }

     obj_conexion.Cerrar_Base();
     }  
   
   ///  aqui esta
   
     public void lista_miembro_actividad(int Unidad_orga_cod,int proyec_cod)
        {
            String consulta="";
            boolean ban=false;
           lis_peri_mate_coeval.clear();
            obj_conex_eval.Conectar_Base();
            ResultSet rs;
        if (Unidad_orga_cod==36)
        {
consulta="select activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo, activ_horas, designa_actividades.perio_cod, compo_cod \n" +
"from designa_actividades,unidad_organi where  designa_actividades.direccio_gestion_cod= unidad_orga_cod \n" +
"and   38=direccio_gestion_cod and designa_actividades.perio_cod='"+periodo_actual()+"'";   
        }        
        else
        {
             if (Unidad_orga_cod==10)
        {
            
            ban=true;
consulta="select activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo, activ_horas, designa_actividades.perio_cod, compo_cod, proyec_nom \n" +
"from designa_actividades,unidad_organi,proyectos \n" +
"where  to_number(designa_actividades.activ_tipo,'99') = proyec_cod  and designa_actividades.direccio_gestion_cod= unidad_orga_cod \n" +
"and   direccio_gestion_cod in (select unidad_orga_cod from unidad_organi where unidad_orga_ref_nivel= '"+Unidad_orga_cod+"')and designa_actividades.perio_cod='"+periodo_actual()+"' ";
        }
             else 
             {
                 
                 //designa_actividades.profe_cedula PRUEBA 29/10/2019 OK
                 //cambi de datos por que no se muestran los datos de las nuevas jefaturas
        consulta="select activ_cod, direccio_gestion_cod, profe_cod, designa_actividades.profe_cedula, activ_tipo, activ_horas, unidad_organi.perio_cod, compo_cod, proyec_nom \n" +
"from designa_actividades,unidad_organi,proyectos \n" +
"where  to_number(designa_actividades.activ_tipo,'99') = proyec_cod  and designa_actividades.direccio_gestion_cod= unidad_orga_cod \n" +
"and   direccio_gestion_cod in (select unidad_orga_cod from unidad_organi where unidad_orga_ref_nivel= '"+Unidad_orga_cod+"') and activ_tipo='"+proyec_cod+"' and designa_actividades.perio_cod='"+periodo_actual()+"' ";

         // El cambio se realiso aqui   
             }
        
        }   
   rs =  obj_conex_eval.consultar(consulta);
   int aux_codigo=88888888;
            try {
                while(rs.next())
                {
                    int num =rs.getInt(3);
                    
                    if (num  != 164)
                   {   
                 datos_eval_profe obj_prefesor=new datos_eval_profe();
                 obj_prefesor.setProfe_codigo(rs.getInt(3));
                
                 obj_prefesor.setTipo_copmo_cod(rs.getInt(8));
                 obj_prefesor.setProyecto_cod(rs.getInt(5));
                 
                  if (aux_codigo != rs.getInt(3))
                 {
                  
                 lis_peri_mate_coeval.add(obj_prefesor);
                 }
                aux_codigo=rs.getInt(3);
                  
                 }
                }
            } catch (Exception e) {
               int a=20;          
            }
            
        if(ban)
        {
            
            for (int i = 0; i < lis_peri_mate_coeval.size(); i++) {
                
               int cod_profe= lis_peri_mate_coeval.get(i).getProfe_codigo();
                
                for (int j = i+1; j < lis_peri_mate_coeval.size(); j++) {
                    
               int cod_profe1= lis_peri_mate_coeval.get(j).getProfe_codigo();
                    if (lis_peri_mate_coeval.get(i).getProfe_codigo()==lis_peri_mate_coeval.get(j).getProfe_codigo())
                    {
                        lis_peri_mate_coeval.remove(j);
                    }
                }
                
            }
            
        }
            
           
               obj_conex_eval.Cerrar_Base();
        
       
        }
   

   
      public void lista_profes_actividad(int Unidad_orga_cod,int proyec_cod)
        {
            
            String consulta="";
           lis_peri_mate_coeval.clear();
           
            ResultSet rs;
        if (Unidad_orga_cod==36)
        {
       consulta="select activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo, activ_horas, designa_actividades.perio_cod, compo_cod \n" +
"from designa_actividades,unidad_organi where  designa_actividades.direccio_gestion_cod= unidad_orga_cod \n" +
"and   38=direccio_gestion_cod  and designa_actividades.perio_cod= '"+periodo_actual()+"'";
                   
            
        }else
        {
            consulta="Select  designa_actividades.activ_cod, direccio_gestion_cod, profe_cod,profe_cedula,activ_tipo,activ_horas,designa_actividades.perio_cod, componetes.compo_cod,  proyec_nom,unidad_orga_nom,tipo_componente.tipo_compo_cod,tipo_componente.tipo_compo_des,compo_nom, compo_des \n" +
"from unidad_organi, designa_actividades,tipo_componente, componetes,proyectos \n" +
"where unidad_organi.unidad_orga_cod =designa_actividades.direccio_gestion_cod and componetes.tipo_compo_cod=unidad_organi.tipo_compo_cod  \n" +
"and  unidad_organi.tipo_compo_cod=tipo_componente.tipo_compo_cod and tipo_evalua_cod=3 \n" +
"and to_number(designa_actividades.activ_tipo,'99') = proyec_cod  and designa_actividades.direccio_gestion_cod= unidad_orga_cod \n" +
"and   (select unidad_orga_cod from unidad_organi where unidad_orga_ref_nivel= '"+Unidad_orga_cod+"'and unidad_orga_ref_prin=false)=direccio_gestion_cod and activ_tipo='"+proyec_cod+"' and designa_actividades.perio_cod= '"+periodo_actual()+"' ";
            
         // aqui se tiene el cambio ///
            
            
//            rs=  obj_conex_eval.consultar("select activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo, activ_horas, perio_cod, compo_cod \n" +
//"from designa_actividades,unidad_organi where  designa_actividades.direccio_gestion_cod= unidad_orga_cod \n" +
//"and   (select unidad_orga_cod from unidad_organi where unidad_orga_ref_nivel= '"+Unidad_orga_cod+"')=direccio_gestion_cod");
//   
            
            }
//ResultSet rs=  obj_conex_eval.consultar("select * from designa_actividades where  (select unidad_orga_cod from unidad_organi where unidad_orga_ref_nivel= '"+Unidad_orga_cod+"')=direccio_gestion_cod");
//           
//          ResultSet rs=  obj_conex_eval.consultar("select activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo, \n" +
//"       activ_horas, perio_cod,compo_cod from unidad_organi,designa_actividades \n" +
//"       where unidad_orga_ref_nivel= '"+Unidad_orga_cod+"' and direccio_gestion_cod=unidad_orga_cod");
         obj_conex_eval.Conectar_Base(); 
        rs=obj_conex_eval.consultar(consulta);
            try {
                while(rs.next())
                {
                 datos_eval_profe obj_prefesor=new datos_eval_profe();
                 obj_prefesor.setProfe_codigo(rs.getInt(3));
                 obj_prefesor.setTipo_copmo_cod(rs.getInt(8));
                 obj_prefesor.setProyecto_cod(rs.getInt(5));
                 
                 lis_peri_mate_coeval.add(obj_prefesor);
                }
            } catch (Exception e) {
               int a=20;          
            }
            
           
               obj_conex_eval.Cerrar_Base();
        
        }
      
      public String  borrar(int unidad_orga_cod,int compo_cod, int perio_cod, int car_cod)
      { String Mensaje="";
      
     String  SQL="DELETE FROM public.grup_de_eval\n" +
        " WHERE  unidad_orga_cod='"+unidad_orga_cod+"' and compo_cod='"+compo_cod+"' and perio_cod='"+perio_cod+"' and cod_car='"+car_cod+"';";
      
       obj_conex_eval.Conectar_Base();
        if (obj_conex_eval.ejecutar_sql(SQL).equals(""))
        {
            Mensaje="Actualizado";
        }
        obj_conex_eval.Cerrar_Base();
        return Mensaje;
      }
      
      
      public void grabar_coevalaucio( int perio_cod, String prof_ced_evaluador, String prof_nom_ape_evaluador, 
      String prof_ced_evaluado,String prof_nom_ape_evaluado, int compo_cod,int  profe_evaluador_cod, int profe_evaluado_cod, int unidad_orga_cod,int cod_car)
      {
      if (unidad_orga_cod==36)
      {
          unidad_orga_cod=38;
      }
          
          
 String SQL="INSERT INTO public.grup_de_eval(  perio_cod, perio_fechini, \n" +
"   perio_fechfin, prof_ced_evaluador, prof_nom_ape_evaluador, prof_ced_evaluado, \n" +
"   prof_nom_ape_evaluado, compo_cod, profe_evaluador_cod, profe_evaluado_cod,unidad_orga_cod,cod_car)\n" +
"   VALUES ( '"+perio_cod+"', '01-04-2019', \n" +
"   '01-04-2019', '"+prof_ced_evaluador+"','"+ prof_nom_ape_evaluador+"', '"+prof_ced_evaluado+"', \n" +
"   '"+prof_nom_ape_evaluado+"', '"+compo_cod+"', '"+profe_evaluador_cod+"', '"+profe_evaluado_cod+"','"+unidad_orga_cod+"','"+cod_car+"' );";
 
 obj_conex_eval.Conectar_Base();
 obj_conex_eval.ejecutar_sql(SQL);
 obj_conex_eval.Cerrar_Base();
      
      }
      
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
              num=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
   obj_Cone.Cerrar_Base();
        return  num;
   }
    
    
}
