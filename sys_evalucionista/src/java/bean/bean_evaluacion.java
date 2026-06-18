/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import javax.faces.bean.ManagedBean;
import coleccion.coleccion_valoracion;
import coleccion.coleccion_preguntas_compo;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import coleccion.coleccion_eval_est;
import coleccion.coleccion_eval_profe;
import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import modelo.Cls_por_periodos_o_rango;

@ManagedBean
@ViewScoped

public class bean_evaluacion {
    
    private String  selcted;
    private int Selecion_radio;
    private String Cedula;
    private String eval_obser;
    private boolean estado_empieza=true;
    private boolean estado_gurda_sigue=true;
    private boolean estado_buscar=false;
    
    Cls_por_periodos_o_rango Obj_periodos_o_Rango=new Cls_por_periodos_o_rango();
    
    coleccion_eval_est obj_eval_est=new coleccion_eval_est();    
    coleccion_preguntas_compo obj_preguta_compo=new coleccion_preguntas_compo();
    coleccion_valoracion obj_valoracion=new coleccion_valoracion();
    coleccion_eval_profe obj_profe_list=new coleccion_eval_profe();
    
    
      conexiones.Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();

    public boolean isEstado_buscar() {
        return estado_buscar;
    }

    public void setEstado_buscar(boolean estado_buscar) {
        this.estado_buscar = estado_buscar;
    }
    
    

    public boolean isEstado_gurda_sigue() {
        return estado_gurda_sigue;
    }

    public void setEstado_gurda_sigue(boolean estado_gurda_sigue) {
        this.estado_gurda_sigue = estado_gurda_sigue;
    }

    public boolean isEstado_empieza() {
        return estado_empieza;
    }

    public void setEstado_empieza(boolean estado_empieza) {
        this.estado_empieza = estado_empieza;
    }

    public String getEval_obser() {
        return eval_obser;
    }

    public void setEval_obser(String eval_obser) {
        this.eval_obser = eval_obser;
    }

    public coleccion_eval_profe getObj_profe_list() {
        return obj_profe_list;
    }

    public void setObj_profe_list(coleccion_eval_profe obj_profe_list) {
        this.obj_profe_list = obj_profe_list;
    }
    
    public coleccion_eval_est getObj_eval_est() {
        return obj_eval_est;
    }

