/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import coleccion.coleccion_coeva_datos_profesor;
import javax.faces.bean.ManagedBean;
import coleccion.coleccion_perio_carrera;
import coleccion.coleccion_compo;
import coleccion.coleccion_direccion_gestion;
import coleccion.coleccion_eval_profe;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import modelo.datos_eval_profe;
import org.primefaces.component.datatable.DataTable;

/**
 *
 * @author Fabian
 */

@ManagedBean
@javax.faces.bean.ViewScoped
public class bean_profe_coeva_a {
     coleccion_eval_profe obj_eval_profe=new coleccion_eval_profe();
    coleccion_perio_carrera obj_carrera=new coleccion_perio_carrera();
    coleccion_direccion_gestion obj_direc_gest_docente=new coleccion_direccion_gestion();
    coleccion_compo obj_componentes=new coleccion_compo();
    coleccion_coeva_datos_profesor obj_pefe_carrera=new coleccion_coeva_datos_profesor();
    coleccion_coeva_datos_profesor obj_pefe_carrera_auxi=new coleccion_coeva_datos_profesor();
    
    
     
     public ArrayList<datos_eval_profe> lis_data_profes=new ArrayList<datos_eval_profe>();
     
     
    private  org.primefaces.component.datatable.DataTable tabla_coeval;
   
  boolean periodo_estado=true;
   boolean Dir_ges_estado=true;
    boolean unidad_gestion=true; 
    boolean carreras_estado=true;
    boolean boton_guardar=true;
    int cod_periodo_car;
    int cod_componete;
    Date fec_ini;
    Date Fecha_fin;
    String ced_profe;
    int profe_cod;
    String nom_carrera;
    int ambito_cod;
    int i;
    String prof_nom_ape_evaluado;
    boolean bandera_comienza = true;
    boolean bandera_realiza =true;
    
    int peri_cod;
    int unidad_orga_cod;
    int secuancia_unidad_gestion;
    int proyec_cod;
    ////////////////////////////////////////////////
    String Cedula ;
     private String fecha_naci;
     boolean estado_buscar=false;
    int codigo_profe;
    String profe_nom_visible;
////////////////////////////////////////////////

    public boolean isDir_ges_estado() {
        return Dir_ges_estado;
    }

    public void setDir_ges_estado(boolean Dir_ges_estado) {
        this.Dir_ges_estado = Dir_ges_estado;
    }

    
    public boolean isPeriodo_estado() {
        return periodo_estado;
    }

