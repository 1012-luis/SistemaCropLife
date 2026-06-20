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

public class ClienteControlador {

    ConexionMySql cx = new ConexionMySql();
    Connection con;

    public boolean guardarCliente(String codigo, String nombres, String apellidos,
            String dni, String telefono, String direccion, String correo) {

        String sql = "INSERT INTO clientes(codigo,nombres,apellidos,dni,telefono,direccion,correo) VALUES(?,?,?,?,?,?,?)";

        try {
            con = cx.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, codigo);
            ps.setString(2, nombres);
            ps.setString(3, apellidos);
            ps.setString(4, dni);
            ps.setString(5, telefono);
            ps.setString(6, direccion);
            ps.setString(7, correo);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error: " + e);
            return false;
        }
    }

    public ResultSet listarClientes() {
        String sql = "SELECT * FROM clientes";

        try {
            con = cx.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();

        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
    }

    public ResultSet obtenerClientes() {

    String sql = "SELECT nombres, apellidos FROM clientes";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        return ps.executeQuery();

    } catch (Exception e) {

        System.out.println("Error: " + e);

        return null;

        }

    }
    
    public String generarCodigoCliente() {

    String sql = "SELECT MAX(id) FROM clientes";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int ultimoId = rs.getInt(1) + 1;

            return String.format("C%03d", ultimoId);
        }

    } catch (Exception e) {

        System.out.println("Error: " + e);
    }

    return "C001";
}
}