    public void setObj_eval_est(coleccion_eval_est obj_eval_est) {
        this.obj_eval_est = obj_eval_est;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public int getSelecion_radio() {
        return Selecion_radio;
    }

    public void setSelecion_radio(int Selecion_radio) {
        this.Selecion_radio = Selecion_radio;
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
    
    public bean_evaluacion() {


    }
    
    public void seleccion_profesor()
    { 
         obj_eval_est.listado_eval_estu.clear();
       if(Obj_periodos_o_Rango.isPeriodos_orango()) 
        {
        obj_eval_est.cargar_eval_estudiante(Cedula);
        
        }else
        {
             ArrayList<String> e=Obj_periodos_o_Rango.getLista_periodos();
            Iterator<String> nombreIterator = e.iterator();
            while(nombreIterator.hasNext())
            {
            String cod_periodo = nombreIterator.next();
           
            
         boolean estado=   obj_eval_est.por_periodos_cargar_eval_estudiante(Cedula, cod_periodo);
         
         
           
     
   
            }
        } 
    }
    
    
    
    public void argar_materias()
    {
        //obj_eval_est.cargar_eval_profe(Cedula) 0150607331
       
        if ( obj_eval_est.Sec_por_lote(Cedula))
        {    
             FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "No existe la cedula", ""));
                estado_buscar=false;
        }else 
        
        {
            //aqui el cambio------------------------------
            if(verificar_realizado_eval(Cedula,30))
            {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,"Ya realizo la Evaluacion", ""));
            
            }else 
             {   
            
         estado_empieza=false;
          estado_buscar=true;
        //estado_gurda_sigue=true;
             }
        
        }
        
    
    }
    
    int eval_secuencia=0;
    
    public void displayLocation() {
        estado_empieza=true;
        estado_gurda_sigue=false;
        FacesMessage msg=null;
        int num = obj_eval_est.listado_eval_estu.size();
        
        if (eval_secuencia<num)
        {
         msg = new FacesMessage("Esta evaluando a:", obj_eval_est.listado_eval_estu.get(eval_secuencia).getNom_ape_profesor()+" : "+ obj_eval_est.listado_eval_estu.get(eval_secuencia).getMat_nombre()); 
        }else 
        {
        msg = new FacesMessage("Evaluación Docente ","terminada por favor cierre la ventana"); 
         estado_gurda_sigue=true;
        } 
       
        FacesContext.getCurrentInstance().addMessage(null, msg);  
        
      // Menu para seleccionar la nota o calificacion por compneten  de evalaucion
        obj_valoracion.setCompo_cod(1);
        obj_valoracion.cargar_valoracion();
       //Preguntas por componete de evalaucion
        obj_preguta_compo.setCompo_cod(1);
        obj_preguta_compo.preguta_vs_compo();
        
    }
    
    private void volver_inico()
    { 
        try {
            FacesContext context=FacesContext.getCurrentInstance();
            context.getExternalContext().redirect("http://190.11.21.253:8080/sys_evaluacion_ista/");
            
        } catch (Exception e) {
        }
    
    
    }
    
    public void siguente_docente()
    {
        
        update();
      
    
    }
    
    
    private boolean verificar_realizado_eval(String Cedula_y,int perio_cod) 
    { boolean bandera=false;
    
     boolean ban=true;
            int valida_nota;
           Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
            obj_Cone.Conectar_Base();
            
            ResultSet rs= obj_Cone.consultar("SELECT  est_ced FROM evaluaciones where est_ced='"+Cedula_y+"' and perio_cod= '"+periodo_actual()+"' ");
            try {
             while (rs.next()) 
            {
                bandera=true;
            
            }
        } catch (Exception e) {
        }
            
           
          obj_Cone.Cerrar_Base();
        return bandera;
    }
    
     public int periodo_actual()
   {
       int num=0;
        obj_Cone.Conectar_Base();
        String Consulta="SELECT perio_cod \n" +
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
    
    
    public void update() {
    
            boolean ban=true;
            int valida_nota;
            Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
            obj_Cone.Conectar_Base();
            int perio_eval=periodo_actual();
        
        int j =obj_preguta_compo.List_pregunta.size();
        String est_ced=obj_eval_est.listado_eval_estu.get(0).getPer_identificacion();
        String est_nom_ape=obj_eval_est.listado_eval_estu.get(0).getNom_ape_estu();
        String prof_ced=obj_eval_est.listado_eval_estu.get(eval_secuencia).getCedula_profesor();
        String prof_nom_ape=obj_eval_est.listado_eval_estu.get(eval_secuencia).getNom_ape_profesor();
        // compbio por motivo que no se guadaba la cedula de l profeso
        int Profe_cod=obj_eval_est.listado_eval_estu.get(eval_secuencia).getMatp_profesor();
        
        String mat_cod =obj_eval_est.listado_eval_estu.get(eval_secuencia).getAlum_materia_cod();
        int  mat_cod1 =obj_eval_est.listado_eval_estu.get(eval_secuencia).getMat_peri_matp_numero();
        
        String mat_nom= obj_eval_est.listado_eval_estu.get(eval_secuencia).getMat_nombre();
        String mat_ciclo= obj_eval_est.listado_eval_estu.get(eval_secuencia).getMat_ciclo();
        String mat_paral= obj_eval_est.listado_eval_estu.get(eval_secuencia).getMat_peri_matp_paralelo();
        String mat_jor= obj_eval_est.listado_eval_estu.get(eval_secuencia).getJor_descripcion();
        int carrera_cod= obj_eval_est.listado_eval_estu.get(eval_secuencia).getCar_codigo();
        String carrera_nom= obj_eval_est.listado_eval_estu.get(eval_secuencia).getCar_descripcion();
        Date perio_fechini= obj_eval_est.listado_eval_estu.get(eval_secuencia).getPeriodo_fechainicio();
        Date perio_fechfin=obj_eval_est.listado_eval_estu.get(eval_secuencia).getPeriodo_fechafin();
        // se modifica por cambios en el estado de la
        //*****
        /****
         * /**
         */
      //  int perio_cod=obj_eval_est.listado_eval_estu.get(eval_secuencia).getPeriodo_codigo();
        
      
      
      
        //combio del codigo por el motivo que el sistema de evalaucio va por el segunda evalaciion y el sistema academico realiza rl primer periodo.
     //   perio_cod=2;
           for (int a = 0; a < obj_preguta_compo.List_pregunta.size(); a++) 
        {
            valida_nota=this.obj_preguta_compo.getList_pregunta().get(a).getNota();
            if (valida_nota==0)
            {
             ban=false;
            }
        }
           
           if (eval_obser.equals(""))
           {
             ban=false;
           
           }
        
        if (ban)
        {

        for (int i = 0; i < obj_preguta_compo.List_pregunta.size(); i++) 
        {
            int compo_cod=this.obj_preguta_compo.getList_pregunta().get(i).getCompo_cod();
         //   String compo_des=this.obj_preguta_compo.getList_pregunta().get(i).getCompo_des();
            int ambito_cod=this.obj_preguta_compo.getList_pregunta().get(i).getAmbito_cod();
          //  String ambito_des=this.obj_preguta_compo.getList_pregunta().get(i).getAmbito_desc();
            int pregu_cod=this.obj_preguta_compo.getList_pregunta().get(i).getPregunta_cod();
        //    String preg_des=this.obj_preguta_compo.getList_pregunta().get(i).getPregunta_des();
            int preg_nota=this.obj_preguta_compo.getList_pregunta().get(i).getNota();
            
            String scrip="INSERT INTO evaluaciones(" +
" compo_cod, ambito_cod, pregu_cod, perio_fechini, perio_fechfin, " +
" perio_cod, mate_cod, mate_des, ciclo_des, parale_des, carre_cod, " +
" carre_des, est_ced, est_nom_ape, prof_ced, prof_nom_ape, preg_nota, mat_jorna,eval_obser,cod_profe) " +
" VALUES "
     + "('"+compo_cod+"', '"+ambito_cod+"', '"+pregu_cod+"', '"+perio_fechini+"', '"+perio_fechfin+"','"+ perio_eval+"', " +
" '"+mat_cod1+"', '"+mat_nom+"', '"+mat_ciclo+"', '"+mat_paral+"','"+carrera_cod+"', '"+carrera_nom+"', " +
" '"+est_ced+"', '"+est_nom_ape+"','"+prof_ced+"', '"+prof_nom_ape+"', '"+preg_nota+"', '"+mat_jor+"', '"+eval_obser+"','"+Profe_cod+"');";
            
            obj_Cone.ejecutar_sql(scrip);
              eval_obser="";
        }
          
         
           
        eval_secuencia++;
        displayLocation();
      
           
    }
        
        else 
    {
    FacesMessage msg=null;
      FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Le falta preguntas por responder del Docente:", obj_eval_est.listado_eval_estu.get(eval_secuencia).getNom_ape_profesor()));
    }
        obj_Cone.Cerrar_Base();  
    }
 
//    public void info() {
//        //FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", "PrimeFaces Rocks."));
//    addMessage("Data updated");
//     }
//    
//     public void addMessage(String summary) {
//        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, null);
//        FacesContext.getCurrentInstance().addMessage(null, message);
//    }
//    
    
     
     
}
