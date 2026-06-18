package bean;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import javax.faces.bean.ManagedBean;

import coleccion.coleccion_designa_actividades;
import coleccion.coleccion_direccion_gestion;
import coleccion.coleccion_eval_profe;
import coleccion.coleccion_periodo_evaluacion;
import coleccion.coleccion_perio_carrera;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import modelo.designa_actividades;
import org.primefaces.component.datatable.DataTable;
import coleccion.coleccion_proyectos;

/**
 *
 * @author Fabian
 */
@ManagedBean
@javax.faces.bean.ViewScoped
public class auto_evaluacion_config {
    private  org.primefaces.component.datatable.DataTable tabla;
    
    boolean estado_todos= false;
    int activ_cod;
    int Peri_cod;
    int profe_cod;
    int dir_ges_cod;
    String  tipo_actividad="";
    int proyec_cod;
    String proyec_nom;
    int activ_horas;
    String profe_cedula="";
    int Total_horas;
    
    boolean bandera_comienza = true;
    boolean bandera_realiza =true;
    
    
   bean_usuario_clave obj_usuario_clave=new bean_usuario_clave();    
   boolean estado_usuario_clave =false;
   boolean estodo_periodo=true;
  boolean estado_docentes=true;
  boolean estado_grup_preyect=true;
  boolean estado_direc_gestion=true;
  String cedula ;
  String clave;
    
    
    
    
      
    
    
    
    coleccion_proyectos obj_proyectos=new  coleccion_proyectos();    
    coleccion_eval_profe obj_profe=new coleccion_eval_profe();
    coleccion_periodo_evaluacion obj_perio_eval=new coleccion_periodo_evaluacion();
    coleccion_direccion_gestion obj_direc_gesti=new coleccion_direccion_gestion();
    coleccion_designa_actividades obj_designa_acti=new coleccion_designa_actividades();

    public boolean isEstado_usuario_clave() {
        return estado_usuario_clave;
    }

    public void setEstado_usuario_clave(boolean estado_usuario_clave) {
        this.estado_usuario_clave = estado_usuario_clave;
    }

    public boolean isEstodo_periodo() {
        return estodo_periodo;
    }

    public void setEstodo_periodo(boolean estodo_periodo) {
        this.estodo_periodo = estodo_periodo;
    }

    public boolean isEstado_docentes() {
        return estado_docentes;
    }

    public void setEstado_docentes(boolean estado_docentes) {
        this.estado_docentes = estado_docentes;
    }

    public boolean isEstado_grup_preyect() {
        return estado_grup_preyect;
    }

    public void setEstado_grup_preyect(boolean estado_grup_preyect) {
        this.estado_grup_preyect = estado_grup_preyect;
    }

    public boolean isEstado_direc_gestion() {
        return estado_direc_gestion;
    }

    public void setEstado_direc_gestion(boolean estado_direc_gestion) {
        this.estado_direc_gestion = estado_direc_gestion;
    }
    
    

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
  

    
    
    public coleccion_proyectos getObj_proyectos() {
        return obj_proyectos;
    }

    public void setObj_proyectos(coleccion_proyectos obj_proyectos) {
        this.obj_proyectos = obj_proyectos;
    }

    public int getProyec_cod() {
        return proyec_cod;
    }

    public void setProyec_cod(int proyec_cod) {
        this.proyec_cod = proyec_cod;
    }



    public int getTotal_horas() {
        return Total_horas;
    }

    public void setTotal_horas(int Total_horas) {
        this.Total_horas = Total_horas;
    }

    
    
    public DataTable getTabla() {
        return tabla;
    }

    public void setTabla(DataTable tabla) {
        this.tabla = tabla;
    }

    public coleccion_eval_profe getObj_profe() {
        return obj_profe;
    }

    public void setObj_profe(coleccion_eval_profe obj_profe) {
        this.obj_profe = obj_profe;
    }

    public boolean isEstado_todos() {
        return estado_todos;
    }

    public void setEstado_todos(boolean estado_todos) {
        this.estado_todos = estado_todos;
    }

    public int getActiv_horas() {
        return activ_horas;
    }

    public void setActiv_horas(int activ_horas) {
        this.activ_horas = activ_horas;
    }

    public String getTipo_actividad() {
        return tipo_actividad;
    }

    public void setTipo_actividad(String tipo_actividad) {
        this.tipo_actividad = tipo_actividad;
    }

    public coleccion_periodo_evaluacion getObj_perio_eval() {
        return obj_perio_eval;
    }

    public void setObj_perio_eval(coleccion_periodo_evaluacion obj_perio_eval) {
        this.obj_perio_eval = obj_perio_eval;
    }

    
    public coleccion_designa_actividades getObj_designa_acti() {
        return obj_designa_acti;
    }

    public void setObj_designa_acti(coleccion_designa_actividades obj_designa_acti) {
        this.obj_designa_acti = obj_designa_acti;
    }

    public int getDir_ges_cod() {
        return dir_ges_cod;
    }

    public void setDir_ges_cod(int dir_ges_cod) {
        this.dir_ges_cod = dir_ges_cod;
    }
    

