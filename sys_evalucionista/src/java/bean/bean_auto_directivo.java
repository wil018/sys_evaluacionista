/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import coleccion.coleccion_actividades;
import coleccion.coleccion_coeevaluador_evaluado;
import coleccion.coleccion_coeva_datos_profesor;
import coleccion.coleccion_compo;
import coleccion.coleccion_direccion_gestion;
import coleccion.coleccion_eval_est;
import coleccion.coleccion_eval_profe;
import coleccion.coleccion_perio_carrera;
import coleccion.coleccion_preguntas_compo;
import coleccion.coleccion_valoracion;
import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;
import org.primefaces.context.RequestContext;


/**
 *
 * @author Fabian
 */
@ManagedBean
@javax.faces.bean.ViewScoped
public class bean_auto_directivo {

    
  
   coleccion_valoracion obj_valoracion=new coleccion_valoracion();
   coleccion_eval_profe obj_eval_profe=new coleccion_eval_profe();
  coleccion_eval_est obj_est_profe=new coleccion_eval_est();
   
   
  
   
   coleccion_compo obj_componentes=new coleccion_compo();
   coleccion_preguntas_compo obj_preguta_compo=new coleccion_preguntas_compo();
   coleccion_actividades obj_actividades=new coleccion_actividades();
   
  Cls_Conexion_Posgres obj_conex_eval=new Cls_Conexion_Posgres();
  
  
  ///////////////////coleccion gestion 
  ///////////////////
   coleccion_direccion_gestion obj_direccion_gestion=new coleccion_direccion_gestion();
    coleccion_perio_carrera obj_carrera=new coleccion_perio_carrera();
     coleccion_coeva_datos_profesor obj_pefe_list_miembro=new coleccion_coeva_datos_profesor();
      coleccion_coeevaluador_evaluado obj_coeva_evuado=new coleccion_coeevaluador_evaluado();

    public coleccion_direccion_gestion getObj_direccion_gestion() {
        return obj_direccion_gestion;
    }

    public void setObj_direccion_gestion(coleccion_direccion_gestion obj_direccion_gestion) {
        this.obj_direccion_gestion = obj_direccion_gestion;
    }

    public coleccion_perio_carrera getObj_carrera() {
        return obj_carrera;
    }

    public void setObj_carrera(coleccion_perio_carrera obj_carrera) {
        this.obj_carrera = obj_carrera;
    }

    public coleccion_coeva_datos_profesor getObj_pefe_list_miembro() {
        return obj_pefe_list_miembro;
    }

    public void setObj_pefe_list_miembro(coleccion_coeva_datos_profesor obj_pefe_list_miembro) {
        this.obj_pefe_list_miembro = obj_pefe_list_miembro;
    }
     
     
     ///////////////////////////////////////////////
     
     ///////////////////////////////////////////////
    
   int sec=0;
    int  num_unidades;
    int Secuncia_vec_unidades=0;
   private boolean estado_guardar=true;
   private boolean estado_empezar=true;
   private boolean estado_buscar=false;
   private String fecha_naci;
   boolean  visible_nom_nivela=false;
   
        int Acti_codigo=0;
        int codigo_profe=0;
        int codigo_compo=0;
        int index=0;
        int codigo_autori_inme;
        String Cedula ;
        String profe_nom_visible="";
        String unidad_orga_nom_iden_carrera;
        
        
        

    public String getProfe_nom_visible() {
        return profe_nom_visible;
    }

    public void setProfe_nom_visible(String profe_nom_visible) {
        this.profe_nom_visible = profe_nom_visible;
    }
        

    public boolean isVisible_nom_nivela() {
        return visible_nom_nivela;
    }

    public void setVisible_nom_nivela(boolean visible_nom_nivela) {
        this.visible_nom_nivela = visible_nom_nivela;
    }
        
        

    public String getFecha_naci() {
        return fecha_naci;
    }

