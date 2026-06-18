/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import modelo.coeevaluador_evaluado;
import conexiones.*;
import java.sql.ResultSet;



/**
 *
 * @author Fabian
 */
public class coleccion_coeevaluador_evaluado {
    int profe_evaluador_cod; 
    String prof_nom_ape_evaluador;
    String prof_nom_ape_evaluado;
    int profe_evaluado_cod;
    int evluado_compo_cod;
    int Unidad_orga_cod;
    int tipo_compo_cod;
    String Unidad_orga_nom;
    int proyect_cod_cod_car;
    String proyect_nom;
    //Conexión a las diferentes bases de datos
    conexiones.Cls_Conexion_base_academico conec_acade=new Cls_Conexion_base_academico();
    conexiones.Cls_Conexion_Posgres conec_eval=new Cls_Conexion_Posgres();
    // array de datos
    public ArrayList<coeevaluador_evaluado> lis_coeval_evaluado=new ArrayList<>();
      Map<Integer, coeevaluador_evaluado> map_coeval_evaluado =new HashMap<Integer, coeevaluador_evaluado>();

    public ArrayList<coeevaluador_evaluado> getLis_coeval_evaluado() {
        return lis_coeval_evaluado;
    }

    public void setLis_coeval_evaluado(ArrayList<coeevaluador_evaluado> lis_coeval_evaluado) {
        this.lis_coeval_evaluado = lis_coeval_evaluado;
    }

    public Map<Integer, coeevaluador_evaluado> getMap_coeval_evaluado() {
        return map_coeval_evaluado;
    }

    public void setMap_coeval_evaluado(Map<Integer, coeevaluador_evaluado> map_coeval_evaluado) {
        this.map_coeval_evaluado = map_coeval_evaluado;
    }
      
    
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
      public void lista_evaluados(int profe_evaluador_cod)        
      { 
        contador=-1;
        
        String consulta="SELECT grup_de_eval.profe_evaluador_cod, \n" +
    "grup_de_eval.prof_nom_ape_evaluador,grup_de_eval.profe_evaluado_cod,\n" +
    "grup_de_eval.prof_nom_ape_evaluado,\n" +
    "proyectos.proyec_nom,grup_de_eval.cod_car, grup_de_eval.unidad_orga_cod,grup_de_eval.compo_cod,unidad_orga_nom, unidad_organi.tipo_compo_cod \n" +
    "FROM \n" +
    "public.proyectos,\n" +
    "public.grup_de_eval,\n" +
    "unidad_organi\n" +
    "where grup_de_eval.profe_evaluador_cod='"+profe_evaluador_cod+"' and unidad_organi.unidad_orga_cod=grup_de_eval.unidad_orga_cod and grup_de_eval.perio_cod='"+periodo_actual()+"' and  \n" +
    "public.grup_de_eval.cod_car=  proyectos.proyec_cod order by proyectos.proyec_nom,grup_de_eval.prof_nom_ape_evaluado ASC ";
        conec_eval.Conectar_Base();
        ResultSet datos=conec_eval.consultar(consulta);

  try {
       while(datos.next())
     {  
    this.profe_evaluador_cod=datos.getInt(1);
    prof_nom_ape_evaluador=datos.getString(2);   
    profe_evaluado_cod=datos.getInt(3);
     prof_nom_ape_evaluado=datos.getString(4);
     this.proyect_nom=datos.getString(5);
     proyect_cod_cod_car=datos.getInt(6);    
    Unidad_orga_cod=datos.getInt(7);
     evluado_compo_cod=datos.getInt(8);
      this.Unidad_orga_nom=datos.getString(9);
      tipo_compo_cod=datos.getInt(10);
         
         lista_evaluado() ;
        
         
     }    
       } catch (Exception e) 
       {
           
           
       }
    conec_eval.Cerrar_Base();

      }
      
      int contador;
      