    public int getProfe_cod() {
        return profe_cod;
    }

    public void setProfe_cod(int profe_cod) {
        this.profe_cod = profe_cod;
    }

    public coleccion_direccion_gestion getObj_direc_gesti() {
        return obj_direc_gesti;
    }

    public void setObj_direc_gesti(coleccion_direccion_gestion obj_direc_gesti) {
        this.obj_direc_gesti = obj_direc_gesti;
    }

    public int getPeri_cod() {
        return Peri_cod;
    }

    public void setPeri_cod(int Peri_cod) {
        this.Peri_cod = Peri_cod;
    }

    public String getProfe_cedula() {
        return profe_cedula;
    }

    public void setProfe_cedula(String profe_cedula) {
        this.profe_cedula = profe_cedula;
    }


    public auto_evaluacion_config() {
        obj_proyectos.listar_todos();
 
    }
    
    
    public void verifica_calve()
    {
    
         if (obj_usuario_clave.buscar_cedula_fecha(cedula, clave))
     {
       estado_usuario_clave =true;
        estodo_periodo=false;
        estado_docentes=false;
        estado_grup_preyect=false;
        estado_direc_gestion=false;
     
     }else 
     {
         estado_usuario_clave =true;
   
     }
        
        
    
    }
    
    public void valor()
    {
    int a= this.Peri_cod;
    }
    
    public void mostrar_todos_chek()
    {
        if (estado_todos)
        {
        obj_designa_acti.listar_desig_acti(obj_profe.getMap_eval_profe(),obj_direc_gesti.getMap__direc_gest(),this.Peri_cod);
        Total_horas=obj_designa_acti.getTotal_horas();
        }
        else
        {
        obj_designa_acti.listar_desig_acti(obj_profe.getMap_eval_profe(),obj_direc_gesti.getMap__direc_gest(),this.Peri_cod,profe_cod);
         Total_horas=obj_designa_acti.getTotal_horas();
        }
    
    }
    
    public void cargar_listado_por_docentes()
    {
        mostrar_todos_chek();
    }

    public void guardar()
    {
        boolean bandera=true;
        
    
        if  ( profe_cod ==0  ||  dir_ges_cod==0 ||  Peri_cod ==0 ||  activ_horas == 0 )
        {
        bandera=false;
        }
   
        if(bandera)
        {
            this.profe_cedula=obj_profe.getMap_eval_profe().get(profe_cod).getPer_identificacion();
           if (obj_designa_acti.guardar(dir_ges_cod, profe_cod, profe_cedula,proyec_cod, activ_horas, this.Peri_cod).equals(""))
           {
             
           }else
           {
            FacesMessage msg=null;
            msg = new FacesMessage("Ya se encuentra  con actividades en esta DIRECCIÓN O GESTIÓN","");
            FacesContext.getCurrentInstance().addMessage(null, msg); 
           }
            mostrar_todos_chek();   
        }else
        {

            FacesMessage msg=null;
            msg = new FacesMessage("Por favor compruebe","Existen campos no seleccionados");
            FacesContext.getCurrentInstance().addMessage(null, msg);  
        }
    
    }
    public void campos_en_banlco()
    {
        activ_cod= 0;  
         Peri_cod=0;
         profe_cod=0;
         dir_ges_cod=0;
         activ_horas=0;
         proyec_cod=0;
         
    
    
    }
    
     public void actualizar()
    {
        boolean bandera=true;
         if  ( profe_cod ==0  ||  dir_ges_cod==0 ||  Peri_cod ==0 ||  activ_horas == 0 )
        {
        bandera=false;
        }
   
        if(bandera)
        {
        //obj_designa_acti.actualizar(Peri_cod, dir_ges_cod, profe_cod, proyec_nom, proyec_cod, Total_horas, Peri_cod);
       obj_designa_acti.actualizar(activ_cod, dir_ges_cod, profe_cod, profe_cedula, proyec_cod, activ_horas, Peri_cod);
               campos_en_banlco();
        mostrar_todos_chek();   
        } else 
        {
         FacesMessage msg=null;
            msg = new FacesMessage("Por favor compruebe","Existen campos no seleccionados");
            FacesContext.getCurrentInstance().addMessage(null, msg);  
        }
    }
    
    public void listar()
    {
        
    }
    
    public void borrar()
    {
      
      obj_designa_acti.borar_desig_acti(activ_cod, Peri_cod);
      mostrar_todos_chek();
     
    }
    
     public void seleccionar_borrar()
    {    designa_actividades obj_desina_activi1=new designa_actividades();
         obj_desina_activi1 =(designa_actividades) tabla.getRowData();   
         activ_cod= obj_desina_activi1.getActiv_cod();  
         Peri_cod=obj_desina_activi1.getPeri_cod();
         profe_cod=obj_desina_activi1.getProfe_cod();
         dir_ges_cod=obj_desina_activi1.getDireccio_gestion_cod();
         activ_horas=obj_desina_activi1.getActiv_horas();
         proyec_cod=Integer.parseInt(obj_desina_activi1.getProyec_cod());
         
      
    
    }
   
    
}
