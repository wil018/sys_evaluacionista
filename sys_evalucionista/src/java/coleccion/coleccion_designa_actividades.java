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
import com.sun.xml.xsom.impl.scd.Iterators;
import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;
import modelo.datos_eval_profe;
import modelo.designa_actividades;
import modelo.unidad_organi;
import coleccion.coleccion_proyectos;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;




public class coleccion_designa_actividades {
    
    int Total_horas;
    Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();

   coleccion_proyectos obj_proyectos=new coleccion_proyectos();
    
    ArrayList<designa_actividades> list_desig_acti=new ArrayList<>();

    public ArrayList<designa_actividades> getList_desig_acti() {
        return list_desig_acti;
    }

     public int getTotal_horas() {
        return Total_horas;
    }

    public void setTotal_horas(int Total_horas) {
        this.Total_horas = Total_horas;
    }
    
    public void setList_desig_acti(ArrayList<designa_actividades> list_desig_acti) {
        this.list_desig_acti = list_desig_acti;
    }

    public coleccion_designa_actividades() {
        obj_proyectos.listar_todos();
       
    }

     public  void listar_desig_acti(  Map<Integer, datos_eval_profe> map_eval_profe, Map<Integer, unidad_organi> map__direc_gest,int periodo_cod, int profe_cod)
     {
         this.Total_horas=0;
     list_desig_acti.clear();
     
     obj_Cone.Conectar_Base();
             
      ResultSet rs= obj_Cone.consultar("SELECT activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo,activ_horas, perio_cod FROM public.designa_actividades where perio_cod ='"+periodo_cod+"' and profe_cod = '"+profe_cod+"'" );
     try {
        while (rs.next()) 
        {
        designa_actividades obj_desig_activ=new designa_actividades();
        obj_desig_activ.setActiv_cod(rs.getInt(1));
        obj_desig_activ.setDireccio_gestion_cod(rs.getInt(2));
        obj_desig_activ.setProfe_cod(rs.getInt(3));
        obj_desig_activ.setProfe_nombre(map_eval_profe.get(rs.getInt(3)).getPer_primerapellido() 
                +" " + map_eval_profe.get(rs.getInt(3)).getPer_segundoapellido()
                + " "+ map_eval_profe.get(rs.getInt(3)).getPer_primernombre()
                +" "+map_eval_profe.get(rs.getInt(3)).getPer_segundonombre());
        obj_desig_activ.setDirec_gestio_nom(map__direc_gest.get(rs.getInt(2)).getUnidad_orga_nom());
        
        obj_desig_activ.setProfe_cedula(rs.getString(4));
        obj_desig_activ.setProyec_cod(rs.getString(5));
        obj_desig_activ.setActiv_horas(rs.getInt(6));
        this.Total_horas=this.Total_horas+rs.getInt(6);
        obj_desig_activ.setPeri_cod(rs.getInt(7));
                
        list_desig_acti.add(obj_desig_activ);
        }
         } catch (Exception e) {
             int a=1;
         }
      obj_Cone.Cerrar_Base();
     }
     
     
    public boolean verifica_repertidos(int perio_cod, int profe_cod,int direccio_gestion_cod )
    {  boolean bandera=true;
    
  
     obj_Cone.Conectar_Base();
    ResultSet rs= obj_Cone.consultar("SELECT * FROM designa_actividades where direccio_gestion_cod='"+direccio_gestion_cod+"'  "
             + "and  profe_cod ='"+profe_cod+"'  and perio_cod ='"+perio_cod+"' and activ_tipo='"+proyecto_codigo+"';");
        try {

             while(rs.next())
                 {
                     bandera=false;
                 }
        } catch (SQLException e) {
        }
    obj_Cone.Cerrar_Base();
        return bandera;
    }
     