      public void lista_evaluado() 
      {
         
          boolean ban=true;
          conec_eval.Conectar_Base();
          
          //aqui sale el dato de preguntas
          
          String consulta="SELECT \n" +
"  DISTINCT (public.proyectos.proyec_cod),\n" +
"  evaluacion_directivo.profe_cod,\n" +
"  evaluacion_directivo.profe_nom,\n" +
"  proyectos.proyec_nom,\n" +
"  acti_codigo,\n" +
"  preguntas_act \n" +
"FROM \n" +
"  actividades,\n" +
"  public.proyectos, \n" +
"  public.evaluacion_directivo,  unidad_organi\n" +
"WHERE \n" +
"evaluacion_directivo.proyec_cod=proyectos.proyec_cod and \n" +
"actividades.cod_actividades=acti_codigo and \n" +
"  evaluacion_directivo.profe_cod='"+ profe_evaluado_cod+"' and evaluacion_directivo.proyec_cod = '"+proyect_cod_cod_car+"' "
        + "and unidad_organi.unidad_orga_cod=evaluacion_directivo.direccion_gestion_cod\n" +
"and unidad_orga_ref_prin <> 'true'  and unidad_organi.unidad_orga_cod<>41 order by proyec_cod";
          
          
        ResultSet datos=conec_eval.consultar(consulta);
        try {
       while(datos.next())
     {  
        
        ban=false;
        contador++;
         sacar_pregunta_codigo(evluado_compo_cod, datos.getInt(5));
        
         coeevaluador_evaluado obj_evaluador_evaluado=new coeevaluador_evaluado(); 
         obj_evaluador_evaluado.setProfe_evaluador_cod(profe_evaluador_cod);
         obj_evaluador_evaluado.setProfe_nom_ape_evaluador(prof_nom_ape_evaluador);
         obj_evaluador_evaluado.setProfe_evaluado_cod(datos.getInt(2));
         obj_evaluador_evaluado.setProfe_nom_ape_evaluado(datos.getString(3));
         obj_evaluador_evaluado.setProyect_nom(datos.getString(4));
         //obj_evaluador_evaluado.setActi_cod(datos.getInt(5));
        // obj_evaluador_evaluado.setActi_pregunta(datos.getString(6));
        
           obj_evaluador_evaluado.setActi_cod(cod_Activ_pregunta);
        obj_evaluador_evaluado.setActi_pregunta(Pregunta_Activ);
        
         obj_evaluador_evaluado.setCod_car_proyec_cod(proyect_cod_cod_car);
         obj_evaluador_evaluado.setUnidad_orga_cod(Unidad_orga_cod);
         obj_evaluador_evaluado.setCompo_cod(evluado_compo_cod);
         obj_evaluador_evaluado.setSecuencia(contador);
         obj_evaluador_evaluado.setUnidad_orga_nom(Unidad_orga_nom);
         obj_evaluador_evaluado.setTipo_compo_cod(tipo_compo_cod);
          lis_coeval_evaluado.add(obj_evaluador_evaluado);
          map_coeval_evaluado.put(contador, obj_evaluador_evaluado);
     }   
       } catch (Exception e) 
       {
     
       }
        
        if (ban)
        {
            contador++;
           
            
         coeevaluador_evaluado obj_evaluador_evaluado=new coeevaluador_evaluado(); 
         obj_evaluador_evaluado.setProfe_evaluador_cod(profe_evaluador_cod);
         obj_evaluador_evaluado.setProfe_nom_ape_evaluador(prof_nom_ape_evaluador);
         obj_evaluador_evaluado.setProfe_evaluado_cod(profe_evaluado_cod);
         obj_evaluador_evaluado.setProfe_nom_ape_evaluado(prof_nom_ape_evaluado);
         obj_evaluador_evaluado.setProyect_nom(this.proyect_nom);
         obj_evaluador_evaluado.setCod_car_proyec_cod(proyect_cod_cod_car);
         obj_evaluador_evaluado.setActi_cod(0);
         obj_evaluador_evaluado.setActi_pregunta("DOCENCIA");
         obj_evaluador_evaluado.setUnidad_orga_cod(Unidad_orga_cod);
         obj_evaluador_evaluado.setCompo_cod(evluado_compo_cod);
          obj_evaluador_evaluado.setUnidad_orga_nom(Unidad_orga_nom);
           obj_evaluador_evaluado.setTipo_compo_cod(tipo_compo_cod);
          obj_evaluador_evaluado.setSecuencia(contador);
          lis_coeval_evaluado.add(obj_evaluador_evaluado);
           map_coeval_evaluado.put(contador, obj_evaluador_evaluado);
        }
      
        conec_eval.Cerrar_Base();
        
        
      
      }
      /////
      /////\
      /////
      int cod_Activ_pregunta;
      String Pregunta_Activ;
      public void sacar_pregunta_codigo(int compo_cod, int Cod_preg_admin )
      {
      String consulta="SELECT cod_actividades, preguntas_act   FROM public.actividades    WHERE compo_cod='"+compo_cod+"' AND hereda_actividades = '"+Cod_preg_admin+"'";
      
      ResultSet datos=conec_eval.consultar(consulta);
          try {
             while(datos.next())
            {  this.cod_Activ_pregunta=datos.getInt(1);
               this.Pregunta_Activ=datos.getString(2);
            }  
          } catch (Exception e) {
          }
      
      }      
              
      
      
      
      
      ///////////////////////// evlaucion direcivos////////////////////////////
      
      
      
      
      
      
     public void lista_de_docent_evalaudos(int tipo_carrera_comicion,int profe_cod, int proyec_cod, int unidad_orga_ref_nivel ) 
      {
      
          if (tipo_carrera_comicion==1)
          {
          lista_directivos_evaluados_carreras(profe_cod,  proyec_cod );
          }else 
          {
          lista_directivos_evaluados_comision( profe_cod, unidad_orga_ref_nivel, proyec_cod ); 
          }
          
      
      }
      
