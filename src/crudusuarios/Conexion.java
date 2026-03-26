/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crudusuarios;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() {
        Connection conn = null;

        try {
            Class.forName("org.mariadb.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mariadb://127.0.0.1:3306/crud_usuarios_db",
                "root",
                "root"
            );

            System.out.println("CONECTADO");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}