     int proyecto_codigo;
     public String  guardar(int direccio_gestion_cod, int profe_cod, String profe_cedula, 
         int proyec_cod,int  activ_horas,int perio_cod)
     {
         String Mensaje="";
         
         proyecto_codigo=proyec_cod;
        if  (verifica_repertidos(perio_cod, profe_cod,direccio_gestion_cod))
                 
        {
    
     obj_Cone.Conectar_Base();
     obj_Cone.ejecutar_sql(  "INSERT INTO public.designa_actividades(\n" +
"            direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo, activ_horas, perio_cod)\n" +
"    VALUES ( '"+direccio_gestion_cod+"', '"+profe_cod+"', '"+profe_cedula+"', '"+proyec_cod+"', '"+activ_horas+"', '"+perio_cod+"');" );
     obj_Cone.Cerrar_Base();
     }
        else {
            Mensaje="Ya se encuentra  con actividades en esta DIRECCIÓN O GESTIÓN";
        
        }
        return Mensaje;
     }
     
      public  void listar_desig_acti(  Map<Integer, datos_eval_profe> map_eval_profe, Map<Integer, unidad_organi> map__direc_gest,int periodo_cod)
     {
     list_desig_acti.clear();
    
     obj_Cone.Conectar_Base();
             
      ResultSet rs= obj_Cone.consultar("SELECT activ_cod, direccio_gestion_cod, profe_cod, profe_cedula, activ_tipo,activ_horas, perio_cod FROM public.designa_actividades where perio_cod="+periodo_cod+"" );
     try {
        while (rs.next()) 
        {
        designa_actividades obj_desig_activ=new designa_actividades();
        obj_desig_activ.setActiv_cod(rs.getInt(1));
        obj_desig_activ.setDireccio_gestion_cod(rs.getInt(2));
        obj_desig_activ.setProfe_cod(rs.getInt(3));
        obj_desig_activ.setProfe_nombre(map_eval_profe.get(rs.getInt(3)).getPer_primerapellido() 
                +" " + map_eval_profe.get(rs.getInt(3)).getPer_segundoapellido()
                + " "+ map_eval_profe.get(rs.getInt(3)).getPer_primernombre()
                +" "+map_eval_profe.get(rs.getInt(3)).getPer_segundonombre());
        obj_desig_activ.setDirec_gestio_nom(map__direc_gest.get(rs.getInt(2)).getUnidad_orga_nom());
        
        obj_desig_activ.setProfe_cedula(rs.getString(4));
        obj_desig_activ.setProyec_cod(rs.getString(5));
        obj_desig_activ.setActiv_horas(rs.getInt(6));
        obj_desig_activ.setPeri_cod(rs.getInt(7));
         obj_desig_activ.setProyec_nom(obj_proyectos.map_proyect.get( Integer.parseInt(rs.getString(5)) ).getProyec_nom());
                
        list_desig_acti.add(obj_desig_activ);
        }
         } catch (Exception e) {
             int a=1;
         }
      obj_Cone.Cerrar_Base();
     }
      
      
      
public void actualizar(int activ_cod, int direccio_gestion_cod, int profe_cod, String profe_cedula, 
         int proyec_cod,int  activ_horas,int perio_cod)
{


 obj_Cone.Conectar_Base();
 obj_Cone.ejecutar_sql("UPDATE public.designa_actividades\n" +
"   SET  direccio_gestion_cod='"+direccio_gestion_cod+"', profe_cod='"+profe_cod+"', profe_cedula='"+profe_cedula+"', \n" +
"       activ_tipo='"+proyec_cod+"', activ_horas='"+activ_horas+"', perio_cod='"+perio_cod+"' \n" +
" WHERE activ_cod='"+activ_cod+"'  and perio_cod='"+perio_cod+"';");
 obj_Cone.Cerrar_Base();


}
     
     
public void borar_desig_acti(int activ_codgo, int perio_cod)
{

    if (activ_codgo  == 0 || perio_cod == 0)
            
    {
      
                 FacesMessage msg=null;
            msg = new FacesMessage("Por favor compruebe","Existen campos no seleccionados");
            FacesContext.getCurrentInstance().addMessage(null, msg);  
    }else
    {
    
    
     obj_Cone.Conectar_Base();
     obj_Cone.ejecutar_sql("DELETE FROM public.designa_actividades\n" +
" WHERE activ_cod='"+activ_codgo+"' and perio_cod='"+perio_cod+"' " );
     
obj_Cone.Cerrar_Base();
    }
}
     

}
