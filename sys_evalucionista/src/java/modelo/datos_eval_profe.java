/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Fabian
 */
public class datos_eval_profe {
  private int profe_codigo;
  private String per_identificacion; 
  private String per_primerapellido; 
  private String per_segundoapellido; 
  private String per_primernombre;
  private String per_segundonombre;
  private String per_celular;
  private String per_correo;
  private String apes_noms;
  private int profe_cod_evaluado=0;
  private int tipo_copmo_cod;
  private int car_codigo;
  private int proyecto_cod;
  private boolean estado;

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
  

    public int getCar_codigo() {
        return car_codigo;
    }

    public void setCar_codigo(int car_codigo) {
        this.car_codigo = car_codigo;
    }
  

    public int getTipo_copmo_cod() {
        return tipo_copmo_cod;
    }

    public void setTipo_copmo_cod(int tipo_copmo_cod) {
        this.tipo_copmo_cod = tipo_copmo_cod;
    }
          

    public String getApes_noms() {
        return apes_noms;
    }

    public void setApes_noms(String apes_noms) {
        this.apes_noms = apes_noms;
    }
  
  
 private Date per_fechanacimiento;

    public Date getPer_fechanacimiento() {
        return per_fechanacimiento;
    }

    public void setPer_fechanacimiento(Date per_fechanacimiento) {
        this.per_fechanacimiento = per_fechanacimiento;
    }
 
    public int getProfe_cod_evaluado() {
        return profe_cod_evaluado;
    }

    public void setProfe_cod_evaluado(int profe_cod_evaluado) {
        this.profe_cod_evaluado = profe_cod_evaluado;
    }
  
  

    public int getProfe_codigo() {
        return profe_codigo;
    }

    public void setProfe_codigo(int profe_codigo) {
        this.profe_codigo = profe_codigo;
    }

    public String getPer_identificacion() {
        return per_identificacion;
    }

    public void setPer_identificacion(String per_identificacion) {
        this.per_identificacion = per_identificacion;
    }

    public String getPer_primerapellido() {
        return per_primerapellido;
    }

    public void setPer_primerapellido(String per_primerapellido) {
        this.per_primerapellido = per_primerapellido;
    }

    public String getPer_segundoapellido() {
        return per_segundoapellido;
    }

    public void setPer_segundoapellido(String per_segundoapellido) {
        this.per_segundoapellido = per_segundoapellido;
    }

    public String getPer_primernombre() {
        return per_primernombre;
    }

    public void setPer_primernombre(String per_primernombre) {
        this.per_primernombre = per_primernombre;
    }

    public String getPer_segundonombre() {
        return per_segundonombre;
    }

    public void setPer_segundonombre(String per_segundonombre) {
        this.per_segundonombre = per_segundonombre;
    }

    public String getPer_celular() {
        return per_celular;
    }

    public void setPer_celular(String per_celular) {
        this.per_celular = per_celular;
    }

    public String getPer_correo() {
        return per_correo;
    }

    public void setPer_correo(String per_correo) {
        this.per_correo = per_correo;
    }

    public datos_eval_profe() {
    }
  
  
    
}