    public void setPeriodo_estado(boolean periodo_estado) {
        this.periodo_estado = periodo_estado;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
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

    public int getCodigo_profe() {
        return codigo_profe;
    }

    public void setCodigo_profe(int codigo_profe) {
        this.codigo_profe = codigo_profe;
    }

    public String getProfe_nom_visible() {
        return profe_nom_visible;
    }

    public void setProfe_nom_visible(String profe_nom_visible) {
        this.profe_nom_visible = profe_nom_visible;
    }
    
    
///////////////////////////////////////////////
    public ArrayList<datos_eval_profe> getLis_data_profes() {
        return lis_data_profes;
    }

    public void setLis_data_profes(ArrayList<datos_eval_profe> lis_data_profes) {
        this.lis_data_profes = lis_data_profes;
    }

    public int getSecuancia_unidad_gestion() {
        return secuancia_unidad_gestion;
    }

    public void setSecuancia_unidad_gestion(int secuancia_unidad_gestion) {
        this.secuancia_unidad_gestion = secuancia_unidad_gestion;
    }

    public int getCod_periodo_car() {
        return cod_periodo_car;
    }

    public void setCod_periodo_car(int cod_periodo_car) {
        this.cod_periodo_car = cod_periodo_car;
    }

    public boolean isBoton_guardar() {
        return boton_guardar;
    }

    public void setBoton_guardar(boolean boton_guardar) {
        this.boton_guardar = boton_guardar;
    }

    public DataTable getTabla_coeval() {
        return tabla_coeval;
    }

    public void setTabla_coeval(DataTable tabla_coeval) {
        this.tabla_coeval = tabla_coeval;
    }

    public boolean isCarreras_estado() {
        return carreras_estado;
    }

    public void setCarreras_estado(boolean carreras_estado) {
        this.carreras_estado = carreras_estado;
    }

    public boolean isUnidad_gestion() {
        return unidad_gestion;
    }

    public void setUnidad_gestion(boolean unidad_gestion) {
        this.unidad_gestion = unidad_gestion;
    }
    

    public int getUnidad_orga_cod() {
        return unidad_orga_cod;
    }

    public void setUnidad_orga_cod(int unidad_orga_cod) {
        this.unidad_orga_cod = unidad_orga_cod;
    }
 

    public coleccion_coeva_datos_profesor getObj_pefe_carrera_auxi() {
        return obj_pefe_carrera_auxi;
    }

    public void setObj_pefe_carrera_auxi(coleccion_coeva_datos_profesor obj_pefe_carrera_auxi) {
        this.obj_pefe_carrera_auxi = obj_pefe_carrera_auxi;
    }
     

    public coleccion_direccion_gestion getObj_direc_gest_docente() {
        return obj_direc_gest_docente;
    }

    public void setObj_direc_gest_docente(coleccion_direccion_gestion obj_direc_gest_docente) {
        this.obj_direc_gest_docente = obj_direc_gest_docente;
    }
    

    public int getProfe_cod() {
        return profe_cod;
    }

    public void setProfe_cod(int profe_cod) {
        this.profe_cod = profe_cod;
    }
    

    public int getPeri_cod() {
        return peri_cod;
    }

    public void setPeri_cod(int peri_cod) {
        this.peri_cod = peri_cod;
    }

    
    public coleccion_compo getObj_componentes() {
        return obj_componentes;
    }

    public void setObj_componentes(coleccion_compo obj_componentes) {
        this.obj_componentes = obj_componentes;
    }

    public coleccion_coeva_datos_profesor getObj_pefe_carrera() {
        return obj_pefe_carrera;
    }

    public void setObj_pefe_carrera(coleccion_coeva_datos_profesor obj_pefe_carrera) {
        this.obj_pefe_carrera = obj_pefe_carrera;
    }

    public coleccion_perio_carrera getObj_carrera() {
        return obj_carrera;
    }

    public int getCod_componete() {
        return cod_componete;
    }

    public void setCod_componete(int cod_componete) {
        this.cod_componete = cod_componete;
    }
    
    public void setObj_carrera(coleccion_perio_carrera obj_carrera) {
        this.obj_carrera = obj_carrera;
    }



    public Date getFec_ini() {
        return fec_ini;
    }

    public void setFec_ini(Date fec_ini) {
        this.fec_ini = fec_ini;
    }

    public Date getFecha_fin() {
        return Fecha_fin;
    }

    public void setFecha_fin(Date Fecha_fin) {
        this.Fecha_fin = Fecha_fin;
    }

    public String getCed_profe() {
        return ced_profe;
    }

    public void setCed_profe(String ced_profe) {
        this.ced_profe = ced_profe;
    }

    public String getNom_carrera() {
        return nom_carrera;
    }

    public void setNom_carrera(String nom_carrera) {
        this.nom_carrera = nom_carrera;
    }
    
    public void cargar_datos_unida_orga()
    {
       
        obj_direc_gest_docente.lista_cooevalaucio_por_profe(codigo_profe);
        int num=obj_direc_gest_docente.getList_nivel_unidad_orga_docente().size();
        int profe_cod1;
        for (int j = 0; j < num; j++) {
            profe_cod1= obj_direc_gest_docente.getList_nivel_unidad_orga_docente().get(j).getProfe_cod();
            obj_direc_gest_docente.getList_nivel_unidad_orga_docente().get(j).setProfe_nom(obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(profe_cod1).getApes_noms());
         
        }
         this.estado_buscar=true;
    }
    
    public void caragar_segun_carrera()
    {
     obj_pefe_carrera.cargar_profe_carrera(cod_periodo_car);
    }
    
    public bean_profe_coeva_a() {
       ///////////////////////////////////////////////////////////////
       obj_pefe_carrera_auxi.cargar_profe_todos();
       
       
    }
    
    
    public void cargar_segun_carrera(){
       
     unidad_orga_cod= obj_direc_gest_docente.getMap__nivel_unidad_orga_docente_e().get(secuancia_unidad_gestion).getUnidad_orga_cod();
      proyec_cod=  obj_direc_gest_docente.getMap__nivel_unidad_orga_docente_e().get(secuancia_unidad_gestion).getProyecto_cod();

        this.boton_guardar=false;

        if (unidad_orga_cod==35)
        {  
         carreras_estado=false;
        
        }else 
        {
            carreras_estado=true;
            
        obj_pefe_carrera.lista_profes_actividad(unidad_orga_cod,proyec_cod );
        String Ape_nom_1="";
        String apes_noms="";
        int cod_1 =0;
        
       int a= obj_pefe_carrera.getLis_peri_mate_coeval().size();
        for (int j = 0; j < a; j++) {
            
            cod_1 =obj_pefe_carrera.getLis_peri_mate_coeval().get(j).getProfe_codigo();
            
             Ape_nom_1=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_1).getPer_identificacion();
            obj_pefe_carrera.lis_peri_mate_coeval.get(j).setPer_identificacion(Ape_nom_1);
                
            Ape_nom_1=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_1).getPer_primerapellido();
            obj_pefe_carrera.lis_peri_mate_coeval.get(j).setPer_primerapellido(Ape_nom_1);
            
            apes_noms=Ape_nom_1;
            
            Ape_nom_1=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_1).getPer_segundoapellido();
            obj_pefe_carrera.lis_peri_mate_coeval.get(j).setPer_segundoapellido(Ape_nom_1);
            apes_noms=apes_noms+" "+Ape_nom_1;
            
             Ape_nom_1=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_1).getPer_primernombre();
            obj_pefe_carrera.lis_peri_mate_coeval.get(j).setPer_primernombre(Ape_nom_1);
            apes_noms=apes_noms+" "+Ape_nom_1;
            
