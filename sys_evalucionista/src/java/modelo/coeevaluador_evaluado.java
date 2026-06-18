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
public class coeevaluador_evaluado {
//Evaluador//
    int profe_evaluador_cod;
    String  profe_nom_ape_evaluador;
    int unidad_orga_cod;
    String  unidad_orga_nom;
//Evaluado//
    int profe_evaluado_cod;
    String  profe_nom_ape_evaluado;
    String proyect_nom;
// Datos varios de Evalaucion.//
    int cod_car_proyec_cod;
    String acti_pregunta;
    int acti_cod;
    int compo_cod;
    int tipo_compo_cod;
    int secuencia;
    boolean estado;

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    

    public int getTipo_compo_cod() {
        return tipo_compo_cod;
    }

    public void setTipo_compo_cod(int tipo_compo_cod) {
        this.tipo_compo_cod = tipo_compo_cod;
    }
    
    

    public String getUnidad_orga_nom() {
        return unidad_orga_nom;
    }

    public void setUnidad_orga_nom(String unidad_orga_nom) {
        this.unidad_orga_nom = unidad_orga_nom;
    }
    
    

    public int getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(int secuencia) {
        this.secuencia = secuencia;
    }
    

    public int getCompo_cod() {
        return compo_cod;
    }

    public void setCompo_cod(int compo_cod) {
        this.compo_cod = compo_cod;
    }
            
            

    public int getProfe_evaluador_cod() {
        return profe_evaluador_cod;
    }

    public void setProfe_evaluador_cod(int profe_evaluador_cod) {
        this.profe_evaluador_cod = profe_evaluador_cod;
    }

    public String getProfe_nom_ape_evaluador() {
        return profe_nom_ape_evaluador;
    }

    public void setProfe_nom_ape_evaluador(String profe_nom_ape_evaluador) {
        this.profe_nom_ape_evaluador = profe_nom_ape_evaluador;
    }

  

    public int getUnidad_orga_cod() {
        return unidad_orga_cod;
    }

    public void setUnidad_orga_cod(int unidad_orga_cod) {
        this.unidad_orga_cod = unidad_orga_cod;
    }

    public int getProfe_evaluado_cod() {
        return profe_evaluado_cod;
    }

    public void setProfe_evaluado_cod(int profe_evaluado_cod) {
        this.profe_evaluado_cod = profe_evaluado_cod;
    }

    public String getProfe_nom_ape_evaluado() {
        return profe_nom_ape_evaluado;
    }

    public void setProfe_nom_ape_evaluado(String profe_nom_ape_evaluado) {
        this.profe_nom_ape_evaluado = profe_nom_ape_evaluado;
    }

    public String getProyect_nom() {
        return proyect_nom;
    }

    public void setProyect_nom(String proyect_nom) {
        this.proyect_nom = proyect_nom;
    }

    public int getCod_car_proyec_cod() {
        return cod_car_proyec_cod;
    }

    public void setCod_car_proyec_cod(int cod_car_proyec_cod) {
        this.cod_car_proyec_cod = cod_car_proyec_cod;
    }

    public String getActi_pregunta() {
        return acti_pregunta;
    }

    public void setActi_pregunta(String acti_pregunta) {
        this.acti_pregunta = acti_pregunta;
    }

    public int getActi_cod() {
        return acti_cod;
    }

    public void setActi_cod(int acti_cod) {
        this.acti_cod = acti_cod;
    }
    
    
    
    
    
    
    
}
