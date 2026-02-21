package view;

import conexion.Conexion;
import controller.PacienteDAO;
import model.Paciente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PacienteView {
    private JPanel mainPanel;
    private JTextField textField1;
    private JTextField textField2;
    private JComboBox comboBox1;
    private JTextField textField3;
    private JComboBox comboBox2;
    private JSpinner spinner1;
    private JTextField textField4;
    private JTextField textField5;
    private JTextField textField6;
    private JTextArea textArea1;
    private JButton guardarButton;
    private JButton actualizarButton;
    private JButton eliminarButton;
    private JTable table1;

    PacienteDAO pacienteDAO = new PacienteDAO();

    public PacienteView()
    {
        obtenerDatos();

        guardarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pacienteDAO.agregar(objPaciente());
                obtenerDatos();
            }
        });

        actualizarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                pacienteDAO.editar(objPaciente());
                obtenerDatos();
            }
        });

        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int id = Integer.parseInt(textField1.getText());
                pacienteDAO.eliminar(id);
                obtenerDatos();
            }
        });
    }

    public Paciente objPaciente()
    {
        int id;
        if (textField1.getText().equals(""))
            id = 0;
        else
            id = Integer.parseInt(textField1.getText());

        String nombre = textField2.getText();
        String tipoDocumento = (String)comboBox1.getSelectedItem();
        String documento = textField3.getText();
        String sexo = (String)comboBox2.getSelectedItem();
        int numHijos = (int)spinner1.getValue();
        String direccion = textField4.getText();
        String telefono = textField5.getText();
        String correo = textField6.getText();
        String observacion = textArea1.getText();

        return new Paciente(id,nombre,tipoDocumento,documento,sexo,numHijos,direccion,telefono,correo,observacion);
    }

    public void obtenerDatos()
    {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Paciente");
        model.addColumn("Nombre");
        model.addColumn("Tipo Documento");
        model.addColumn("Documento");
        model.addColumn("Sexo");
        model.addColumn("Num Hijos");
        model.addColumn("Direccion");
        model.addColumn("Telefono");
        model.addColumn("Correo");
        model.addColumn("Observacion");
        table1.setModel(model);

        String[] datos = new String[10];
        Connection con = new Conexion().getConexion();

        try {
            Statement stmt = con.createStatement();
            String query = "SELECT * FROM paciente";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next())
            {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                datos[7] = rs.getString(8);
                datos[8] = rs.getString(9);
                datos[9] = rs.getString(10);
                model.addRow(datos);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Paciente");
        frame.setContentPane(new PacienteView().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(800,800);
        frame.setLocationRelativeTo(null);
    }
}