      public void lista_directivos_evaluados_comision(int profe_cod, int unidad_orga_ref_nivel, int proyec_cod )        
      { 
        contador=-1;
        conec_eval.Conectar_Base();
      String SQL="Select \n" +
"profe_cod, direccio_gestion_cod as Unidad_orga_cod, unidad_orga_nom,\n" +
" componetes.tipo_compo_cod,\n" +
" componetes.compo_cod,\n" +
"tipo_componente.tipo_compo_des,\n" +
"compo_nom, compo_des ,  to_number(designa_actividades.activ_tipo,'99') as proyec_cod, unidad_orga_ref_nivel, proyectos.proyec_nom\n" +
"from \n" +
" unidad_organi,\n" +
" designa_actividades,\n" +
" tipo_componente, \n" +
" componetes,  proyectos\n" +
"where \n" +
"unidad_organi.unidad_orga_cod =designa_actividades.direccio_gestion_cod \n" +
"and componetes.tipo_compo_cod=unidad_organi.tipo_compo_cod  \n" +
"and  unidad_organi.tipo_compo_cod=tipo_componente.tipo_compo_cod and proyectos.proyec_cod=  to_number(designa_actividades.activ_tipo,'99') \n" +
"and componetes.tipo_evalua_cod=3\n" +
"and  profe_cod='"+profe_cod+"' \n" +
"and unidad_orga_ref_nivel='"+unidad_orga_ref_nivel+"'\n" +
"and designa_actividades.activ_tipo = '"+proyec_cod+"'";
      
  ResultSet datos=conec_eval.consultar(SQL);
        
        try {
       while(datos.next())
     {  
    // this.profe_evaluador_cod=datos.getInt(1);
   // prof_nom_ape_evaluador=datos.getString(2);   
    profe_evaluado_cod=datos.getInt(1);
     Unidad_orga_cod=datos.getInt(2);
     this.Unidad_orga_nom=datos.getString(3);
  //   prof_nom_ape_evaluado=datos.getString(4);
  proyect_cod_cod_car=datos.getInt(9); 
     this.proyect_nom=datos.getString(11);
      evluado_compo_cod=7;
      
      tipo_compo_cod=2;
         lista_directivos_evaluado();
        
         
     }    
       } catch (Exception e) 
       {
           
           
       }
    conec_eval.Cerrar_Base();

      }
     
     
      
      
      
      
      
       public void lista_directivos_evaluados_carreras(int profe_evaluador_cod, int proyec_cod )        
      { 
        contador=-1;
        conec_eval.Conectar_Base();
        String SQL="SELECT grup_de_eval.profe_evaluador_cod, \n" +
    "grup_de_eval.prof_nom_ape_evaluador,grup_de_eval.profe_evaluado_cod,\n" +
    "grup_de_eval.prof_nom_ape_evaluado,\n" +
    "proyectos.proyec_nom,grup_de_eval.cod_car, grup_de_eval.unidad_orga_cod,grup_de_eval.compo_cod,unidad_orga_nom, unidad_organi.tipo_compo_cod \n" +
    "FROM \n" +
    "public.proyectos,\n" +
    "public.grup_de_eval,\n" +
    "unidad_organi\n" +
    "where grup_de_eval.profe_evaluado_cod='"+profe_evaluador_cod+"' and unidad_organi.unidad_orga_cod=grup_de_eval.unidad_orga_cod and \n" +
    "public.grup_de_eval.cod_car=  proyectos.proyec_cod and proyectos.proyec_cod = '"+proyec_cod+"'  order by proyectos.proyec_nom,grup_de_eval.prof_nom_ape_evaluado ASC ";
 
        ResultSet datos=conec_eval.consultar(SQL);
        
        try {
       while(datos.next())
     {  
    this.profe_evaluador_cod=datos.getInt(1);
    prof_nom_ape_evaluador=datos.getString(2);   
    profe_evaluado_cod=datos.getInt(3);
     prof_nom_ape_evaluado=datos.getString(4);
     this.proyect_nom=datos.getString(5);
     proyect_cod_cod_car=datos.getInt(6);    
    Unidad_orga_cod=datos.getInt(7);
     evluado_compo_cod=datos.getInt(8);
      this.Unidad_orga_nom=datos.getString(9);
      tipo_compo_cod=datos.getInt(10);
         
         lista_directivos_evaluado();
        
         
     }    
       } catch (Exception e) 
       {
           
           
       }
    conec_eval.Cerrar_Base();

      }
      
    
      