    public void setFecha_naci(String fecha_naci) {
        this.fecha_naci = fecha_naci;
    }

   

    public boolean isEstado_buscar() {
        return estado_buscar;
    }

    public void setEstado_buscar(boolean estado_buscar) {
        this.estado_buscar = estado_buscar;
    }

        
    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

        
    public boolean isEstado_empezar() {
        return estado_empezar;
    }

    public void setEstado_empezar(boolean estado_empezar) {
        this.estado_empezar = estado_empezar;
    }

    public int getCodigo_autori_inme() {
        return codigo_autori_inme;
    }

    public void setCodigo_autori_inme(int codigo_autori_inme) {
        this.codigo_autori_inme = codigo_autori_inme;
    }
        
        

    public boolean isEstado_guardar() {
        return estado_guardar;
    }

    public void setEstado_guardar(boolean estado_guardar) {
        this.estado_guardar = estado_guardar;
    } 

    public coleccion_actividades getObj_actividades() {
        return obj_actividades;
    }

    public void setObj_actividades(coleccion_actividades obj_actividades) {
        this.obj_actividades = obj_actividades;
    }

    public int getCodigo_compo() {
        return codigo_compo;
    }

    public void setCodigo_compo(int codigo_compo) {
        this.codigo_compo = codigo_compo;
    }
        
    public int getCodigo_profe() {
        return codigo_profe;
    }

    public void setCodigo_profe(int codigo_profe) {
        this.codigo_profe = codigo_profe;
    }   

    public coleccion_valoracion getObj_valoracion() {
        return obj_valoracion;
    }

    public void setObj_valoracion(coleccion_valoracion obj_valoracion) {
        this.obj_valoracion = obj_valoracion;
    }

    public coleccion_eval_profe getObj_eval_profe() {
        return obj_eval_profe;
    }

    public void setObj_eval_profe(coleccion_eval_profe obj_eval_profe) {
        this.obj_eval_profe = obj_eval_profe;
    }

    public coleccion_compo getObj_componentes() {
        return obj_componentes;
    }

    public void setObj_componentes(coleccion_compo obj_componentes) {
        this.obj_componentes = obj_componentes;
    }

    public coleccion_preguntas_compo getObj_preguta_compo() {
        return obj_preguta_compo;
    }

    public void setObj_preguta_compo(coleccion_preguntas_compo obj_preguta_compo) {
        this.obj_preguta_compo = obj_preguta_compo;
    }


    public bean_auto_directivo() {
        obj_componentes.cargar_datos("auto", 1);
        obj_actividades.compo_vs_actividades(6);
        obj_pefe_list_miembro.cargar_profe_todos();
    }
   /// Hoy verificar06/04/2020
    public void cargar_lista_()
    {
        obj_direccion_gestion.lista_x_profe_evaluacion(codigo_profe);
        
  // estado_empezar=false;
  // obj_eval_profe.cargar_datos_eval_profe(this.codigo_profe,obj_est_profe.cargar_eval_estudiante(String.valueOf(this.codigo_profe)));
   
  
    
    }
    
    int k=0;
    public void elinina_item_combo()
    {
        k++;
        obj_eval_profe.getLista_datos_eval_profe().remove(index-k);
        index=0;
    }

     
    public void cargar_2()
    {
        // Evaluacion de directivos;
        this.unidad_orga_nom=obj_eval_profe.getMap_datos_eval_profe().get(index).getUnidad_orga_nom();
        this.codigo_compo =  obj_eval_profe.getMap_datos_eval_profe().get(index).getCompo_cod();
        //this.codigo_compo =10;
        sec=0;
        obj_valoracion.setCompo_cod(1); //valoracion
        obj_valoracion.cargar_valoracion();
        obj_actividades.compo_vs_actividades(codigo_compo);
        b=obj_actividades.getList_actividade().size();
        int num=obj_actividades.getList_actividade().size();
        
        if (!unidad_orga_nom.equals("CARRERAS"))
        { 
                       
            RequestContext.getCurrentInstance().execute("PF('wdialogo').show()");            
        }
        else
        {
            
         estado_guardar=false;     
         obj_preguta_compo.preguta_vs_compo(codigo_compo); 
         sec=80;
        }

    }
    
