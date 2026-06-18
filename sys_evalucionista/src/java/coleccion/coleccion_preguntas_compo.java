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
import modelo.preguntas_compo;
import modelo.preguntas;

/**
 *
 * @author Fabian
 */
@ManagedBean
@RequestScoped
public class coleccion_preguntas_compo {
    
    private int compo_cod;
    public List<preguntas_compo> List_pregunta =new ArrayList<>();

    public int getCompo_cod() {
        return compo_cod;
    }

    public void setCompo_cod(int compo_cod) {
        this.compo_cod = compo_cod;
    }

    public List<preguntas_compo> getList_pregunta() {
        return List_pregunta;
    }

    public void setList_pregunta(List<preguntas_compo> List_pregunta) {
        this.List_pregunta = List_pregunta;
    }

   
  
  
    /**
     * Creates a new instance of coleccion_preguntas
     */
    public coleccion_preguntas_compo() 
    
    {
     
    }

    public  void preguta_vs_compo()
     {
         List_pregunta.clear();
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
             
      ResultSet rs= obj_Cone.consultar("SELECT\n" +
        "componetes.compo_cod,\n" +
        "componetes.compo_des,\n" +
        "componetes.compo_nom,\n" +
        "ambito.ambito_cod,\n" +
        "ambito.ambito_nom,\n" +
        "ambito.ambito_des,\n" +
        "preguntas.pregunta_cod,\n" +
        "preguntas.pregunta_des\n" +
        "FROM\n" +
        "componetes\n" +
        "INNER JOIN ambito ON ambito.compo_cod = componetes.compo_cod\n" +
        "INNER JOIN preguntas ON preguntas.ambito_cod = ambito.ambito_cod \n" +
        "WHERE componetes.compo_cod ='"+compo_cod+"' or componetes.compo_cod ='2';" );
     try {
        while (rs.next()) 
        {
        preguntas_compo obj_evaluacion=new preguntas_compo();
        obj_evaluacion.setCompo_cod(rs.getInt(1));
        obj_evaluacion.setCompo_des(rs.getString(2));
        obj_evaluacion.setCompo_mensaje(rs.getString(3));
        obj_evaluacion.setAmbito_cod(rs.getInt(4));
        obj_evaluacion.setAmbito_nom(rs.getString(5));
        obj_evaluacion.setAmbito_desc(rs.getString(6));
        obj_evaluacion.setPregunta_cod(rs.getInt(7));
        obj_evaluacion.setPregunta_des(rs.getString(8));
        
        List_pregunta.add(obj_evaluacion);
                
        }
         } catch (Exception e) {
             int a=1;
         }
                  
         
      obj_Cone.Cerrar_Base();
         
     
     }
    
    
    
    
        
    
     public  void preguta_vs_compo(int compo_cod )
     {
         List_pregunta.clear();
     Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();
          String consulta =  "SELECT\n" +
        "componetes.compo_cod,\n" +
        "componetes.compo_des,\n" +
        "componetes.compo_nom,\n" +
        "ambito.ambito_cod,\n" +
        "ambito.ambito_nom,\n" +
        "ambito.ambito_des,\n" +
        "preguntas.pregunta_cod,\n" +
        "preguntas.pregunta_des\n" +
        "FROM\n" +
        "componetes\n" +
        "INNER JOIN ambito ON ambito.compo_cod = componetes.compo_cod\n" +
        "INNER JOIN preguntas ON preguntas.ambito_cod = ambito.ambito_cod \n" +
        "WHERE componetes.compo_cod ='"+compo_cod+"' order by preguntas.pregunta_cod  ;" ; 
      ResultSet rs= obj_Cone.consultar( consulta);
     try {
        while (rs.next()) 
        {
        preguntas_compo obj_evaluacion=new preguntas_compo();
        obj_evaluacion.setCompo_cod(rs.getInt(1));
        obj_evaluacion.setCompo_des(rs.getString(2));
        obj_evaluacion.setCompo_mensaje(rs.getString(3));
        obj_evaluacion.setAmbito_cod(rs.getInt(4));
        obj_evaluacion.setAmbito_nom(rs.getString(5));
        obj_evaluacion.setAmbito_desc(rs.getString(6));
        obj_evaluacion.setPregunta_cod(rs.getInt(7));
        obj_evaluacion.setPregunta_des(rs.getString(8));
        
        List_pregunta.add(obj_evaluacion);
        
        
        }
         } catch (Exception e) {
             int a=1;
         }
                  
         
      obj_Cone.Cerrar_Base();
         
     
     }
    
        
    }
    

