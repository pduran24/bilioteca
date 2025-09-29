package dataBase;

import lombok.Getter;
import lombok.Setter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

@Setter
@Getter
public class DataBaseSetUp {

    private  String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private  String USER = "usuario";
    private  String PASSWORD = "1234";

    public static void main(String[] args) {

        DataBaseSetUp config = new DataBaseSetUp();

        try (
                Connection conn = DriverManager.getConnection(config.URL,config.USER,config.PASSWORD);
                Statement stmt = conn.createStatement()
        ) {

            stmt.executeUpdate("create database if not exists biblioteca");
            System.out.println("BD biblioteca creada correctamente");

            stmt.executeUpdate("use biblioteca");

            //Crear la tabla libro
            String createLibroTable = """
                    CREATE TABLE IF NOT EXISTS libro (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        titulo VARCHAR(50),
                        autor VARCHAR(50),
                        anioPublicacion INT,
                        editorial varchar(50),
                        disponible BOOLEAN
                    )
                    """;
            stmt.executeUpdate(createLibroTable);
            System.out.println("Tabla libro creada correctamente");

            //Crear la tabla usuario
            String createTableUsuario = """
                    CREATE TABLE IF NOT EXISTS usuario (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(50),
                        rol VARCHAR(15)
                    )
                    """;
            stmt.executeUpdate(createTableUsuario);
            System.out.println("Tabla usuario creada correctamente");

            //Crear la tabla prestamo
            String createTablePrestamo = """
                    CREATE TABLE IF NOT EXISTS prestamo (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        id_usuario INT,
                        id_libro INT,
                        fechaPrestamo DATE
                    )
                    """;
            stmt.executeUpdate(createTablePrestamo);
            System.out.println("Tabla prestamo creada correctamente");


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } ;

    }
}
