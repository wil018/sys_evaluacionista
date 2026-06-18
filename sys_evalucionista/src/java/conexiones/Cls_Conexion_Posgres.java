/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package conexiones;

/**
 * @author Fabian
 */
import java.sql.*;

public class Cls_Conexion_Posgres {
    private String Servidor;
    private String Usuarios;
    private String Clave;
    private String Base_de_Datos;
    private String Puerto;
    private String Error;
   private Connection Conexion_pg=null;
   private Statement Consultar = null;
   private ResultSet Resultados=null;

    
    public Connection getConexion_pg() {
        return Conexion_pg;
    }

    public String getClave() {
        return Clave;
    }

    public void setClave(String Clave) {
        this.Clave = Clave;
    }

    public String getServidor() {
        return Servidor;
    }

    public void setServidor(String Servidor) {
        this.Servidor = Servidor;
    }

    public String getUsuarios() {
        return Usuarios;
    }

    public String getBase_de_Datos() {
        return Base_de_Datos;
    }

    public String getPuerto() {
        return Puerto;
    }

    public String getError() {
        return Error;
    }
//
//      public Cls_Conexion_Posgres() {
//        this.Servidor="157.100.255.69";
//        this.Usuarios="postgres";
//        this.Clave="Ista*2019$";
//        this.Puerto="5432";
//        this.Base_de_Datos="evaluacion";
//    
    
    
    
    public Cls_Conexion_Posgres() {
        this.Servidor="190.11.21.150";
        this.Usuarios="postgres";
        this.Clave="Ista*2019$";
        this.Puerto="15432";
        this.Base_de_Datos="evaluacion";
        
        
//base: 157.100.255.69
//usuario: postgres
//puerto: 5432
//contraseña: Ista*2019$
//        
        
//         this.Servidor="localhost";
//        this.Usuarios="postgres";
//        this.Clave="josfab";
//        this.Puerto="5432";
//        this.Base_de_Datos="pruebas";
        
//        this.Servidor="192.168.1.104";
//        this.Usuarios="postgres";
//        this.Clave="josfab";
//        this.Puerto="5432";
//        this.Base_de_Datos="baseevaluacion2";
//        

////
//       this.Servidor="190.11.21.79";
//      this.Servidor= "192.168.1.111";
//        this.Usuarios="postgres";
//        this.Clave="josfab";
//        this.Puerto="5432";
//        this.Base_de_Datos="evalaucio_academico";
      
//          this.Servidor="localhost";
//        this.Usuarios="postgres";
//        this.Clave="josfab";
//        this.Puerto="6001";
//        this.Base_de_Datos="evaluacion_f";



//       this.Servidor="190.11.21.150";
//     // this.Servidor= "192.168.1.111";
//        this.Usuarios="postgres";
//        this.Clave="Itsa@dm1n";
//        this.Puerto="6001";
//        this.Base_de_Datos="evaluacionf";

    }
    
    public  Connection Conectar_Base()
    {  
        
     String url= "jdbc:postgresql://"+this.Servidor+":"+this.Puerto+"/"+this.Base_de_Datos;
        try {
            Class.forName("org.postgresql.Driver");
            Conexion_pg = DriverManager.getConnection(url, this.Usuarios,this.Clave);
        } catch (Exception e) {
             this.Error= e.getMessage();
        }
        return Conexion_pg;
    }
    
    public  ResultSet consultar(String Scrip)
    {       
        try {
            this.Consultar = this.Conexion_pg.createStatement();
            
            
            Resultados = this.Consultar.executeQuery(Scrip);
        } catch (Exception e) {
            this.Error= e.getMessage();
        }
            return Resultados;
    }
    
    public String ejecutar_sql(String SQL)
    {  this.Error="";
        
        try {
                    
            this.Consultar = this.Conexion_pg.createStatement();
            
            this.Consultar.executeUpdate(SQL);   
        } catch (SQLException e) {
            this.Error=e.getMessage();
        }
      return this.Error;
    }
    
    
    public void Cerrar_Base()
    {
        try {
            this.Resultados.close();
            this.Consultar.close();
            this.Conexion_pg.close();
        } catch (Exception e) {
             this.Error= e.getMessage();
        }
    
    }

    
}
