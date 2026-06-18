/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.sql.Date;

/**
 *
 * @author Fabian
 */
public class unidad_organi {
    
    int unidad_orga_cod;
    int unidad_orga_ref_nivel;
    String unidad_orga_ref_nivel_desc;
    String unidad_orga_nom;
    int tipo_como_cod;
    String tipo_compo_des;
    String unidad_orga_desc;
    int unidad_orga_nivel;
    boolean unidad_orga_estado;
    Date unidad_orga_fecha_ini;
    Date unidad_orga_fecha_fin;

    public String getUnidad_orga_ref_nivel_desc() {
        return unidad_orga_ref_nivel_desc;
    }

    public void setUnidad_orga_ref_nivel_desc(String unidad_orga_ref_nivel_desc) {
        this.unidad_orga_ref_nivel_desc = unidad_orga_ref_nivel_desc;
    }
    
    

    public int getUnidad_orga_ref_nivel() {
        return unidad_orga_ref_nivel;
    }

    public void setUnidad_orga_ref_nivel(int unidad_orga_ref_nivel) {
        this.unidad_orga_ref_nivel = unidad_orga_ref_nivel;
    }

    
    
    
    public String getTipo_compo_des() {
        return tipo_compo_des;
    }

    public void setTipo_compo_des(String tipo_compo_des) {
        this.tipo_compo_des = tipo_compo_des;
    }

    
    public boolean isUnidad_orga_estado() {
        return unidad_orga_estado;
    }

    public void setUnidad_orga_estado(boolean unidad_orga_estado) {
        this.unidad_orga_estado = unidad_orga_estado;
    }

 
    
    public int getUnidad_orga_cod() {
        return unidad_orga_cod;
    }

    public void setUnidad_orga_cod(int unidad_orga_cod) {
        this.unidad_orga_cod = unidad_orga_cod;
    }

    public String getUnidad_orga_nom() {
        return unidad_orga_nom;
    }

    public void setUnidad_orga_nom(String unidad_orga_nom) {
        this.unidad_orga_nom = unidad_orga_nom;
    }

    public int getTipo_como_cod() {
        return tipo_como_cod;
    }

    public void setTipo_como_cod(int tipo_como_cod) {
        this.tipo_como_cod = tipo_como_cod;
    }

 

    public String getUnidad_orga_desc() {
        return unidad_orga_desc;
    }

    public void setUnidad_orga_desc(String unidad_orga_desc) {
        this.unidad_orga_desc = unidad_orga_desc;
    }

    public int getUnidad_orga_nivel() {
        return unidad_orga_nivel;
    }

    public void setUnidad_orga_nivel(int unidad_orga_nivel) {
        this.unidad_orga_nivel = unidad_orga_nivel;
    }


    public Date getUnidad_orga_fecha_ini() {
        return unidad_orga_fecha_ini;
    }

    public void setUnidad_orga_fecha_ini(Date unidad_orga_fecha_ini) {
        this.unidad_orga_fecha_ini = unidad_orga_fecha_ini;
    }

    public Date getUnidad_orga_fecha_fin() {
        return unidad_orga_fecha_fin;
    }

    public void setUnidad_orga_fecha_fin(Date unidad_orga_fecha_fin) {
        this.unidad_orga_fecha_fin = unidad_orga_fecha_fin;
    }

  
                    
    
}
