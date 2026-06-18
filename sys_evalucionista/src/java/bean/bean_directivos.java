/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import coleccion.coleccion_actividades;
import coleccion.coleccion_coeevaluador_evaluado;
import coleccion.coleccion_coeva_datos_profesor;
import coleccion.coleccion_direccion_gestion;
import coleccion.coleccion_eval_est;
import coleccion.coleccion_eval_profe;
import coleccion.coleccion_perio_carrera;
import coleccion.coleccion_preguntas_compo;
import coleccion.coleccion_valoracion;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;


/**
 *
 * @author Fabian
 */
@ManagedBean
@javax.faces.bean.ViewScoped
public class bean_directivos {

    /**
     * Creates a new instance of bean_directivos
     */
    FacesMessage msg=null;
    boolean estado_buscar;
    int codigo_profe;
    Date fecha_aux;
    String fecha_naci;
    String profe_nom_visible;
    String Cedula;
    int sec=0;
    int  num_unidades;
    int Secuncia_vec_unidades=0;
   private boolean estado_guardar=true;
   private boolean estado_empezar=true;
   private  boolean estado_Dire_est;
   private  boolean estado;
  
   boolean  visible_nom_nivela=false;
   
        int Acti_codigo=0;
        int codigo_compo=0;
        int index=74;
        int codigo_autori_inme;
        
       
    coleccion_perio_carrera obj_carrera=new coleccion_perio_carrera();
    coleccion_eval_profe obj_eval_profe=new coleccion_eval_profe();
    coleccion_coeevaluador_evaluado obj_coeva_evuado=new coleccion_coeevaluador_evaluado();
    coleccion_valoracion obj_valoracion=new coleccion_valoracion();
    coleccion_actividades obj_actividades=new coleccion_actividades();
    coleccion_preguntas_compo obj_preguta_compo=new coleccion_preguntas_compo();
    coleccion_direccion_gestion obj_direccion_gestion=new coleccion_direccion_gestion();
    coleccion_coeva_datos_profesor obj_pefe_list_miembro=new coleccion_coeva_datos_profesor();
    coleccion_eval_est obj_est_profe=new coleccion_eval_est();
            
             

    public coleccion_coeva_datos_profesor getObj_pefe_list_miembro() {
        return obj_pefe_list_miembro;
    }

    public void setObj_pefe_list_miembro(coleccion_coeva_datos_profesor obj_pefe_list_miembro) {
        this.obj_pefe_list_miembro = obj_pefe_list_miembro;
    }     

    public boolean isEstado_Dire_est() {
        return estado_Dire_est;
    }

