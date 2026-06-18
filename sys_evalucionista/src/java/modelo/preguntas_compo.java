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
public class preguntas_compo {
    
private int compo_cod;
private String compo_des;
private String compo_mensaje;
private int ambito_cod;
private String ambito_nom;
private String ambito_desc;
private int pregunta_cod;
private String pregunta_des;
private int nota;

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }


    public String getCompo_des() {
        return compo_des;
    }

    public void setCompo_des(String compo_des) {
        this.compo_des = compo_des;
    }

    public String getAmbito_desc() {
        return ambito_desc;
    }

    public void setAmbito_desc(String ambito_desc) {
        this.ambito_desc = ambito_desc;
    }



    public int getCompo_cod() {
        return compo_cod;
    }

    public void setCompo_cod(int compo_cod) {
        this.compo_cod = compo_cod;
    }

    public String getCompo_mensaje() {
        return compo_mensaje;
    }

    public void setCompo_mensaje(String compo_mensaje) {
        this.compo_mensaje = compo_mensaje;
    }

    public int getAmbito_cod() {
        return ambito_cod;
    }

    public void setAmbito_cod(int ambito_cod) {
        this.ambito_cod = ambito_cod;
    }

    public String getAmbito_nom() {
        return ambito_nom;
    }

    public void setAmbito_nom(String ambito_nom) {
        this.ambito_nom = ambito_nom;
    }

    public int getPregunta_cod() {
        return pregunta_cod;
    }

    public void setPregunta_cod(int pregunta_cod) {
        this.pregunta_cod = pregunta_cod;
    }

    public String getPregunta_des() {
        return pregunta_des;
    }

    public void setPregunta_des(String pregunta_des) {
        this.pregunta_des = pregunta_des;
    }

    public preguntas_compo() {
    }


    
}
