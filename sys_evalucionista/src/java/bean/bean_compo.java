/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import coleccion.coleccion_compo;

/**
 *
 * @author Fabian
 */
@ManagedBean
@ViewScoped
public class bean_compo {
    
    coleccion_compo obj_componette=new coleccion_compo();

    public coleccion_compo getObj_componette() {
        return obj_componette;
    }

    public void setObj_componette(coleccion_compo obj_componette) {
        this.obj_componette = obj_componette;
    }

    public bean_compo() {
    }
    
}