             Ape_nom_1=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_1).getPer_segundonombre();
            obj_pefe_carrera.lis_peri_mate_coeval.get(j).setPer_segundonombre(Ape_nom_1);
             apes_noms=apes_noms+" "+Ape_nom_1;
             obj_pefe_carrera.lis_peri_mate_coeval.get(j).setApes_noms(apes_noms);
           
            if (a==1)
            {
                 lis_data_profes=obj_pefe_carrera_auxi.lis_peri_mate;
            }else 
            {
                  lis_data_profes=obj_pefe_carrera.lis_peri_mate_coeval;
            }

             
        }
       
        
        }
     
    }   
    
    public void carreras()
    {
    
     obj_pefe_carrera.cargar_profe_carrera(cod_periodo_car);

       obj_pefe_carrera.lis_peri_mate_coeval =obj_pefe_carrera.lis_peri_mate;
       lis_data_profes=obj_pefe_carrera.lis_peri_mate_coeval;
     
    }
    
   
    
    public void guradar_coevalu()
    {     
        
        boolean ban=true;
        String prof_ced_evaluador; 
        String prof_nom_ape_evaluador;
        String prof_ced_evaluado;
        String prof_nom_ape_evaluado;
        int car_codigo;
        int compo_cod;
       int  profe_evaluador_cod;
        int profe_evaluado_cod;
        String var_variabel;
          
            int a;
           int C;
           int E;
     
         
        a=obj_pefe_carrera.getLis_peri_mate_coeval().size();
        for (int j = 0; j < a; j++) {
            
            C =obj_pefe_carrera.getLis_peri_mate_coeval().get(j).getProfe_cod_evaluado();
            E=obj_pefe_carrera.getLis_peri_mate_coeval().get(j).getProfe_codigo();
           if (C==0 || E==C)
           {
            ban=false;
            FacesMessage msg=null;
            msg = new FacesMessage("", "(No a seleccione todos los Ítems) o (Coinciden EVALUADOR con EVALUADO)");
            FacesContext.getCurrentInstance().addMessage(null, msg);
           break;
           }
           }
        compo_cod=obj_pefe_carrera.lis_peri_mate_coeval.get(0).getTipo_copmo_cod();
           if (ban)
           {
            car_codigo=obj_pefe_carrera.lis_peri_mate_coeval.get(0).getProyecto_cod();
            if (car_codigo==0){
             car_codigo=obj_pefe_carrera.lis_peri_mate_coeval.get(0).getCar_codigo();
            }
               
             if (obj_pefe_carrera.borrar(unidad_orga_cod,compo_cod, this.peri_cod,car_codigo).equals(""))
                     {}
             else { FacesMessage msg=null;
            msg = new FacesMessage("", "Guardado");
            FacesContext.getCurrentInstance().addMessage(null, msg);}
               
               
               for (int k = 0; k < a; k++) 
               {

            int cod_prof_evaluador=obj_pefe_carrera.lis_peri_mate_coeval.get(k).getProfe_cod_evaluado();
            prof_ced_evaluador=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_prof_evaluador).getPer_identificacion();
            var_variabel=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_prof_evaluador).getPer_primerapellido();
            var_variabel=var_variabel+" "+obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_prof_evaluador).getPer_segundoapellido();
            var_variabel=var_variabel+" "+obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_prof_evaluador).getPer_primernombre();
            var_variabel=var_variabel+" "+obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_prof_evaluador).getPer_segundonombre();
            prof_nom_ape_evaluador=var_variabel;
            prof_ced_evaluado= obj_pefe_carrera.lis_peri_mate_coeval.get(k).getPer_identificacion();
            prof_nom_ape_evaluado=obj_pefe_carrera.lis_peri_mate_coeval.get(k).getApes_noms();
            compo_cod=obj_pefe_carrera.lis_peri_mate_coeval.get(k).getTipo_copmo_cod();
            profe_evaluador_cod=obj_pefe_carrera_auxi.getMap__datos_eval_profe().get(cod_prof_evaluador).getProfe_codigo();
            profe_evaluado_cod =  obj_pefe_carrera.lis_peri_mate_coeval.get(k).getProfe_codigo();
               obj_pefe_carrera.grabar_coevalaucio(this.peri_cod, prof_ced_evaluador, prof_nom_ape_evaluador, prof_ced_evaluado, prof_nom_ape_evaluado, compo_cod, profe_evaluador_cod, profe_evaluado_cod,this.unidad_orga_cod, car_codigo);
            }

                boton_guardar=true;
                unidad_orga_cod=0;
                secuancia_unidad_gestion=0;
                proyec_cod=0;
                carreras_estado=true;
                lis_data_profes.clear();
                 
           }
            
        
         
         
        
        
    
    }
    
    
    
    /////////////////////////////////////////////////////////
    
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
      periodo_estado=false;
      unidad_gestion=false;
     String jose="jose";
   
    //Auil llamr a la lista del profesor 
 //  cargar_lista_();
 }else 
 {
 
   FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Autenificacion" ,""));
  
 }

}
    
    
    
}