      public void lista_directivos_evaluado() 
      {
         lis_coeval_evaluado.clear();
         map_coeval_evaluado.clear();
          boolean ban=true;
          conec_eval.Conectar_Base();
       String SQL="SELECT \n" +
"  DISTINCT (public.proyectos.proyec_cod),\n" +
"  evaluaciones_docente.profe_cod,\n" +
"  evaluaciones_docente.profe_nom,\n" +
"  proyectos.proyec_nom,\n" +
"  acti_codigo,\n" +
"  preguntas_act \n" +
"FROM \n" +
"  actividades,\n" +
"  public.proyectos, \n" +
"  public.evaluaciones_docente,  unidad_organi\n" +
"WHERE \n" +
"evaluaciones_docente.proyec_cod=proyectos.proyec_cod and \n" +
"actividades.cod_actividades=acti_codigo and \n" +
"  evaluaciones_docente.profe_cod='"+ profe_evaluado_cod+"' and proyectos.proyec_cod = '"+proyect_cod_cod_car+"' "
        + "and unidad_organi.unidad_orga_cod=evaluaciones_docente.direccion_gestion_cod  and  unidad_organi.unidad_orga_cod ='"+Unidad_orga_cod+"'\n" +
" order by proyec_cod";
        
         ResultSet datos=conec_eval.consultar(SQL);
        try {
       while(datos.next())
     {  
        
        ban=false;
        contador++;
        
        
         coeevaluador_evaluado obj_evaluador_evaluado=new coeevaluador_evaluado(); 
        // obj_evaluador_evaluado.setProfe_evaluador_cod(profe_evaluador_cod);
         //obj_evaluador_evaluado.setProfe_nom_ape_evaluador(prof_nom_ape_evaluador);
         obj_evaluador_evaluado.setProfe_evaluado_cod(datos.getInt(2));
         obj_evaluador_evaluado.setProfe_nom_ape_evaluado(datos.getString(3));
         obj_evaluador_evaluado.setProyect_nom(datos.getString(4));
         obj_evaluador_evaluado.setActi_cod(datos.getInt(5));
         obj_evaluador_evaluado.setActi_pregunta(datos.getString(6));
         obj_evaluador_evaluado.setCod_car_proyec_cod(datos.getInt(1));
         obj_evaluador_evaluado.setUnidad_orga_cod(Unidad_orga_cod);
         obj_evaluador_evaluado.setCompo_cod(evluado_compo_cod);
         obj_evaluador_evaluado.setSecuencia(contador);
         obj_evaluador_evaluado.setUnidad_orga_nom(Unidad_orga_nom);
         obj_evaluador_evaluado.setTipo_compo_cod(tipo_compo_cod);
          lis_coeval_evaluado.add(obj_evaluador_evaluado);
          map_coeval_evaluado.put(contador, obj_evaluador_evaluado);
     }   
       } catch (Exception e) 
       {
     
       }
        
        if (ban)
        {
            contador++;
         coeevaluador_evaluado obj_evaluador_evaluado=new coeevaluador_evaluado(); 
         obj_evaluador_evaluado.setProfe_evaluador_cod(profe_evaluador_cod);
         obj_evaluador_evaluado.setProfe_nom_ape_evaluador(prof_nom_ape_evaluador);
         obj_evaluador_evaluado.setProfe_evaluado_cod(profe_evaluado_cod);
         obj_evaluador_evaluado.setProfe_nom_ape_evaluado(prof_nom_ape_evaluado);
         obj_evaluador_evaluado.setProyect_nom(this.proyect_nom);
         obj_evaluador_evaluado.setCod_car_proyec_cod(proyect_cod_cod_car);
         obj_evaluador_evaluado.setActi_cod(0);
         obj_evaluador_evaluado.setActi_pregunta("DOCENCIA");
         obj_evaluador_evaluado.setUnidad_orga_cod(Unidad_orga_cod);
         obj_evaluador_evaluado.setCompo_cod(evluado_compo_cod);
          obj_evaluador_evaluado.setUnidad_orga_nom("CARRERAS");
           obj_evaluador_evaluado.setTipo_compo_cod(tipo_compo_cod);
          obj_evaluador_evaluado.setSecuencia(contador);
          lis_coeval_evaluado.add(obj_evaluador_evaluado);
           map_coeval_evaluado.put(contador, obj_evaluador_evaluado);
        }
      
        conec_eval.Cerrar_Base();
      
      }
      
      
      
      public int periodo_actual()
   {
       int num=0;
       conec_eval.Conectar_Base();
        String Consulta="SELECT perio_cod, perio_nom, perio_desc, perio_activo, perio_desde_fenix, perio_hasta_fenix \n" +
    "FROM public.periodos_evalaucion where perio_activo=true";
         ResultSet rs= conec_eval.consultar(Consulta);
        try {
           while (rs.next())
            {
              num=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
  conec_eval.Cerrar_Base();
        return  num;
   } 
              
}
