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
import java.util.List;
import modelo.componentes;
public class coleccion_compo {
    
      List<componentes> listado_compo =new ArrayList<>();              
    
      public List<componentes> getListado_compo() {
        return listado_compo;
    }
    public void setListado_compo(List<componentes> listado_compo) {
        this.listado_compo = listado_compo;
    }
    public coleccion_compo () {
       // cargar_datos();
    }
     public void cargar_datos()
     {    
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT compo_cod, compo_des, compo_nom   FROM public.componetes;" );
     try {
        while (rs.next()) {
            componentes obj_compo=new componentes();
        obj_compo.setCompo_cod(rs.getInt(1));
        obj_compo.setCompo_des(rs.getString(2));
        obj_compo.setCompo_mensaje(rs.getString(3));
        listado_compo.add(obj_compo);
            }
         } catch (Exception e) {
             int a=1;        
         }
       obj_Cone.Cerrar_Base();
     }
    
 public void cargar_datos(String codigo)
     {    
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT compo_cod, compo_des, compo_nom   FROM public.componetes;" );
     try {
        while (rs.next()) {
            componentes obj_compo=new componentes();
        obj_compo.setCompo_cod(rs.getInt(1));
        obj_compo.setCompo_des(rs.getString(2));
        obj_compo.setCompo_mensaje(rs.getString(3));
        listado_compo.add(obj_compo);
            }
         } catch (Exception e) {
             int a=1;
         }
       obj_Cone.Cerrar_Base();
     }    
 
 
 public void cargar_datos(String codigo,int evalua)
     {    
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT compo_cod, compo_des, compo_nom   FROM public.componetes where compo_cod  between 3 and 5" );
     try {
        while (rs.next()) {
            componentes obj_compo=new componentes();
        obj_compo.setCompo_cod(rs.getInt(1));
        obj_compo.setCompo_des(rs.getString(2));
        obj_compo.setCompo_mensaje(rs.getString(3));
        listado_compo.add(obj_compo);
            }
         } catch (Exception e) {
             int a=1;
         }
       obj_Cone.Cerrar_Base();
     }    
 
    
    
}
