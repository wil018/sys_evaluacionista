/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;
import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.ambito;

import java.util.List;

/**
 *
 * @author Fabian
 */
public class coleccion_ambito {
    
    List<ambito> listado_ambito =new ArrayList<>();

    public List<ambito> getListado_ambito() {
        return listado_ambito;
    }
    public void setListado_ambito(List<ambito> listado_ambito) {
        this.listado_ambito = listado_ambito;
    }

    public coleccion_ambito() {
        cargar_datos();
    }
    
     public void cargar_datos()
     {
         
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
     ResultSet rs= obj_Cone.consultar("SELECT * FROM public.ambito;" );
     try {
        while (rs.next()) {
        ambito obj_ambito=new ambito();
        obj_ambito.setAmbito_cod(rs.getInt(1));
        obj_ambito.setCompo_cod(rs.getInt(2));
        obj_ambito.setNom(rs.getString(3));
        obj_ambito.setNom(rs.getString(4));
        listado_ambito.add(obj_ambito);
            }
         } catch (Exception e) {
         }
       obj_Cone.Cerrar_Base();
     }
    
    
    
    
    
}
