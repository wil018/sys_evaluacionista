/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;



import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import coleccion.coleccion_eval_profe;
import coleccion.coleccion_compo;
import coleccion.coleccion_preguntas_compo;
import coleccion.coleccion_valoracion;
import coleccion.coleccion_actividades;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import  conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import coleccion.coleccion_eval_est;
import coleccion.coleccion_coeevaluador_evaluado;





/**
 *
 * @author Fabian
 */
@ManagedBean
@ViewScoped
public class bean_coevaluacion {
FacesMessage msg=null;
   coleccion_valoracion obj_valoracion=new coleccion_valoracion();
   coleccion_eval_profe obj_eval_profe=new coleccion_eval_profe();
  coleccion_eval_est obj_est_profe=new coleccion_eval_est();

   coleccion_compo obj_componentes=new coleccion_compo();
   coleccion_preguntas_compo obj_preguta_compo=new coleccion_preguntas_compo();
   coleccion_actividades obj_actividades=new coleccion_actividades();
   ///////////////////////////////////////Nuevos ////////////////////////////////////////////
   
   coleccion_coeevaluador_evaluado obj_coeva_evuado=new coleccion_coeevaluador_evaluado();

    public coleccion_coeevaluador_evaluado getObj_coeva_evuado() {
        return obj_coeva_evuado;
    }

    public void setObj_coeva_evuado(coleccion_coeevaluador_evaluado obj_coeva_evuado) {
        this.obj_coeva_evuado = obj_coeva_evuado;
    }
   
 ///////////////////// jose nuevos//////////////////////////////////////////  
   
  Cls_Conexion_Posgres obj_conex_eval=new Cls_Conexion_Posgres();
  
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
        int index=74;
        int codigo_autori_inme;
        String Cedula ;
        String profe_nom_visible="";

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

    int codigo_de_periodo;

    public bean_coevaluacion() {
        obj_componentes.cargar_datos("auto", 1);
        obj_actividades.compo_vs_actividades(6);  
        codigo_de_periodo= periodo_actual();
    }
    
    public void cargar_lista_()
    {
        ///cambiar 
        obj_coeva_evuado.lista_evaluados(codigo_profe);
    
    }
    
    int k=0;
    public void elinina_item_combo()
    {
       
      //  obj_eval_profe.getLista_datos_eval_profe().remove(index-k);
      //  obj_coeva_evuado.getLis_coeval_evaluado().remove(index-k);
    //    k++;
        index=74;
    }

    
    public void mensajes(String Mensaje)
    {
        msg = new FacesMessage(Mensaje,""); 
        
         FacesContext.getCurrentInstance().addMessage(null, msg);
    
    }
     
    public void cargar_2()
    {
        
         String nombre=obj_coeva_evuado.getMap_coeval_evaluado().get(index).getProfe_nom_ape_evaluado();
         this.codigo_compo =  obj_coeva_evuado.getMap_coeval_evaluado().get(index).getCompo_cod();
         mensajes(nombre+ " " +obj_coeva_evuado.getMap_coeval_evaluado().get(index).getActi_pregunta());
        
        obj_valoracion.setCompo_cod(1);
        obj_valoracion.cargar_valoracion();
        obj_actividades.compo_vs_actividades(codigo_compo);
         obj_preguta_compo.preguta_vs_compo(codigo_compo); 
         sec=80;
       estado_guardar=false;

    }
    
  int b;  
public void sec_eval_activi()
{ 
 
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
      elinina_item_combo(); 
        
        }
        
        sec++;
    } else
    {
       msg = new FacesMessage("A terminado esta evaluación seleccione otro tipo de  evaluación sí es el caso o cierre la ventana",""); 
       FacesContext.getCurrentInstance().addMessage(null, msg);
      obj_preguta_compo.preguta_vs_compo(70);
        estado_guardar=true;
    elinina_item_combo();
    }
    

            
}

public void event_gurdar()
{
    verifica_notas();
}
boolean ban;
public void verifica_notas()
{  ban=true;
 FacesMessage msg=null;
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
  
      
 }


}

