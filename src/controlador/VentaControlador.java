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

public class VentaControlador {

    ConexionMySql cx = new ConexionMySql();
    Connection con;

    public boolean guardarVenta(
        String codigo,
        String cliente,
        String producto,
        int cantidad,
        double total
) {

    String sql = "INSERT INTO ventas(codigo,cliente,producto,cantidad,total) VALUES(?,?,?,?,?)";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, codigo);
        ps.setString(2, cliente);
        ps.setString(3, producto);
        ps.setInt(4, cantidad);
        ps.setDouble(5, total);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println("Error: " + e);
        return false;
    }
}

    public ResultSet listarVentas() {

    String sql = "SELECT * FROM ventas";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        return rs;

    } catch (Exception e) {

        System.out.println("Error: " + e);

        return null;

    }

}
    
    public int contarVentas() {
    String sql = "SELECT COUNT(*) FROM ventas";

    try {
        con = cx.conectar();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (Exception e) {
        System.out.println("Error: " + e);
    }

    return 0;
}
    
    public String generarCodigoVenta() {

    String sql = "SELECT MAX(id) FROM ventas";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int ultimoId = rs.getInt(1) + 1;

            return String.format("V%03d", ultimoId);
        }

    } catch (Exception e) {

        System.out.println("Error: " + e);
    }

    return "V001";
}
        
    }