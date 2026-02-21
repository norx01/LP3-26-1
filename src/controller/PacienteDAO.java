package controller;

import conexion.Conexion;
import model.Paciente;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PacienteDAO
{
    private Conexion conexion = new Conexion();

    public void agregar(Paciente paciente)
    {
        Connection con = conexion.getConexion();

        String query = "INSERT INTO paciente(nombre, tipo_documento, documento, sexo, num_hijos, direccion, telefono, correo, observacion) " +
                "VALUES (?,?,?,?,?,?,?,?,?)";

        try
        {
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1,paciente.getNombre());
            pst.setString(2,paciente.getTipo_documento());
            pst.setString(3,paciente.getDocumento());
            pst.setString(4,paciente.getSexo());
            pst.setInt(5,paciente.getNum_hijos());
            pst.setString(6,paciente.getDireccion());
            pst.setString(7,paciente.getTelefono());
            pst.setString(8,paciente.getCorreo());
            pst.setString(9,paciente.getObservacion());

            int resultado = pst.executeUpdate();

            if (resultado > 0)
                JOptionPane.showMessageDialog(null, "Paciente agregado correctamente");
            else
                JOptionPane.showMessageDialog(null, "Error al agregar paciente");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void eliminar(int id)
    {
        Connection con = conexion.getConexion();

        String query = "DELETE FROM paciente WHERE id_paciente = ?";

        try
        {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            int resultado = pst.executeUpdate();

            if (resultado > 0)
                JOptionPane.showMessageDialog(null, "Paciente eliminado correctamente");
            else
                JOptionPane.showMessageDialog(null, "Error al eliminar paciente");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void editar(Paciente paciente)
    {
        Connection con = conexion.getConexion();

        String query = "UPDATE paciente SET nombre = ?, tipo_documento = ?, documento = ?, sexo = ?, num_hijos = ?, direccion = ?, telefono = ?, correo = ?, observacion = ? WHERE id_paciente = ?";


        try
        {
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1,paciente.getNombre());
            pst.setString(2,paciente.getTipo_documento());
            pst.setString(3,paciente.getDocumento());
            pst.setString(4,paciente.getSexo());
            pst.setInt(5,paciente.getNum_hijos());
            pst.setString(6,paciente.getDireccion());
            pst.setString(7,paciente.getTelefono());
            pst.setString(8,paciente.getCorreo());
            pst.setString(9,paciente.getObservacion());

            pst.setInt(10,paciente.getId_paciente());

            int resultado = pst.executeUpdate();

            if (resultado > 0)
                JOptionPane.showMessageDialog(null, "Paciente actualizado correctamente");
            else
                JOptionPane.showMessageDialog(null, "Error al actualizar paciente");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }
}