  int b;  
public void sec_eval_activi()
{  FacesMessage msg=null;
 
 estado_guardar=true;
   
    
    if (sec<=b)
    { 
        for (int i = sec; i < b; i++) {
            sec=i; 
            
         if (obj_actividades.getList_actividade().get(i).getSelec())
        {
         msg = new FacesMessage("Esta evaluando a la Actividad:", obj_actividades.getList_actividade().get(i).getActi_des()); 
         this.Acti_codigo= obj_actividades.getList_actividade().get(i).getActi_codigo();
         FacesContext.getCurrentInstance().addMessage(null, msg);
         obj_preguta_compo.preguta_vs_compo(codigo_compo);
         estado_guardar=false;
         break;
        }else
         {
         if(i==b-1)
         {
            sec=b+3; 
         }
         }
            
       }
       
        if(sec>=b)
        {
       msg = new FacesMessage("A terminado esta evaluación seleccione otro tipo de  evaluación sí es el caso o cierre la ventana",""); 
       FacesContext.getCurrentInstance().addMessage(null, msg);
      obj_preguta_compo.preguta_vs_compo(70);
      estado_guardar=true;
     // elinina_item_combo();
        
        }
        
        sec++;
    } else
    {
       msg = new FacesMessage("Ha terminado esta evaluación seleccione otro tipo de  evaluación sí es el caso o cierre la ventana",""); 
       FacesContext.getCurrentInstance().addMessage(null, msg);
      obj_preguta_compo.preguta_vs_compo(70);
        estado_guardar=true;
    //elinina_item_combo();
    }
    

            
}

public void event_gurdar()
{
    verifica_notas();
  
 
}
boolean ban;
public void verifica_notas()
{  ban=true;

int num=obj_preguta_compo.List_pregunta.size();

 for (int i = 0; i < num; i++) {
      
      int Nota= obj_preguta_compo.List_pregunta.get(i).getNota();   
      if (Nota==0)
      {
      ban=false;
      break;
      }
   } 

 if (ban)
 {
 Guarda_informacion();
 sec_eval_activi();
 
 
 }else 
 {
 
 FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Hay campos vacíos por favor verificar" ,""));
 // msg = new FacesMessage("Esta", obj_actividades.getList_actividade().get(i).getActi_des()); 
 
 }


}

public boolean verifica_repertidos_base(int Compo_cod, int Ambito_cod,int Pregunta_cod, int tipo_compo_cod,int codigo_profe, int Acti_codigo_, int proyec_cod,int direccion_gest_cod1 )
{ boolean ban=true;
    


String SQL="SELECT  profe_cod, profe_nom FROM public.evaluacion_directivo\n" +
"  where profe_cod ='"+codigo_profe+"' AND  tipo_compo_cod='"+tipo_compo_cod+"' AND  compo_cod='"+Compo_cod+"' "
        + "AND  direccion_gestion_cod='"+direccion_gest_cod1+"'    AND ambito_cod='"+Ambito_cod+"' AND pregu_cod='"+Pregunta_cod+"' AND acti_codigo='"+Acti_codigo_+"' AND proyec_cod='"+proyec_cod+"' and cod_periodo='"+ periodo_actual()+"'";
obj_conex_eval.Conectar_Base();
   ResultSet rs=  obj_conex_eval.consultar(SQL);
      
      try {
          while(rs.next())
         {
              ban=false;
              }
        
    } catch (Exception e) {
    }
obj_conex_eval.Cerrar_Base();
return ban;
}

public void Guarda_informacion()
{
    
   
    int Compo_cod;
    String Compo_des;
    int Ambito_cod;
    int Pregunta_cod;
    int Nota;
    int tipo_compo_cod;
    String profe_nom;
    int direccion_gest_cod;
    String unidad_orga_nom;
    int proyec_cod;
    
    profe_nom=obj_eval_profe.getMap_eval_profe().get(this.codigo_profe).getPer_primerapellido();
    profe_nom=profe_nom+" ";
    profe_nom =profe_nom+obj_eval_profe.getMap_eval_profe().get(this.codigo_profe).getPer_segundoapellido();
    profe_nom=profe_nom+" ";
    profe_nom=profe_nom+obj_eval_profe.getMap_eval_profe().get(this.codigo_profe).getPer_primernombre();
    profe_nom=profe_nom+" ";
    profe_nom=profe_nom+obj_eval_profe.getMap_eval_profe().get(this.codigo_profe).getPer_segundonombre();
    direccion_gest_cod=  obj_eval_profe.getMap_datos_eval_profe().get(this.index).getDireccio_gestion_cod();
    unidad_orga_nom=  obj_eval_profe.getMap_datos_eval_profe().get(this.index).getUnidad_orga_nom();
    tipo_compo_cod=  obj_eval_profe.getMap_datos_eval_profe().get(this.index).getTipo_compo_cod();
    proyec_cod=obj_eval_profe.getMap_datos_eval_profe().get(this.index).getProyec_cod();
    
    if (ban_carrera)
    {
    proyec_cod=this.proyec_cod;
    }
    

    int num=obj_preguta_compo.List_pregunta.size();
    for (int i = 0; i < num; i++) {
      Compo_cod= obj_preguta_compo.List_pregunta.get(i).getCompo_cod();
      Compo_des=obj_preguta_compo.List_pregunta.get(i).getCompo_des();
      Ambito_cod= obj_preguta_compo.List_pregunta.get(i).getAmbito_cod();
      Pregunta_cod= obj_preguta_compo.List_pregunta.get(i).getPregunta_cod();
      Nota= obj_preguta_compo.List_pregunta.get(i).getNota();   
      
      if (verifica_repertidos_base(Compo_cod, Ambito_cod, Pregunta_cod, tipo_compo_cod, codigo_profe, Acti_codigo,proyec_cod, direccion_gest_cod))
      {
        
          
          
          String SQL="INSERT INTO public.evaluacion_directivo( profe_cod, profe_nom, direccion_gestion_cod, \n" +
"            unidad_orga_nom, tipo_compo_cod, tipo_compo_des, compo_cod, ambito_cod,pregu_cod, pregu_nota, acti_codigo, proyec_cod, cod_periodo)" +
"    VALUES ('"+codigo_profe+"', '"+profe_nom+"', '"+direccion_gest_cod+"', '"+unidad_orga_nom+"','"+tipo_compo_cod+"', "
        + "     '"+Compo_des+"', '"+Compo_cod+"', '"+Ambito_cod+"', '"+Pregunta_cod+"', '"+Nota+"', '"+Acti_codigo+"','"+proyec_cod+"', '"+ periodo_actual()+"' );";
         
      obj_conex_eval.Conectar_Base();
      obj_conex_eval.ejecutar_sql(SQL);

      obj_conex_eval.Cerrar_Base();
      }
      
      else 
      {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ya fue calificado" ,""));
      }
      }
    ////////////////////////////////////////////////////////////aqifata
   
       Acti_codigo=0;
}
     

public void buscar_cedula_fecha()
{
    this.estado_buscar=true;
     SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
     SimpleDateFormat formato2 = new SimpleDateFormat("dd/MM/yyyy");
     
        Date fechaDate = null;
        Date fecha_aux=null;
        try {
        codigo_profe= obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getProfe_codigo();
        fecha_aux=obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_fechanacimiento();
        profe_nom_visible=obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_primerapellido()+" "+ 
                obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_segundoapellido()+" "+ 
                obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_primernombre()+" "+
                obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getPer_segundonombre();
         fechaDate= formato.parse(fecha_naci);
   
        } catch (Exception e) 
        {
             FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Autenificacion" ,""));
    }
 
 if (fecha_aux.equals(fechaDate))
 {
    
   cargar_lista_();
 }else 
 {
 
   FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Autenificacion" ,""));
  
 }

}



/////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////
  public void cargar_lista_dir_orga()
    {
        obj_direccion_gestion.lista_x_profe_evaluacion(codigo_profe);
  
    }
  
