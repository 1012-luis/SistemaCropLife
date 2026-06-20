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

public class ProductoControlador {

    ConexionMySql cx = new ConexionMySql();
    Connection con;

    public boolean guardarProducto(
            String codigo,
            String nombre,
            String categoria,
            double precio,
            int stock
    ) {

        String sql = "INSERT INTO productos(codigo,nombre,categoria,precio,stock) VALUES(?,?,?,?,?)";

        try {

            con = cx.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setString(3, categoria);
            ps.setDouble(4, precio);
            ps.setInt(5, stock);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error: " + e);

            return false;

        }
        

    }
    public ResultSet listarProductos() {

    String sql = "SELECT * FROM productos";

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
    public ResultSet obtenerProductos() {

    String sql = "SELECT nombre FROM productos";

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
    
    public boolean actualizarProducto(
        String codigo,
        String nombre,
        String categoria,
        double precio,
        int stock
) {

    String sql = "UPDATE productos SET nombre=?, categoria=?, precio=?, stock=? WHERE codigo=?";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, nombre);
        ps.setString(2, categoria);
        ps.setDouble(3, precio);
        ps.setInt(4, stock);
        ps.setString(5, codigo);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println("Error: " + e);

        return false;

    }

}
    
    public boolean eliminarProducto(String codigo) {

    String sql = "DELETE FROM productos WHERE codigo=?";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, codigo);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println("Error: " + e);

        return false;

    }

}
    
    public boolean actualizarStock(
        String nombre,
        int cantidad
) {

    String sql = "UPDATE productos SET stock = stock - ? WHERE nombre=?";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, cantidad);
        ps.setString(2, nombre);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println("Error: " + e);

        return false;

    }

}
    public double obtenerPrecioProducto(String nombre) {

    String sql = "SELECT precio FROM productos WHERE nombre=?";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, nombre);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getDouble("precio");
        }

    } catch (Exception e) {
        System.out.println("Error: " + e);
    }

    return 0;
}
    
public int contarProductos() {
    String sql = "SELECT COUNT(*) FROM productos";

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

public int contarStockBajo() {
    String sql = "SELECT COUNT(*) FROM productos WHERE stock < 10";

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

public String generarCodigoProducto() {

    String sql = "SELECT MAX(id) FROM productos";

    try {

        con = cx.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int ultimoId = rs.getInt(1) + 1;

            return String.format("P%03d", ultimoId);
        }

    } catch (Exception e) {

        System.out.println("Error: " + e);
    }

    return "P001";
}

}