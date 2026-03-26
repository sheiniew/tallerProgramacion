/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crudusuarios;

/**
 *
 * @author tomas
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void crear(Usuario u) {
        String sql = "INSERT INTO usuario (tipo_id, nro_id, nombres, correo, celular) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getTipoId());
            ps.setString(2, u.getNroId());
            ps.setString(3, u.getNombres());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getCelular());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al crear: " + e.getMessage());
        }
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection conn = Conexion.getConexion(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setTipoId(rs.getString("tipo_id"));
                u.setNroId(rs.getString("nro_id"));
                u.setNombres(rs.getString("nombres"));
                u.setCorreo(rs.getString("correo"));
                u.setCelular(rs.getString("celular"));
                lista.add(u);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(Usuario u) {
        String sql = "UPDATE usuario SET tipo_id=?, nombres=?, correo=?, celular=? WHERE nro_id=?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getTipoId());
            ps.setString(2, u.getNombres());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getCelular());
            ps.setString(5, u.getNroId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public Usuario buscarPorId(String nroId) {
        String sql = "SELECT * FROM usuario WHERE nro_id=?";
        Usuario u = null;

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nroId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setTipoId(rs.getString("tipo_id"));
                u.setNroId(rs.getString("nro_id"));
                u.setNombres(rs.getString("nombres"));
                u.setCorreo(rs.getString("correo"));
                u.setCelular(rs.getString("celular"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return u;
    }

    public void eliminar(String nroId) {
        String sql = "DELETE FROM usuario WHERE nro_id=?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nroId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