    public void setEstado_Dire_est(boolean estado_Dire_est) {
        this.estado_Dire_est = estado_Dire_est;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public coleccion_direccion_gestion getObj_direccion_gestion() {
        return obj_direccion_gestion;
    }

    public void setObj_direccion_gestion(coleccion_direccion_gestion obj_direccion_gestion) {
        this.obj_direccion_gestion = obj_direccion_gestion;
    }
           
           

    public int getSec() {
        return sec;
    }

    public void setSec(int sec) {
        this.sec = sec;
    }

    public int getNum_unidades() {
        return num_unidades;
    }

    public void setNum_unidades(int num_unidades) {
        this.num_unidades = num_unidades;
    }

    public int getSecuncia_vec_unidades() {
        return Secuncia_vec_unidades;
    }

    public void setSecuncia_vec_unidades(int Secuncia_vec_unidades) {
        this.Secuncia_vec_unidades = Secuncia_vec_unidades;
    }

    public boolean isEstado_guardar() {
        return estado_guardar;
    }

    public void setEstado_guardar(boolean estado_guardar) {
        this.estado_guardar = estado_guardar;
    }

    public boolean isEstado_empezar() {
        return estado_empezar;
    }

    public void setEstado_empezar(boolean estado_empezar) {
        this.estado_empezar = estado_empezar;
    }

    public boolean isVisible_nom_nivela() {
        return visible_nom_nivela;
    }

    public void setVisible_nom_nivela(boolean visible_nom_nivela) {
        this.visible_nom_nivela = visible_nom_nivela;
    }

    public int getActi_codigo() {
        return Acti_codigo;
    }

    public void setActi_codigo(int Acti_codigo) {
        this.Acti_codigo = Acti_codigo;
    }

    public int getCodigo_compo() {
        return codigo_compo;
    }

    public void setCodigo_compo(int codigo_compo) {
        this.codigo_compo = codigo_compo;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getCodigo_autori_inme() {
        return codigo_autori_inme;
    }

    public void setCodigo_autori_inme(int codigo_autori_inme) {
        this.codigo_autori_inme = codigo_autori_inme;
    }

    public coleccion_valoracion getObj_valoracion() {
        return obj_valoracion;
    }

    public void setObj_valoracion(coleccion_valoracion obj_valoracion) {
        this.obj_valoracion = obj_valoracion;
    }

    public coleccion_actividades getObj_actividades() {
        return obj_actividades;
    }

    public void setObj_actividades(coleccion_actividades obj_actividades) {
        this.obj_actividades = obj_actividades;
    }

    public coleccion_preguntas_compo getObj_preguta_compo() {
        return obj_preguta_compo;
    }

    public void setObj_preguta_compo(coleccion_preguntas_compo obj_preguta_compo) {
        this.obj_preguta_compo = obj_preguta_compo;
    }
           
           

    public boolean isEstado_buscar() {
        return estado_buscar;
    }

    public void setEstado_buscar(boolean estado_buscar) {
        this.estado_buscar = estado_buscar;
    }

    public int getCodigo_profe() {
        return codigo_profe;
    }

    public void setCodigo_profe(int codigo_profe) {
        this.codigo_profe = codigo_profe;
    }

    public Date getFecha_aux() {
        return fecha_aux;
    }

    public void setFecha_aux(Date fecha_aux) {
        this.fecha_aux = fecha_aux;
    }

    public String getFecha_naci() {
        return fecha_naci;
    }

    public void setFecha_naci(String fecha_naci) {
        this.fecha_naci = fecha_naci;
    }

    public String getProfe_nom_visible() {
        return profe_nom_visible;
    }

    public void setProfe_nom_visible(String profe_nom_visible) {
        this.profe_nom_visible = profe_nom_visible;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public coleccion_eval_profe getObj_eval_profe() {
        return obj_eval_profe;
    }

    public void setObj_eval_profe(coleccion_eval_profe obj_eval_profe) {
        this.obj_eval_profe = obj_eval_profe;
    }

    public coleccion_coeevaluador_evaluado getObj_coeva_evuado() {
        return obj_coeva_evuado;
    }

    public void setObj_coeva_evuado(coleccion_coeevaluador_evaluado obj_coeva_evuado) {
        this.obj_coeva_evuado = obj_coeva_evuado;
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
    
   cargar_lista_dir_orga();
 }else 
 {
 
   FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Autenificacion" ,""));
  
 }

}
    
    //Zona Nueva
    
       public void cargar_lista_()
    {
    estado_empezar=false;
    obj_eval_profe.cargar_datos_eval_profe(this.codigo_profe,obj_est_profe.cargar_eval_estudiante(String.valueOf(this.codigo_profe)),unidad_orga_ref_nivel);
    }
    //Fuera Zona Nueva
    
    
      public bean_directivos() {
        
        obj_pefe_list_miembro.cargar_profe_todos();
    }
    
   
    int  proyec_cod;
    int  unidad_orga_ref_nivel;
    int carrera_comicion; 
    public void cargar_lista_miembros()
    {
        carrera_comicion=0; 
    int cont;
    int periodo_codigo; 
     int  unidad_orga_cod= obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getUnidad_orga_cod();
     proyec_cod=  obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getProyecto_cod();
     String unidad_orga_nom= obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getUnidad_orga_nom();
    unidad_orga_ref_nivel= obj_direccion_gestion.getMap__nivel_unidad_orga_docente_e().get(index).getUnidad_orga_cod();
     
     if (unidad_orga_nom.equals("COORDINADOR DE CARRERA"))
     {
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
    
   
    
    public void cargar_activiadades_profe()
    {
        
    //     obj_eval_profe.cargar_datos_eval_profe(this.codigo_profe,obj_est_profe.cargar_eval_estudiante(String.valueOf(this.codigo_profe)));
      cargar_lista_();
        
   obj_coeva_evuado.lista_de_docent_evalaudos(carrera_comicion,codigo_profe, proyec_cod,unidad_orga_ref_nivel);
    
    }
    
      public void cargar_lista_dir_orga()
    {
        obj_direccion_gestion.lista_x_profe_evaluacion(codigo_profe);
        ///
  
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
    
}
