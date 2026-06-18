/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import coleccion.coleccion_coeva_datos_profesor;
import coleccion.coleccion_eval_profe;
import coleccion.coleccion_perio_carrera;
import coleccion.coleccion_preguntas_compo;
import coleccion.coleccion_valoracion;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import javax.faces.context.FacesContext;
import javax.faces.application.FacesMessage;

/**
 *
 * @author Fabian
 */
@ManagedBean
@ViewScoped
public class bean_visita_aulica {
    private int Cedula_evaluador;
    private int Cedula_evaluado;
    private boolean estado_empieza=true;
    private String eval_obser;
    private boolean estado_gurda_sigue=true;
    int cod_periodo_car;
    private int perio_cod_eval;
    
    boolean carreras_estado;
  coleccion_eval_profe obj_profe_list=new coleccion_eval_profe();
  coleccion_perio_carrera obj_carrera=new coleccion_perio_carrera();
  coleccion_coeva_datos_profesor obj_pefe_carrera=new coleccion_coeva_datos_profesor();
  coleccion_preguntas_compo obj_preguta_compo=new coleccion_preguntas_compo();
  coleccion_valoracion obj_valoracion=new coleccion_valoracion();
    Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();

    public boolean isEstado_gurda_sigue() {
        return estado_gurda_sigue;
    }

    public void setEstado_gurda_sigue(boolean estado_gurda_sigue) {
        this.estado_gurda_sigue = estado_gurda_sigue;
    }

    
    
    public coleccion_valoracion getObj_valoracion() {
        return obj_valoracion;
    }

    public void setObj_valoracion(coleccion_valoracion obj_valoracion) {
        this.obj_valoracion = obj_valoracion;
    }

    public coleccion_preguntas_compo getObj_preguta_compo() {
        return obj_preguta_compo;
    }

    public void setObj_preguta_compo(coleccion_preguntas_compo obj_preguta_compo) {
        this.obj_preguta_compo = obj_preguta_compo;
    }

    public coleccion_coeva_datos_profesor getObj_pefe_carrera() {
        return obj_pefe_carrera;
    }

    public void setObj_pefe_carrera(coleccion_coeva_datos_profesor obj_pefe_carrera) {
        this.obj_pefe_carrera = obj_pefe_carrera;
    }
  
    public int getCod_periodo_car() {
        return cod_periodo_car;
    }

    public void setCod_periodo_car(int cod_periodo_car) {
        this.cod_periodo_car = cod_periodo_car;
    }

    public boolean isCarreras_estado() {
        return carreras_estado;
    }

    public int getCedula_evaluador() {
        return Cedula_evaluador;
    }

    public void setCedula_evaluador(int Cedula_evaluador) {
        this.Cedula_evaluador = Cedula_evaluador;
    }

   

    public void setCarreras_estado(boolean carreras_estado) {
        this.carreras_estado = carreras_estado;
    }

    public coleccion_perio_carrera getObj_carrera() {
        return obj_carrera;
    }

    public void setObj_carrera(coleccion_perio_carrera obj_carrera) {
        this.obj_carrera = obj_carrera;
    }

    public coleccion_eval_profe getObj_profe_list() {
        return obj_profe_list;
    }

    public void setObj_profe_list(coleccion_eval_profe obj_profe_list) {
        this.obj_profe_list = obj_profe_list;
    }

    public int getCedula_evaluado() {
        return Cedula_evaluado;
    }

    public void setCedula_evaluado(int Cedula_evaluado) {
        this.Cedula_evaluado = Cedula_evaluado;
    }
  
    
  
    /**
     * Creates a new instance of bean_visita_aulica
     */
  
    public bean_visita_aulica() {  
        periodo_actual();
    }
    
    
    
    public void pasar()
    {
      this.Cedula_evaluador=this.Cedula_evaluador;
    }
            
            
    
