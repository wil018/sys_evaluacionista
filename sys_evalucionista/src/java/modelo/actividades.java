/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 *
 * @author Fabian
 */
public class actividades {
    int compo_cod;
    int acti_codigo;
    String acti_des; 
    Boolean selec;
    boolean estado_check;

    public boolean isEstado_check() {
        return estado_check;
    }

    public void setEstado_check(boolean estado_check) {
        this.estado_check = estado_check;
    }
    

    public Boolean getSelec() {
        return selec;
    }

    public void setSelec(Boolean selec) {
        this.selec = selec;
    }
    

    public int getCompo_cod() {
        return compo_cod;
    }

    public void setCompo_cod(int compo_cod) {
        this.compo_cod = compo_cod;
    }

    public int getActi_codigo() {
        return acti_codigo;
    }

    public void setActi_codigo(int acti_codigo) {
        this.acti_codigo = acti_codigo;
    }

    public String getActi_des() {
        return acti_des;
    }

    public void setActi_des(String acti_des) {
        this.acti_des = acti_des;
    }

    public actividades() {
    }
    
    
    
}
