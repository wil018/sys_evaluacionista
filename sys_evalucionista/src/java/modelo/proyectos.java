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
public class proyectos {
   int  proyec_cod;
   String proyec_nom;
   String proyect_desc;
   Date proyec_Fech_ini;
   Date proyec_fech_fin;
   String proyect_id_des;
   boolean proyec_estado;

    public int getProyec_cod() {
        return proyec_cod;
    }

    public void setProyec_cod(int proyec_cod) {
        this.proyec_cod = proyec_cod;
    }

    public String getProyec_nom() {
        return proyec_nom;
    }

    public void setProyec_nom(String proyec_nom) {
        this.proyec_nom = proyec_nom;
    }

    public String getProyect_desc() {
        return proyect_desc;
    }

    public void setProyect_desc(String proyect_desc) {
        this.proyect_desc = proyect_desc;
    }

    public Date getProyec_Fech_ini() {
        return proyec_Fech_ini;
    }

    public void setProyec_Fech_ini(Date proyec_Fech_ini) {
        this.proyec_Fech_ini = proyec_Fech_ini;
    }

    public Date getProyec_fech_fin() {
        return proyec_fech_fin;
    }

    public void setProyec_fech_fin(Date proyec_fech_fin) {
        this.proyec_fech_fin = proyec_fech_fin;
    }

    public String getProyect_id_des() {
        return proyect_id_des;
    }

    public void setProyect_id_des(String proyect_id_des) {
        this.proyect_id_des = proyect_id_des;
    }

    public boolean isProyec_estado() {
        return proyec_estado;
    }

    public void setProyec_estado(boolean proyec_estado) {
        this.proyec_estado = proyec_estado;
    }
   
   
   
    
}
