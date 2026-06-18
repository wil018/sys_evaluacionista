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
public class periodos_carrera {
    
    int cod_periodo;
    int car_codigo;
    String  car_id;
    String nom_carrera;
    Date Fech_ini;
    Date Fecha_fin;

    public String getCar_id() {
        return car_id;
    }

    public void setCar_id(String car_id) {
        this.car_id = car_id;
    }
    
    

    public int getCar_codigo() {
        return car_codigo;
    }

    public void setCar_codigo(int car_codigo) {
        this.car_codigo = car_codigo;
    }
    

    public String getNom_carrera() {
        return nom_carrera;
    }

    public void setNom_carrera(String nom_carrera) {
        this.nom_carrera = nom_carrera;
    }

    public int getCod_periodo() {
        return cod_periodo;
    }

    public void setCod_periodo(int cod_periodo) {
        this.cod_periodo = cod_periodo;
    }

  

 

    public Date getFech_ini() {
        return Fech_ini;
    }

    public void setFech_ini(Date Fech_ini) {
        this.Fech_ini = Fech_ini;
    }

    public Date getFecha_fin() {
        return Fecha_fin;
    }

    public void setFecha_fin(Date Fecha_fin) {
        this.Fecha_fin = Fecha_fin;
    }
    
           
    
}
