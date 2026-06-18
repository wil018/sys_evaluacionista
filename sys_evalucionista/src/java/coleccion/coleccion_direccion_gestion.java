/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

/**
 *
 * @author Fabian
 */
import conexiones.Cls_Conexion_Posgres;
import modelo.unidad_organi;
import modelo.unidad_organi_docente;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class coleccion_direccion_gestion {
    
    ArrayList<unidad_organi> List_nivel_unidad_orga = new ArrayList<>();
     ArrayList<unidad_organi_docente> List_nivel_unidad_orga_docente = new ArrayList<>();
      Map<Integer, unidad_organi_docente> map__nivel_unidad_orga_docente_e = new HashMap<Integer, unidad_organi_docente>();
     Map<Integer, unidad_organi_docente> map__nivel_unidad_orga_docente_a = new HashMap<Integer, unidad_organi_docente>();

    public Map<Integer, unidad_organi_docente> getMap__nivel_unidad_orga_docente_a() {
        return map__nivel_unidad_orga_docente_a;
    }

    public void setMap__nivel_unidad_orga_docente_a(Map<Integer, unidad_organi_docente> map__nivel_unidad_orga_docente_a) {
        this.map__nivel_unidad_orga_docente_a = map__nivel_unidad_orga_docente_a;
    }
    
    ArrayList<unidad_organi> List_direc_gest=new ArrayList<>();
    Map<Integer, unidad_organi> map__direc_gest = new HashMap<Integer, unidad_organi>();
    
   Coleccion_tipo_compo obj_tipo_compo=new Coleccion_tipo_compo();
    Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();  

    public Map<Integer, unidad_organi_docente> getMap__nivel_unidad_orga_docente_e() {
        return map__nivel_unidad_orga_docente_e;
    }

    public void setMap__nivel_unidad_orga_docente_e(Map<Integer, unidad_organi_docente> map__nivel_unidad_orga_docente_e) {
        this.map__nivel_unidad_orga_docente_e = map__nivel_unidad_orga_docente_e;
    }

 
    

    public ArrayList<unidad_organi> getList_nivel_unidad_orga() {
        return List_nivel_unidad_orga;
    }

    public void setList_nivel_unidad_orga(ArrayList<unidad_organi> List_nivel_unidad_orga) {
        this.List_nivel_unidad_orga = List_nivel_unidad_orga;
    }
    

    
    public Map<Integer, unidad_organi> getMap__direc_gest() {
        return map__direc_gest;
    }

    public void setMap__direc_gest(Map<Integer, unidad_organi> map__direc_gest) {
        this.map__direc_gest = map__direc_gest;
    }
    

    public ArrayList<unidad_organi> getList_direc_gest() {
        return List_direc_gest;
    }

    public void setList_direc_gest(ArrayList<unidad_organi> List_direc_gest) {
        this.List_direc_gest = List_direc_gest;
    }

    public ArrayList<unidad_organi_docente> getList_nivel_unidad_orga_docente() {
        return List_nivel_unidad_orga_docente;
    }

    public void setList_nivel_unidad_orga_docente(ArrayList<unidad_organi_docente> List_nivel_unidad_orga_docente) {
        this.List_nivel_unidad_orga_docente = List_nivel_unidad_orga_docente;
    }
    

   
    public coleccion_direccion_gestion() {
       
      obj_tipo_compo.lista_tip_compo();
      lista();
    }
    
    
    public void lista_nivel(int unidad_orga_nivel)
    {
     List_nivel_unidad_orga.clear();
     
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT unidad_orga_cod, unidad_orga_nom, unidad_orga_desc,unidad_orga_nivel "
             + "FROM  unidad_organi where unidad_orga_nivel = '"+unidad_orga_nivel+"' order by unidad_orga_cod;");
        try {
            
      while (rs.next())
     {
         unidad_organi obj_dire_gest=new unidad_organi();
         obj_dire_gest.setUnidad_orga_cod(rs.getInt(1));
         obj_dire_gest.setUnidad_orga_nom(rs.getString(2));
         obj_dire_gest.setUnidad_orga_desc(rs.getString(3));
         obj_dire_gest.setUnidad_orga_nivel(rs.getInt(4));
         List_nivel_unidad_orga.add(obj_dire_gest);
       
     
     }  
            
        } catch (Exception e) {
            int a=0;
        }
    
     obj_Cone.Cerrar_Base();
    }
    
    public void lis_map()
    {
        map__direc_gest.clear();
        
    obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT unidad_orga_cod, unidad_orga_nom, unidad_orga_desc, "
             + "unidad_orga_nivel, unidad_orga_fecha_ini, unidad_orga_fecha_fin, "
             + "tipo_compo_cod,unidad_orga_estado,unidad_orga_ref_nivel    FROM  unidad_organi order by unidad_orga_cod;");
        try {
            
      while (rs.next())
     {
         unidad_organi obj_dire_gest=new unidad_organi();
         
         obj_dire_gest.setUnidad_orga_cod(rs.getInt(1));
         obj_dire_gest.setUnidad_orga_nom(rs.getString(2));
         obj_dire_gest.setUnidad_orga_desc(rs.getString(3));
         obj_dire_gest.setUnidad_orga_nivel(rs.getInt(4));
         
         //obj_dire_gest.setPeriodo_cod(rs.getShort(5));
        // obj_dire_gest.getDir_ges_fecha_ini(rs.getDate(5));
       //  obj_dire_gest.getDir_ges_fecha_fin(rs.getDate(6));
       
       obj_dire_gest.setTipo_como_cod(rs.getInt(7));
       obj_dire_gest.setUnidad_orga_estado(rs.getBoolean(8));
        obj_dire_gest.setTipo_compo_des(obj_tipo_compo.map__tipo_componente.get(rs.getInt(7)).getTipo_compo_des());
     
        obj_dire_gest.setUnidad_orga_ref_nivel(rs.getInt(9));
       
       map__direc_gest.put(rs.getInt(1), obj_dire_gest);
       
     
     }  
            
        } catch (Exception e) {
            int a=0;
        }
    
     obj_Cone.Cerrar_Base();
    
        
    
    }
    
    
    public void lista()
    {
         int P;
         String k;
    lis_map();
    List_direc_gest.clear();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT unidad_orga_cod, unidad_orga_nom, unidad_orga_desc, "
             + "unidad_orga_nivel, unidad_orga_fecha_ini, unidad_orga_fecha_fin, "
             + "tipo_compo_cod,unidad_orga_estado,unidad_orga_ref_nivel    FROM  unidad_organi order by unidad_orga_cod;");
        try {
            
      while (rs.next())
     {
         unidad_organi obj_dire_gest=new unidad_organi();
         
         obj_dire_gest.setUnidad_orga_cod(rs.getInt(1));
         obj_dire_gest.setUnidad_orga_nom(rs.getString(2));
         obj_dire_gest.setUnidad_orga_desc(rs.getString(3));
         obj_dire_gest.setUnidad_orga_nivel(rs.getInt(4));
         
         //obj_dire_gest.setPeriodo_cod(rs.getShort(5));
        // obj_dire_gest.getDir_ges_fecha_ini(rs.getDate(5));
       //  obj_dire_gest.getDir_ges_fecha_fin(rs.getDate(6));
       
       obj_dire_gest.setTipo_como_cod(rs.getInt(7));
       obj_dire_gest.setUnidad_orga_estado(rs.getBoolean(8));
       P=rs.getInt(7);
       k=obj_tipo_compo.map__tipo_componente.get(rs.getInt(7)).getTipo_compo_des();
       
        obj_dire_gest.setTipo_compo_des(k);
       obj_dire_gest.setUnidad_orga_ref_nivel(rs.getInt(9));
       if (rs.getInt(9)==0){
       obj_dire_gest.setUnidad_orga_ref_nivel_desc(map__direc_gest.get(rs.getInt(1)).getUnidad_orga_nom());
       
       }else 
       {
        obj_dire_gest.setUnidad_orga_ref_nivel_desc(map__direc_gest.get(rs.getInt(9)).getUnidad_orga_nom());
       }
       List_direc_gest.add(obj_dire_gest);
     }  
            
        } catch (Exception e) {
            int a=0;
        }
    
     obj_Cone.Cerrar_Base();
    
    
    }
    
    public void guradar(int unidad_orga_cod,String unidad_orga_nom, String  unidad_orga_desc,  int tipo_compo_cod, 
boolean unidad_orga_estado,int unidad_orga_nivel, int unidad_orga_ref_nivel)
    {
    
 
 obj_Cone.Conectar_Base();
 String mensaje="";
 if (unidad_orga_cod>0)
 {
   
     actualizar(unidad_orga_cod, unidad_orga_nom, unidad_orga_desc, tipo_compo_cod, unidad_orga_estado,unidad_orga_nivel, unidad_orga_ref_nivel);

 }
 else {
     
    
     
      obj_Cone.ejecutar_sql("INSERT INTO public.unidad_organi(unidad_orga_nom, unidad_orga_desc, unidad_orga_nivel, \n" +
"            unidad_orga_fecha_ini, unidad_orga_fecha_fin, tipo_compo_cod, \n" +
"            unidad_orga_estado,unidad_orga_ref_nivel,perio_cod)\n" +
"    VALUES ( '"+unidad_orga_nom+"', '"+unidad_orga_desc+"', '"+unidad_orga_nivel+"','2019-12-14', '2019-12-14', '"+tipo_compo_cod+"','"+unidad_orga_estado+"','"+unidad_orga_ref_nivel+"','3');");
 
 
    }
 
 
 
 obj_Cone.Cerrar_Base();  
    }
    
  public void Borrar(int unidad_orga_cod)
  {
  
 obj_Cone.Conectar_Base();
 obj_Cone.ejecutar_sql("DELETE FROM public.unidad_organi  WHERE unidad_orga_cod='"+unidad_orga_cod+"';");
 obj_Cone.Cerrar_Base(); 
  
  }
  
  
  
  
  public void actualizar(int unidad_orga_cod, String unidad_orga_nom, String  unidad_orga_desc,  int tipo_compo_cod, 
boolean unidad_orga_estado,int unidad_orga_nivel, int unidad_orga_ref_nivel)
  {
      
      
      
      
      
      
  
 obj_Cone.Conectar_Base();
      
   obj_Cone.ejecutar_sql( "UPDATE public.unidad_organi\n" +
"   SET  unidad_orga_nom='"+unidad_orga_nom+"', unidad_orga_desc='"+unidad_orga_desc+"', unidad_orga_nivel='"+unidad_orga_nivel+"', \n" +
"       unidad_orga_fecha_ini='2019-11-04', unidad_orga_fecha_fin='2019-11-04', tipo_compo_cod='"+tipo_compo_cod+"', \n" +
"       unidad_orga_estado='"+unidad_orga_estado+"',  unidad_orga_ref_nivel='"+unidad_orga_ref_nivel+"'  \n" +
" WHERE unidad_orga_cod='"+unidad_orga_cod+"'");  
  
   obj_Cone.Cerrar_Base();
  
  }
  
  
  
  
  /*******  empiezasacar periodo **/
  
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
   
        return  num;
   }
  /******* TERMINA sacar periodo **/
  
  
  public void lista_x_profe_evaluacion(int cod_profe)
          
  {
        obj_Cone.Conectar_Base();
        String sql="select   profe_cod, designa_actividades.direccio_gestion_cod, unidad_orga_nom, unidad_organi.tipo_compo_cod, proyectos.proyec_cod, proyec_nom,unidad_orga_nivel    \n" +
"from unidad_organi, designa_actividades,proyectos\n" +
"where to_number(designa_actividades.activ_tipo,'99') = proyec_cod  \n" +
"and unidad_organi.unidad_orga_cod=designa_actividades.direccio_gestion_cod and unidad_orga_ref_prin = true  \n" +
"and profe_cod = '"+cod_profe+"' and designa_actividades.perio_cod='"+periodo_actual()+"' order by profe_cod";
      ResultSet rs= obj_Cone.consultar(sql);
      int contador=1;
try {
            while (rs.next())
            {
                unidad_organi_docente obj_ini_orga_docente_e=new unidad_organi_docente();
                obj_ini_orga_docente_e.setProfe_cod(rs.getInt(1));
                obj_ini_orga_docente_e.setUnidad_orga_cod(rs.getInt(2));
                obj_ini_orga_docente_e.setUnidad_orga_nom(rs.getString(3));
                obj_ini_orga_docente_e.setTipo_compo_cod(rs.getString(4));
                obj_ini_orga_docente_e.setProyecto_cod(rs.getInt(5));
                obj_ini_orga_docente_e.setUnidad_orga_nivel(rs.getInt(7));
                obj_ini_orga_docente_e.setSecuencia(contador);
                List_nivel_unidad_orga_docente.add(obj_ini_orga_docente_e);
                map__nivel_unidad_orga_docente_e.put(contador, obj_ini_orga_docente_e);
               map__nivel_unidad_orga_docente_a.put(rs.getInt(1), obj_ini_orga_docente_e);
       /// contador hhhhhhhhhhhhhhhhhhhhhhhhhhhhhh
                
                contador++;
            }
                
            }           
        catch (Exception e) {
        }
        obj_Cone.Cerrar_Base();
  
  
  
  }
  
  
   public void lista_cooevalaucio()
    {
        map__nivel_unidad_orga_docente_a.clear();
        obj_Cone.Conectar_Base();
//     ResultSet rs= obj_Cone.consultar("select   profe_cod, designa_actividades.direccio_gestion_cod, unidad_orga_nom,tipo_compo_cod  from unidad_organi, designa_actividades\n" +
//"where unidad_organi.unidad_orga_cod=designa_actividades.direccio_gestion_cod and unidad_orga_ref_prin = true and  unidad_orga_nivel BETWEEN 1 and 4 order by profe_cod");
//    
      ResultSet rs= obj_Cone.consultar("select   profe_cod, designa_actividades.direccio_gestion_cod, unidad_orga_nom, unidad_organi.tipo_compo_cod, proyectos.proyec_cod, proyec_nom   \n" +
"from unidad_organi, designa_actividades,proyectos\n" +
"where to_number(designa_actividades.activ_tipo,'99') = proyec_cod  and unidad_organi.unidad_orga_cod=designa_actividades.direccio_gestion_cod and unidad_orga_ref_prin = true  order by profe_cod");
      int contador=1;
try {
            while (rs.next())
            {
                unidad_organi_docente obj_ini_orga_docente_e=new unidad_organi_docente();
                obj_ini_orga_docente_e.setProfe_cod(rs.getInt(1));
                obj_ini_orga_docente_e.setUnidad_orga_cod(rs.getInt(2));
                obj_ini_orga_docente_e.setUnidad_orga_nom(rs.getString(3));
                obj_ini_orga_docente_e.setTipo_compo_cod(rs.getString(4));
                obj_ini_orga_docente_e.setProyecto_cod(rs.getInt(5));
                obj_ini_orga_docente_e.setSecuencia(contador);
                List_nivel_unidad_orga_docente.add(obj_ini_orga_docente_e);
                map__nivel_unidad_orga_docente_e.put(contador, obj_ini_orga_docente_e);
                 map__nivel_unidad_orga_docente_a.put(rs.getInt(1), obj_ini_orga_docente_e);
      
                
                contador++;
            }
                
            }           
        catch (Exception e) {
        }
        obj_Cone.Cerrar_Base();
        
        
    }
   
   
  
   
   
   
   
   public void lista_cooevalaucio_por_profe(int cod_profe)
    {
        
        
        
        
        map__nivel_unidad_orga_docente_a.clear();
     
//     ResultSet rs= obj_Cone.consultar("select   profe_cod, designa_actividades.direccio_gestion_cod, unidad_orga_nom,tipo_compo_cod  from unidad_organi, designa_actividades\n" +
//"where unidad_organi.unidad_orga_cod=designa_actividades.direccio_gestion_cod and unidad_orga_ref_prin = true and  unidad_orga_nivel BETWEEN 1 and 4 order by profe_cod");
//    

String Consulta="select   profe_cod, designa_actividades.direccio_gestion_cod, unidad_orga_nom, unidad_organi.tipo_compo_cod, proyectos.proyec_cod, proyec_nom   \n" +
"from unidad_organi, designa_actividades,proyectos\n" +
"where to_number(designa_actividades.activ_tipo,'99') = proyec_cod  and unidad_organi.unidad_orga_cod=designa_actividades.direccio_gestion_cod and unidad_orga_ref_prin = true  and profe_cod = '"+cod_profe+"' and designa_actividades.perio_cod='"+periodo_actual()+"' order by profe_cod";

 obj_Cone.Conectar_Base();
/// cambiar **************
      ResultSet rs= obj_Cone.consultar(Consulta);
      int contador=1;
try {
            while (rs.next())
            {
                unidad_organi_docente obj_ini_orga_docente_e=new unidad_organi_docente();
                obj_ini_orga_docente_e.setProfe_cod(rs.getInt(1));
                obj_ini_orga_docente_e.setUnidad_orga_cod(rs.getInt(2));
                obj_ini_orga_docente_e.setUnidad_orga_nom(rs.getString(3));
                obj_ini_orga_docente_e.setTipo_compo_cod(rs.getString(4));
                obj_ini_orga_docente_e.setProyecto_cod(rs.getInt(5));
                obj_ini_orga_docente_e.setSecuencia(contador);
                List_nivel_unidad_orga_docente.add(obj_ini_orga_docente_e);
                map__nivel_unidad_orga_docente_e.put(contador, obj_ini_orga_docente_e);
                 map__nivel_unidad_orga_docente_a.put(rs.getInt(1), obj_ini_orga_docente_e);
      
                
                contador++;
            }
                
            }           
        catch (Exception e) {
        }
        obj_Cone.Cerrar_Base();
        
        
    }
   
   
   
    
    
    
}
