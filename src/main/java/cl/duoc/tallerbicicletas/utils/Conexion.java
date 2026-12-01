package cl.duoc.tallerbicicletas.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    /* ↓ Inicio de tu código ↓ */
    private Connection cone;

    public Conexion(){
        try {
            String url="jbdc:mysql://localhost:3306/taller";
            String user="root";
            String pas="";
            cone= DriverManager.getConnection(url,user,pas);
        } catch (Exception ex) {
            System.err.println(ex.getMessage());;
        }

        }
    public Connection getCone(){//este es connection o conexion
        return cone;
    }

    /* ↑ Fin de tu código ↑ */
}
