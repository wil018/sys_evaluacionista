/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import conexiones.Cls_Conexion_Posgres;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import modelo.valoracion;

public class coleccion_valoracion {
    private int compo_cod;
    List<valoracion> lista_valoracion=new ArrayList<>();

    public int getCompo_cod() {
        return compo_cod;
    }

    public void setCompo_cod(int compo_cod) {
        this.compo_cod = compo_cod;
    }

    public List<valoracion> getLista_valoracion() {
        return lista_valoracion;
    }

    public void setLista_valoracion(List<valoracion> lista_valoracion) {
        this.lista_valoracion = lista_valoracion;
    }
    
    
     public void cargar_valoracion()
     { 
         lista_valoracion.clear();
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT * FROM public.valoracion where compo_cod="+compo_cod+";" );
     try {
        while (rs.next()) {
        valoracion obj_valor=new valoracion();  
        obj_valor.setValor_cod(rs.getInt(1));
        obj_valor.setCompo_cod(rs.getInt(2));
        obj_valor.setValor_desc(rs.getString(3));
        obj_valor.setValor(rs.getInt(4));
        lista_valoracion.add(obj_valor);
            }
         } catch (Exception e) {
             int a=1;
         }
       obj_Cone.Cerrar_Base();
     }
     
     public void cargar_periodo(){
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT * FROM public.periodolectivos");
     try {
        while (rs.next()) {
        valoracion obj_valor=new valoracion();  
        obj_valor.setValor_cod(rs.getInt(1));
        obj_valor.setCompo_cod(rs.getInt(2));
        obj_valor.setValor_desc(rs.getString(3));
        obj_valor.setValor(rs.getInt(4));
        lista_valoracion.add(obj_valor);
            }
         } catch (Exception e) {
         }
       obj_Cone.Cerrar_Base();
     }
    
     
    
}
