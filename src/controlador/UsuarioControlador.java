/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import conexion.ConexionMySql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioControlador {

    ConexionMySql cx = new ConexionMySql();
    Connection con;

    public boolean login(String usuario, String clave) {

        String sql = "SELECT * FROM usuarios WHERE usuario=? AND clave=?";

        try {

            con = cx.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, clave);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println("Error: " + e);

            return false;

        }

    }

}