  boolean ban_carrera;
  // verificar para la cambia futuros
    public void cargar_activiadades_profe()
    { 
        estado_empezar=false;
        ban_carrera=false;
    if (unidad_orga_nom_iden_carrera.equals("COORDINACIONES DE CARRERA"))
    {
   ban_carrera=true;
    }
    //999999/// aky
    
    ///9999/// aky
    obj_eval_profe.setCodigo_carrera(this.proyec_cod);
    obj_eval_profe.cargar_datos_eval_profe(this.codigo_profe,ban_carrera,unidad_orga_ref_nivel);
   // obj_eval_profe.cargar_datos_eval_profe(this.codigo_profe,obj_est_profe.cargar_eval_estudiante(String.valueOf(this.codigo_profe)),unidad_orga_ref_nivel);
     index=0;
    }
      


int  proyec_cod;
    int  unidad_orga_ref_nivel;
    int carrera_comicion; 

   private  boolean estado_Dire_est;
   private  boolean estado;
   private String unidad_orga_nom;

 public void cargar_lista_miembros()
    {
        carrera_comicion=0; 
    int cont;
    int periodo_codigo; 
     int  unidad_orga_cod= obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getUnidad_orga_cod();
     proyec_cod=  obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getProyecto_cod();
    unidad_orga_nom= obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getUnidad_orga_nom();
    
    unidad_orga_nom_iden_carrera=unidad_orga_nom;
    unidad_orga_ref_nivel= obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getUnidad_orga_cod();
     
     if (unidad_orga_nom_iden_carrera.equals("COORDINACIONES DE CARRERA"))
     {
         //222 
         carrera_comicion=1; 
      obj_carrera.lista_carrreras_(proyec_cod);
      
      periodo_codigo=  obj_carrera.lis_peri_mate.get(0).getCod_periodo();
      obj_pefe_list_miembro.cargar_profe_carrera(periodo_codigo);
      obj_pefe_list_miembro.lis_peri_mate_coeval=obj_pefe_list_miembro.lis_peri_mate;
      
     }else 
     {
         carrera_comicion=2;
     obj_pefe_list_miembro.lista_miembro_actividad(unidad_orga_cod, proyec_cod);
    
     }
   //   cont=  obj_pefe_list_miembro.getLis_peri_mate_coeval().size();
     
    
     cont=  obj_pefe_list_miembro.getLis_peri_mate_coeval().size();
     String nom_ape;
     int profe_cod;
        for (int i = 0; i < cont; i++) {
         profe_cod= obj_pefe_list_miembro.lis_peri_mate_coeval.get(i).getProfe_codigo();
             nom_ape=obj_pefe_list_miembro.getMap__datos_eval_profe().get(profe_cod).getApes_noms();
            obj_pefe_list_miembro.lis_peri_mate_coeval.get(i).setApes_noms(nom_ape);
            
        }    
     
    }
 
  
      public int periodo_actual()
   {
       int num=0;
        obj_conex_eval.Conectar_Base();
        String Consulta="SELECT perio_cod, perio_nom, perio_desc, perio_activo, perio_desde_fenix, perio_hasta_fenix \n" +
    "FROM public.periodos_evalaucion where perio_activo=true";
         ResultSet rs= obj_conex_eval.consultar(Consulta);
        try {
           while (rs.next())
            {
              num=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
  obj_conex_eval.Cerrar_Base();
        return  num;
   }
    

    
}
