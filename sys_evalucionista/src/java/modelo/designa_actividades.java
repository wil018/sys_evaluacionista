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
public class designa_actividades {
    
    int activ_cod;
    int peri_cod;
    int direccio_gestion_cod;
    int profe_cod;
    String profe_cedula;
    String proyec_cod;
    String proyec_nom;
    int activ_horas;
    String profe_nombre;
    String direc_gestio_nom;

    public String getProfe_nombre() {
        return profe_nombre;
    }

    public void setProfe_nombre(String profe_nombre) {
        this.profe_nombre = profe_nombre;
    }

    public String getDirec_gestio_nom() {
        return direc_gestio_nom;
    }

    public void setDirec_gestio_nom(String direc_gestio_nom) {
        this.direc_gestio_nom = direc_gestio_nom;
    }

   

    public designa_actividades() {
    }

    public int getActiv_cod() {
        return activ_cod;
    }

    public void setActiv_cod(int activ_cod) {
        this.activ_cod = activ_cod;
    }

    public int getPeri_cod() {
        return peri_cod;
    }

    public void setPeri_cod(int peri_cod) {
        this.peri_cod = peri_cod;
    }

    public int getDireccio_gestion_cod() {
        return direccio_gestion_cod;
    }

    public void setDireccio_gestion_cod(int direccio_gestion_cod) {
        this.direccio_gestion_cod = direccio_gestion_cod;
    }

    public int getProfe_cod() {
        return profe_cod;
    }

    public void setProfe_cod(int profe_cod) {
        this.profe_cod = profe_cod;
    }

    public String getProfe_cedula() {
        return profe_cedula;
    }

    public void setProfe_cedula(String profe_cedula) {
        this.profe_cedula = profe_cedula;
    }

    

    public int getActiv_horas() {
        return activ_horas;
    }

    public void setActiv_horas(int activ_horas) {
        this.activ_horas = activ_horas;
    }

    public String getProyec_cod() {
        return proyec_cod;
    }

    public void setProyec_cod(String proyec_cod) {
        this.proyec_cod = proyec_cod;
    }

    public String getProyec_nom() {
        return proyec_nom;
    }

    public void setProyec_nom(String proyec_nom) {
        this.proyec_nom = proyec_nom;
    }
    
    
    
            
}
