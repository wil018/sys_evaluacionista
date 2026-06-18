/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;


import coleccion.coleccion_direccion_gestion;
import coleccion.Coleccion_tipo_compo;
import javax.faces.application.FacesMessage;
import modelo.unidad_organi;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;
import org.primefaces.component.datatable.DataTable;

/**
 *
 * @author Fabian
 */
@ManagedBean
@javax.faces.bean.ViewScoped
public class bean_unidad_orga {
    
    private  org.primefaces.component.datatable.DataTable tabla;
    int unidad_orga_nivel=0;
    int unidad_orga_ref_nivel=0;
    int cod_tip_compo;
    boolean Unidad_orga_estado;
    int unidad_orga_cod;
    String unidad_orga_nom="";
    int tipo_compo_cod;
    String unidad_orga_desc="";
    int periodo_cod;
    boolean  visible_nom_nivela;
    
    String salto_linea;

    coleccion_direccion_gestion obj_unidad_orga=new coleccion_direccion_gestion();
    Coleccion_tipo_compo obj_tipo_compo=new Coleccion_tipo_compo();

    public String getSalto_linea() {
        return salto_linea;
    }

    public void setSalto_linea(String salto_linea) {
        this.salto_linea = salto_linea;
    }

    
    public boolean isVisible_nom_nivela() {
        return visible_nom_nivela;
    }

    public void setVisible_nom_nivela(boolean visible_nom_nivela) {
        this.visible_nom_nivela = visible_nom_nivela;
    }
    
    

    public int getUnidad_orga_nivel() {
        return unidad_orga_nivel;
    }

    public void setUnidad_orga_nivel(int unidad_orga_nivel) {
        this.unidad_orga_nivel = unidad_orga_nivel;
    }

    public int getUnidad_orga_ref_nivel() {
        return unidad_orga_ref_nivel;
    }

    public void setUnidad_orga_ref_nivel(int unidad_orga_ref_nivel) {
        this.unidad_orga_ref_nivel = unidad_orga_ref_nivel;
    }

  

  

    public boolean isUnidad_orga_estado() {
        return Unidad_orga_estado;
    }

    public void setUnidad_orga_estado(boolean Unidad_orga_estado) {
        this.Unidad_orga_estado = Unidad_orga_estado;
    }

    
    public int getCod_tip_compo() {
        return cod_tip_compo;
    }

    public void setCod_tip_compo(int cod_tip_compo) {
        this.cod_tip_compo = cod_tip_compo;
    }

    
    public int getUnidad_orga_cod() {
        return unidad_orga_cod;
    }

    public void setUnidad_orga_cod(int unidad_orga_cod) {
        this.unidad_orga_cod = unidad_orga_cod;
    }

    public String getUnidad_orga_nom() {
        return unidad_orga_nom;
    }

    public void setUnidad_orga_nom(String unidad_orga_nom) {
        this.unidad_orga_nom = unidad_orga_nom;
    }

    public int getTipo_compo_cod() {
        return tipo_compo_cod;
    }

    public void setTipo_compo_cod(int tipo_compo_cod) {
        this.tipo_compo_cod = tipo_compo_cod;
    }

    public String getUnidad_orga_desc() {
        return unidad_orga_desc;
    }

    public void setUnidad_orga_desc(String unidad_orga_desc) {
        this.unidad_orga_desc = unidad_orga_desc;
    }

    public int getPeriodo_cod() {
        return periodo_cod;
    }

    public void setPeriodo_cod(int periodo_cod) {
        this.periodo_cod = periodo_cod;
    }

    public DataTable getTabla() {
        return tabla;
    }

    public void setTabla(DataTable tabla) {
        this.tabla = tabla;
    }

    public Coleccion_tipo_compo getObj_tipo_compo() {
        return obj_tipo_compo;
    }

    public void setObj_tipo_compo(Coleccion_tipo_compo obj_tipo_compo) {
        this.obj_tipo_compo = obj_tipo_compo;
    }

    public coleccion_direccion_gestion getObj_unidad_orga() {
        return obj_unidad_orga;
    }

    public void setObj_unidad_orga(coleccion_direccion_gestion obj_unidad_orga) {
        this.obj_unidad_orga = obj_unidad_orga;
    }

    public bean_unidad_orga() {
        obj_tipo_compo.lista_tip_compo();
         campos_en_blanco();
    }
    
    public boolean campos_llenos()
    { boolean  ban=true;
     if (unidad_orga_nom.equals("") ||   unidad_orga_desc.equals("") || tipo_compo_cod<=0 || unidad_orga_nivel<=0 )
     {
     ban=false;
     
     }
    return ban;
    
    }
    
    
    public void campos_en_blanco()
    {
        Unidad_orga_estado=false;
        unidad_orga_cod=0;
        unidad_orga_nom="";
        tipo_compo_cod=0;
        unidad_orga_desc="";
        periodo_cod=0;
        unidad_orga_nivel=0;
        unidad_orga_ref_nivel=0;
        visible_nom_nivela=false;
        cargar_lista_nivel();
    }
    
    public void cargar_lista_nivel()
    {
        if (unidad_orga_nivel>1)
        {
            salto_linea= "\n";
         visible_nom_nivela=true;
          obj_unidad_orga.lista_nivel(unidad_orga_nivel-1);
        }else 
        {
            salto_linea="";
        visible_nom_nivela=false;
         unidad_orga_ref_nivel=0;
        }
        
   
    }

      public void guradar()
    {
        if (campos_llenos())
        {
        obj_unidad_orga.guradar(unidad_orga_cod,unidad_orga_nom.toUpperCase(), unidad_orga_desc.toUpperCase(), tipo_compo_cod,
                Unidad_orga_estado, unidad_orga_nivel,unidad_orga_ref_nivel);
        obj_unidad_orga.lista();
        campos_en_blanco();
        }else 
        {
         FacesMessage msg=null;
            msg = new FacesMessage("Por favor compruebe","Existen campos vacios");
            FacesContext.getCurrentInstance().addMessage(null, msg);  
        
        }
        
        cargar_lista_nivel();
    }
     public void borrar()
    {
        obj_unidad_orga.Borrar(unidad_orga_cod);
        obj_unidad_orga.lista();
        campos_en_blanco();
        cargar_lista_nivel();
    }
     
       public void cancelar()
    {
    campos_en_blanco();
    cargar_lista_nivel();
    }
       public void cheketbox()
       {
       
       }
       
        public void selec()
    {
      
        unidad_organi obj_unidad_organi1=new unidad_organi();
         obj_unidad_organi1 =(unidad_organi) tabla.getRowData();   
         this.unidad_orga_cod= obj_unidad_organi1.getUnidad_orga_cod();
         this.tipo_compo_cod=obj_unidad_organi1.getTipo_como_cod();
         this.unidad_orga_nom=obj_unidad_organi1.getUnidad_orga_nom();
         this.unidad_orga_desc=obj_unidad_organi1.getUnidad_orga_desc();
         this.periodo_cod=obj_unidad_organi1.getUnidad_orga_nivel();
         this.Unidad_orga_estado=obj_unidad_organi1.isUnidad_orga_estado();
         this.unidad_orga_nivel=obj_unidad_organi1.getUnidad_orga_nivel();
         this.unidad_orga_ref_nivel=obj_unidad_organi1.getUnidad_orga_ref_nivel();
         this.unidad_orga_nivel=obj_unidad_organi1.getUnidad_orga_nivel();
         this.unidad_orga_ref_nivel=obj_unidad_organi1.getUnidad_orga_ref_nivel();
         
            cargar_lista_nivel();
    }
    
}
