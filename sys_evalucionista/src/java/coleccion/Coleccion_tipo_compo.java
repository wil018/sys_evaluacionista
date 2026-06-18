/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coleccion;

import conexiones.Cls_Conexion_Posgres;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import modelo.tipo_componente;
import modelo.unidad_organi;

/**
 *
 * @author Fabian
 */
public class Coleccion_tipo_compo {
    
    
    ArrayList<tipo_componente>list_tip_compo=new ArrayList<>();
    
      Map<Integer, tipo_componente> map__tipo_componente = new HashMap<Integer,  tipo_componente>();

    public Map<Integer, tipo_componente> getMap__tipo_componente() {
        return map__tipo_componente;
    }

    public void setMap__tipo_componente(Map<Integer, tipo_componente> map__tipo_componente) {
        this.map__tipo_componente = map__tipo_componente;
    }
      
      

    public ArrayList<tipo_componente> getList_tip_compo() {
        return list_tip_compo;
    }

    public void setList_tip_compo(ArrayList<tipo_componente> list_tip_compo) {
        this.list_tip_compo = list_tip_compo;
    }
    
    
    public void lista_tip_compo()
    {
        list_tip_compo.clear();
        Cls_Conexion_Posgres obj_Cone=new Cls_Conexion_Posgres();
     obj_Cone.Conectar_Base();     
        ResultSet rs=obj_Cone.consultar("SELECT tipo_compo_cod, tipo_compo_des   FROM public.tipo_componente;");
        try {
            while(rs.next())
            {
                tipo_componente obj_tip_compo=new tipo_componente();
                
                obj_tip_compo.setTipo_compo_cod(rs.getInt(1));
                obj_tip_compo.setTipo_compo_des(rs.getString(2));
                list_tip_compo.add(obj_tip_compo); 
                map__tipo_componente.put(rs.getInt(1), obj_tip_compo);
            
            }
        } catch (Exception e) {
        }
     
     obj_Cone.Cerrar_Base();
    
    }
    
    
    
}