public boolean verifica_repertidos_base(int Compo_cod, int Ambito_cod,int Pregunta_cod, int tipo_compo_cod,int codigo_profe, int Acti_codigo_  )
{ boolean ban=true;
    
obj_conex_eval.Conectar_Base();
   ResultSet rs=  obj_conex_eval.consultar("SELECT  profe_cod, profe_nom FROM coevaluacion_docente\n" +
"  where cod_periodo='"+codigo_de_periodo+"' and profe_cod ='"+codigo_profe+"' AND  tipo_compo_cod='"+tipo_compo_cod+"' AND  compo_cod='"+Compo_cod+"' AND ambito_cod='"+Ambito_cod+"' AND pregu_cod='"+Pregunta_cod+"' AND acti_codigo='"+Acti_codigo_+"' and profe_cod_evaluador='"+this.codigo_profe+"'");
      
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
    int profe_cod;
    int tipo_compo_cod;
    int proyec_cod;
    String profe_nom;
    int direccion_gest_cod;
    String unidad_orga_nom;
    String Carrera_nom;
      
    
    profe_nom= obj_coeva_evuado.lis_coeval_evaluado.get(index).getProfe_nom_ape_evaluado();
    profe_cod= obj_coeva_evuado.lis_coeval_evaluado.get(index).getProfe_evaluado_cod();
    direccion_gest_cod=  obj_coeva_evuado.lis_coeval_evaluado.get(index).getUnidad_orga_cod();
    unidad_orga_nom=  obj_coeva_evuado.lis_coeval_evaluado.get(index).getUnidad_orga_nom();
    tipo_compo_cod=  obj_coeva_evuado.lis_coeval_evaluado.get(index).getTipo_compo_cod();
    Acti_codigo=obj_coeva_evuado.lis_coeval_evaluado.get(index).getActi_cod();
    Carrera_nom=obj_coeva_evuado.lis_coeval_evaluado.get(index).getProyect_nom();
    proyec_cod=obj_coeva_evuado.lis_coeval_evaluado.get(index).getCod_car_proyec_cod();
    obj_coeva_evuado.lis_coeval_evaluado.get(index).setEstado(true);
    
    int num=obj_preguta_compo.List_pregunta.size();
    for (int i = 0; i < num; i++) {
      Compo_cod= obj_preguta_compo.List_pregunta.get(i).getCompo_cod();
      Compo_des=obj_preguta_compo.List_pregunta.get(i).getCompo_des();
      Ambito_cod= obj_preguta_compo.List_pregunta.get(i).getAmbito_cod();
      Pregunta_cod= obj_preguta_compo.List_pregunta.get(i).getPregunta_cod();
      Nota= obj_preguta_compo.List_pregunta.get(i).getNota(); 
      // cambio requirido por la Unidada de Evlacionn
      
      
      if (verifica_repertidos_base(Compo_cod, Ambito_cod, Pregunta_cod, tipo_compo_cod, profe_cod, Acti_codigo))
      {
         
      obj_conex_eval.Conectar_Base();
       
       String consulta ="INSERT INTO public.coevaluacion_docente( profe_cod, profe_nom, direccion_gestion_cod, \n" +
"            unidad_orga_nom, tipo_compo_cod, tipo_compo_des, compo_cod, ambito_cod,pregu_cod, pregu_nota, acti_codigo,proyec_cod,profe_cod_evaluador ,carr_nom,cod_periodo)\n" +
"    VALUES ('"+profe_cod+"', '"+profe_nom+"', '"+direccion_gest_cod+"', '"+unidad_orga_nom+"','"+tipo_compo_cod+"', "
        + "     '"+Compo_des+"', '"+Compo_cod+"', '"+Ambito_cod+"', '"+Pregunta_cod+"', '"+Nota+"', '"+Acti_codigo+"', '"+ proyec_cod+"','"+codigo_profe+"','"+Carrera_nom+"','"+codigo_de_periodo+"');";
       
      obj_conex_eval.ejecutar_sql(consulta);
       obj_conex_eval.Cerrar_Base(); 
      
      }
      else 
      {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ya fue calificado" ,""));
        
      }
     
      }
    
       Acti_codigo=0;
      
}
     

public void buscar_cedula_fecha()
{
    this.estado_buscar=true;
     SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
  // SimpleDateFormat formato2 = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaDate = null;
        Date fecha_aux=null;
        try {
        codigo_profe= obj_eval_profe.getMap_cedula_val_profe().get(Cedula).getProfe_codigo();
        
//        if (Cedula.endsWith("1715841928"))
//          {  
//              codigo_profe=82;
//        }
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


   ////*******************************////

int perio_desde_fenix ;
 int perio_hasta_fenix;
String perio_periodos_aevaluar="";
     public int periodo_actual_eval_n()
   {
       int num=0;
       obj_conex_eval.Conectar_Base();
        String Consulta="SELECT perio_cod, perio_nom, perio_desc, perio_activo, perio_desde_fenix, perio_hasta_fenix, perio_pediodos_aevaluar \n" +
"FROM public.periodos_evalaucion where perio_activo=true";
         ResultSet rs= obj_conex_eval.consultar(Consulta);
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
   obj_conex_eval.Cerrar_Base();
        return  num;
   }   
    ////*******************************////
    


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
