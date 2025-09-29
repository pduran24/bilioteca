package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD extends DataBaseSetUp {

    private Connection conexion;

    public Connection abrirConexion() {
        try {
            conexion = DriverManager.getConnection(getURL(),getUSER(),getPASSWORD());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return conexion;
    }


    public void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("\nConexion cerrada");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
