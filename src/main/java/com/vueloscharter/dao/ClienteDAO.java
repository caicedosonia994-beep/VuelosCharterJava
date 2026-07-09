package com.vueloscharter.dao;

import com.vueloscharter.conexion.Conexion;
import com.vueloscharter.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteDAO {

    // ============================
    // CREATE - Guardar Cliente
    // ============================
    public void guardarCliente(Cliente cliente) {

        String sql = "INSERT INTO clientes(nombre, documento, correo, telefono) VALUES(?,?,?,?)";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDocumento());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());

            ps.executeUpdate();

            System.out.println("Cliente guardado correctamente.");

            ps.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

    // ============================
    // READ - Listar Clientes
    // ============================
    public ArrayList<Cliente> listarClientes() {

        ArrayList<Cliente> listaClientes = new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setDocumento(rs.getString("documento"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));

                listaClientes.add(cliente);

            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

        return listaClientes;

    }

    // ============================
    // UPDATE - Actualizar Cliente
    // ============================
    public void actualizarCliente(Cliente cliente) {

        String sql = "UPDATE clientes SET nombre=?, documento=?, correo=?, telefono=? WHERE id=?";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDocumento());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setInt(5, cliente.getId());

            ps.executeUpdate();

            System.out.println("Cliente actualizado correctamente.");

            ps.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }
    // =========================
    // DELETE - Eliminar Cliente
    // =========================
    public void eliminarCliente(int id){
        
        String sql = "DELETE FROM clientes WHERE id=?";
        
        try {
            
            Connection conexion = Conexion.conectar();
            
            PreparedStatement ps = conexion.prepareStatement(sql);
            
            ps.setInt(1, id);
            
            ps.executeUpdate();
            
            System.out.println("Ciente eliminado correctamente");
            
            ps.close();
            conexion.close();
        } catch (SQLException e){
            
            System.out.println("Error: " + e.getMessage());
        }
    }

}

