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
public class unidad_organi_docente extends unidad_organi{
    
    private int profe_cod;
    private String profe_nom;
    private String profe_id;
    private String tipo_compo_cod ;
    private int proyecto_cod;
    private int secuencia;
    private boolean estado;
    private int unidad_orga_nivel;

    public int getUnidad_orga_nivel() {
        return unidad_orga_nivel;
    }

    public void setUnidad_orga_nivel(int unidad_orga_nivel) {
        this.unidad_orga_nivel = unidad_orga_nivel;
    }
    
    

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    

    public int getProyecto_cod() {
        return proyecto_cod;
    }

    public void setProyecto_cod(int proyecto_cod) {
        this.proyecto_cod = proyecto_cod;
    }

  
    

    public int getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(int secuencia) {
        this.secuencia = secuencia;
    }
    

    public String getTipo_compo_cod() {
        return tipo_compo_cod;
    }

    public void setTipo_compo_cod(String tipo_compo_cod) {
        this.tipo_compo_cod = tipo_compo_cod;
    }
    
    
    

    public int getProfe_cod() {
        return profe_cod;
    }

    public void setProfe_cod(int profe_cod) {
        this.profe_cod = profe_cod;
    }

    public String getProfe_nom() {
        return profe_nom;
    }

    public void setProfe_nom(String profe_nom) {
        this.profe_nom = profe_nom;
    }

    public String getProfe_id() {
        return profe_id;
    }

    public void setProfe_id(String profe_id) {
        this.profe_id = profe_id;
    }
    
    
    
}
