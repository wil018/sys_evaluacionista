/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;
import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.actividades;
import modelo.preguntas_compo;
 /*
 * @author Fabian
 */
public class coleccion_actividades {
    
    ArrayList<actividades> list_actividade=new ArrayList<>();
 Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
    public ArrayList<actividades> getList_actividade() {
        return list_actividade;
    }

    public void setList_actividade(ArrayList<actividades> list_actividade) {
        this.list_actividade = list_actividade;
    }
    
    
     public  void compo_vs_actividades( int compo_cod)
     {
     list_actividade.clear();
    
     obj_Cone.Conectar_Base();
             
     String consulta="SELECT compo_cod, cod_actividades, preguntas_act   FROM public.actividades where  compo_cod='"+compo_cod+"';" ;
      
     ResultSet rs= obj_Cone.consultar(consulta);
     try {
        while (rs.next()) 
        {
        actividades obj_activ=new actividades();
        obj_activ.setCompo_cod(rs.getInt(1));
        obj_activ.setActi_codigo(rs.getInt(2));
        obj_activ.setActi_des(rs.getString(3));
        obj_activ.setSelec(false);
        obj_activ.setEstado_check(false);
        list_actividade.add(obj_activ);
        }
         } catch (Exception e) {
             int a=1;
         }
      obj_Cone.Cerrar_Base();
     }
    
    
     public  void compo_vs_acti_auto_eval( int compo_cod, int profe_cod, String tipo_compo_des,int direccion_gestion_cod)
     {
     list_actividade.clear();
     ///Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
    
             
     String consulta="SELECT *  FROM public.actividades where  compo_cod='"+compo_cod+"'  and hereda_actividades \n" +
"in (SELECT distinct acti_codigo from evaluacion_directivo, actividades\n" +
"where actividades.cod_actividades=acti_codigo and profe_cod='"+profe_cod+"'  and evaluacion_directivo.cod_periodo='"+periodo_actual()+"'  and tipo_compo_des='"+tipo_compo_des+"' and direccion_gestion_cod='"+direccion_gestion_cod+"' )" ;
      
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar(consulta);
     try {
        while (rs.next()) 
        {
        actividades obj_activ=new actividades();
        obj_activ.setCompo_cod(rs.getInt(1));
        obj_activ.setActi_codigo(rs.getInt(2));
        obj_activ.setActi_des(rs.getString(3));
        obj_activ.setSelec(true);
        obj_activ.setEstado_check(true);
        list_actividade.add(obj_activ);
        }
         } catch (Exception e) {
             int a=1;
         }
      obj_Cone.Cerrar_Base();
     }
    
    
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
              num=rs.getInt(1);
            }
       } 
        catch (Exception e) 
        {
       }
  obj_Cone.Cerrar_Base();
        return  num;
   } 
    
}
