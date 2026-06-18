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
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.periodo_evaluacion;
public class coleccion_periodo_evaluacion {
    ArrayList<periodo_evaluacion> list_periodo=new ArrayList<>();

    public ArrayList<periodo_evaluacion> getList_periodo() {
        return list_periodo;
    }

    public void setList_periodo(ArrayList<periodo_evaluacion> list_periodo) {
        this.list_periodo = list_periodo;
    }
    
    

    public coleccion_periodo_evaluacion() {
        listar_peridos();
    }
    
    public void listar_peridos()
    {
        list_periodo.clear();
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
             
     // ResultSet rs= obj_Cone.consultar("SELECT perio_cod, perio_nom, perio_desc   FROM public.periodos_evalaucion;");
     
     ResultSet rs= obj_Cone.consultar("SELECT perio_cod, perio_nom, perio_desc   FROM public.periodos_evalaucion where Perio_activo=true;");
    
        try {
            while (rs.next()) {
                periodo_evaluacion obj_peri_eval=new periodo_evaluacion();
                obj_peri_eval.setPerio_cod(rs.getInt(1));
                obj_peri_eval.setPerio_nom(rs.getString(2));
                obj_peri_eval.setPerio_desc(rs.getString(3));
                list_periodo.add( obj_peri_eval);
           
            
        } 
        } catch (Exception e) {
            int a=0;
        }
       
    obj_Cone.Cerrar_Base();
    }
    
}
