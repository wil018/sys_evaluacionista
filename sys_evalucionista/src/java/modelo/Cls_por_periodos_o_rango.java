/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author admin
 */
public class Cls_por_periodos_o_rango {
    
    ArrayList<String > lista_periodos=new ArrayList<>();
    boolean periodos_orango;

    public boolean isPeriodos_orango() {
        return periodos_orango;
    }

    public void setPeriodos_orango(boolean periodos_orango) {
        this.periodos_orango = periodos_orango;
    }
    

    public ArrayList<String> getLista_periodos() {
        return lista_periodos;
    }

    public void setLista_periodos(ArrayList<String> lista_periodos) {
        this.lista_periodos = lista_periodos;
    }

    public Cls_por_periodos_o_rango() {
       Betwin_o_periodo(); 
    }
    
    
      
      private boolean Betwin_o_periodo()
    { 
        boolean bandera=false;
       Cls_Conexion_Posgres obj_Cone_=new Cls_Conexion_Posgres();
       obj_Cone_.Conectar_Base();
    
     ResultSet rs= obj_Cone_.consultar("SELECT perio_cod, perio_nom, perio_desc "
             + "FROM public.periodos_evalaucion where perio_activo=true and perio_desde_fenix > 0");
     try {
        while (rs.next()) {
        bandera=true;
       
        }
     }catch (Exception e) 
     {  }
     
     obj_Cone_.Cerrar_Base();
     
     if (!bandera)
     {
     lista_periodos();
     }
     
     return bandera;
    }
      
      private void lista_periodos()
      {
      
       Cls_Conexion_Posgres obj_Cone_=new Cls_Conexion_Posgres();
        obj_Cone_.Conectar_Base();
     String cadena="";
      ResultSet rs=  obj_Cone_.consultar("SELECT perio_pediodos_aevaluar  "
             + "FROM public.periodos_evalaucion where perio_activo=true ");
     try {
        while (rs.next()) 
        { 
            cadena=rs.getString(1); 
        }
     }catch (Exception e) {}
     obj_Cone_.Cerrar_Base();
        Lista_codigos(cadena);      
        
      }
      
      
      
       private void Lista_codigos(String cadena_codigos)
        {
         lista_periodos.clear();
        char Auxi;
        String Codigo="";
     
        for (int i=0; i<cadena_codigos.length();i++)
        {       
         Auxi = cadena_codigos.charAt(i);
        
         if ( String.valueOf(Auxi).equals(","))
              {
                 lista_periodos.add(Codigo); Codigo="";
              }else
                {
                 Codigo=Codigo + String.valueOf(Auxi);
                }
        }
     lista_periodos.add(Codigo);
    
      
    }
    
}
