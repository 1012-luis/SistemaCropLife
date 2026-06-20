/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionMySql {

    Connection conexion;

    public Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost/croplife",
                    "root",
                    ""
            );

            System.out.println("Conexión exitosa");

        } catch (Exception e) {

            System.out.println("Error: " + e);

        }

        return conexion;

    }

}