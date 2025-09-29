package dao;

import dataBase.ConexionBD;
import models.Libro;

import java.sql.*;

public class LibroDAO {

    private final Connection conexion;

    public LibroDAO() {
        ConexionBD conexionBD = new ConexionBD();
        conexion = conexionBD.abrirConexion();
    }


    public boolean insertarLibro(Libro libro) {

        boolean insertado = false;

        String sql = "insert into libro (titulo,autor,anioPublicacion,editorial,disponible) values (?,?,?,?,?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1,libro.getTitulo());
            stmt.setString(2,libro.getAutor());
            stmt.setInt(3,libro.getAnioPublicacion());
            stmt.setString(4,libro.getEditorial());
            stmt.setBoolean(5,libro.isDisponible());

            int filasInsertadas = stmt.executeUpdate();

            if (filasInsertadas>0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {

                    if (rs.next()) {
                        int libroID = rs.getInt(1);
                        libro.setId(libroID);
                        insertado = true;
                    }

                }
            }

            return insertado;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
