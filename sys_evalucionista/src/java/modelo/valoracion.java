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
public class valoracion {
    private int valor_cod;
    private int compo_cod;
    private  String valor_desc;
    private int valor;

    public int getValor_cod() {
        return valor_cod;
    }

    public void setValor_cod(int valor_cod) {
        this.valor_cod = valor_cod;
    }

    public int getCompo_cod() {
        return compo_cod;
    }

    public void setCompo_cod(int compo_cod) {
        this.compo_cod = compo_cod;
    }

    

    public String getValor_desc() {
        return valor_desc;
    }

    public void setValor_desc(String valor_desc) {
        this.valor_desc = valor_desc;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public valoracion() {
        
    }
    
    
}
