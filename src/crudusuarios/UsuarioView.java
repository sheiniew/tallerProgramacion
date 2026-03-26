/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crudusuarios;

/**
 *
 * @author tomas
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class UsuarioView extends JFrame {

    private JTextField txtTipoId, txtNroId, txtNombre, txtCorreo, txtCelular;
    private JTable tabla;
    private UsuarioDAO dao = new UsuarioDAO();

    public UsuarioView() {
        setTitle("CRUD Usuarios");
        setSize(700, 500);
        setLayout(null);

        JLabel l1 = new JLabel("Tipo ID:");
        l1.setBounds(20, 20, 100, 20);
        add(l1);

        txtTipoId = new JTextField();
        txtTipoId.setBounds(100, 20, 100, 20);
        add(txtTipoId);

        JLabel l2 = new JLabel("Nro ID:");
        l2.setBounds(220, 20, 100, 20);
        add(l2);

        txtNroId = new JTextField();
        txtNroId.setBounds(300, 20, 100, 20);
        add(txtNroId);

        JLabel l3 = new JLabel("Nombre:");
        l3.setBounds(20, 60, 100, 20);
        add(l3);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 60, 150, 20);
        add(txtNombre);

        JLabel l4 = new JLabel("Correo:");
        l4.setBounds(270, 60, 100, 20);
        add(l4);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(330, 60, 150, 20);
        add(txtCorreo);

        JLabel l5 = new JLabel("Celular:");
        l5.setBounds(20, 100, 100, 20);
        add(l5);

        txtCelular = new JTextField();
        txtCelular.setBounds(100, 100, 150, 20);
        add(txtCelular);

        JButton btnCrear = new JButton("Crear");
        btnCrear.setBounds(20, 140, 100, 30);
        add(btnCrear);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(140, 140, 120, 30);
        add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(280, 140, 100, 30);
        add(btnEliminar);

        JButton btnListar = new JButton("Listar");
        btnListar.setBounds(400, 140, 100, 30);
        add(btnListar);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(520, 140, 100, 30);
        add(btnBuscar);

        tabla = new JTable();
        JScrollPane sp = new JScrollPane(tabla);
        sp.setBounds(20, 200, 640, 230);
        add(sp);

        // EVENTOS
        btnCrear.addActionListener(e -> {
            Usuario u = getDatos();
            dao.crear(u);
            listar();
        });

        btnActualizar.addActionListener(e -> {
            Usuario u = getDatos();
            dao.actualizar(u);
            listar();
        });

        btnEliminar.addActionListener(e -> {

            String nroId = txtNroId.getText();

            if (nroId.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el nro ID");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "¿Seguro que desea eliminar este usuario?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                dao.eliminar(nroId);
                listar();
            }
        });

        btnListar.addActionListener(e -> listar());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        btnBuscar.addActionListener(e -> {

            String nroId = txtNroId.getText();

            if (nroId.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el nro ID");
                return;
            }

            Usuario u = dao.buscarPorId(nroId);

            if (u != null) {
                txtTipoId.setText(u.getTipoId());
                txtNombre.setText(u.getNombres());
                txtCorreo.setText(u.getCorreo());
                txtCelular.setText(u.getCelular());
            } else {
                JOptionPane.showMessageDialog(null, "Usuario no encontrado");
            }
        });

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int fila = tabla.getSelectedRow();

                txtTipoId.setText(tabla.getValueAt(fila, 0).toString());
                txtNroId.setText(tabla.getValueAt(fila, 1).toString());
                txtNombre.setText(tabla.getValueAt(fila, 2).toString());
                txtCorreo.setText(tabla.getValueAt(fila, 3).toString());
                txtCelular.setText(tabla.getValueAt(fila, 4).toString());
            }
        });
    }

    private Usuario getDatos() {
        Usuario u = new Usuario();
        u.setTipoId(txtTipoId.getText());
        u.setNroId(txtNroId.getText());
        u.setNombres(txtNombre.getText());
        u.setCorreo(txtCorreo.getText());
        u.setCelular(txtCelular.getText());
        return u;
    }

    private void listar() {
        List<Usuario> lista = dao.listar();

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Tipo ID");
        modelo.addColumn("Nro ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Correo");
        modelo.addColumn("Celular");

        for (Usuario u : lista) {
            modelo.addRow(new Object[]{
                u.getTipoId(),
                u.getNroId(),
                u.getNombres(),
                u.getCorreo(),
                u.getCelular()
            });
        }

        tabla.setModel(modelo);
    }

    public static void main(String[] args) {
        new UsuarioView();
    }
}