    public void seleccion_profesor()
    { 
    if (Cedula_evaluado!=Cedula_evaluador)
    {
        cargar_preguntas();
        estado_gurda_sigue=false;
    }else 
    {
    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "", "El profesor evaluador es el evaluado por favor seleccionar diferentes"));
    }
    }
    
     public void carreras()
    {
      obj_pefe_carrera.cargar_profe_carrera(cod_periodo_car);
    }
     
    
     public void cargar_preguntas()
     {
     obj_valoracion.setCompo_cod(11);
     obj_valoracion.cargar_valoracion();
      obj_preguta_compo.preguta_vs_compo(11);
     }
     
      int eval_secuencia=0;
      
     
      public void siguente_docente()
    {
       update() ; 
    }
    
      
      
      //***periodo****//////
      
      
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
              perio_cod_eval=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
   
        return  num;
   }
      
      
      
      ///////////////
      
      
    
      void update() {
            String Carre_nom;
            int car_cod;
            int cod_carrera;
            boolean ban=true;
            int valida_nota;

              cod_carrera= obj_carrera.getMap_periodos_carrera().get(this.cod_periodo_car).getCar_codigo();
              Carre_nom= obj_carrera.getMap_periodos_carrera().get(this.cod_periodo_car).getNom_carrera();
              car_cod= obj_carrera.getMap_periodos_carrera().get(this.cod_periodo_car).getCar_codigo();
              String nom_evluador=obj_pefe_carrera.getMap__datos_eval_profe().get(Cedula_evaluador).getApes_noms();
              String nom_evluado=obj_pefe_carrera.getMap__datos_eval_profe().get(Cedula_evaluado).getApes_noms();

           for (int a = 0; a < obj_preguta_compo.List_pregunta.size(); a++) 
        {
            valida_nota=this.obj_preguta_compo.getList_pregunta().get(a).getNota();
            if (valida_nota==0)
            {
             ban=false;
            }
        }
           
                 
        if (ban)
        {
////////////
    if(verificar_evaluado(Cedula_evaluado, car_cod))
     {
        for (int i = 0; i < obj_preguta_compo.List_pregunta.size(); i++) 
        {
            int compo_cod=this.obj_preguta_compo.getList_pregunta().get(i).getCompo_cod();

            int ambito_cod=this.obj_preguta_compo.getList_pregunta().get(i).getAmbito_cod();
      
            int pregu_cod=this.obj_preguta_compo.getList_pregunta().get(i).getPregunta_cod();
     
            int preg_nota=this.obj_preguta_compo.getList_pregunta().get(i).getNota();
             obj_Cone.Conectar_Base();
             
            String scrip="INSERT INTO public.evaluacion_aulica(\n" +
"            profe_cod, profe_nom, direccion_gestion_cod, unidad_orga_nom, \n" +
"            tipo_compo_cod, tipo_compo_des, compo_cod, ambito_cod, pregu_cod, \n" +
"            pregu_nota, acti_codigo, proyec_cod, profe_cod_evaluador, carr_nom, \n" +
"            cod_periodo)\n" +                  
"    VALUES ('"+Cedula_evaluado+"','"+nom_evluado+"','0','0','1','Docencia','"+compo_cod+"', '"+ambito_cod+"',"
          + " '"+pregu_cod+"','"+preg_nota+"', '0', '"+car_cod+"','"+this.Cedula_evaluador+"','"+Carre_nom+"','"+ perio_cod_eval+"');";

            obj_Cone.ejecutar_sql(scrip);
            obj_Cone.Cerrar_Base();  
           
              eval_obser="";
        }
        eval_secuencia++;
        
     }  else 
    {
     FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "", "Ya fue evaluado"));
   
    }
        
        
////////
    }
        
        else 
    {
      FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "docente evalaudo:", "hay campos sin selecionar"));
    }
          obj_preguta_compo.preguta_vs_compo(110);
         estado_gurda_sigue=true;
         Cedula_evaluado=0;
         Cedula_evaluador=0;
    }
 

    
  private boolean verificar_evaluado(int cod_docente, int carrera) 
    { boolean bandera=true;
      
            int valida_nota;
         
            obj_Cone.Conectar_Base();
            
ResultSet rs= obj_Cone.consultar("SELECT profe_cod, profe_nom\n" +
"  FROM public.evaluacion_aulica\n" +
"  where profe_cod='"+cod_docente+"' and proyec_cod='"+ carrera+"' and cod_periodo='"+ perio_cod_eval+"' ");

            try {
             while (rs.next()) 
            {
                bandera=false;
            
            }
        } catch (Exception e) {
        }
            obj_Cone.Cerrar_Base(); 
           
         
        return bandera;
    }
     
     
}
