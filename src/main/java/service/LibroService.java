package service;

import dao.LibroDAO;
import models.Libro;

public class LibroService {

    private final LibroDAO libroDAO;

    public LibroService() {
        this.libroDAO = new LibroDAO();
    }


    public void insertarLibro(String titulo, String autor, int anio, String editorial, boolean disponible) {

        Libro libro = new Libro(titulo,autor,anio,editorial,disponible);

        if (libroDAO.insertarLibro(libro))
            System.out.println("Libro insertado exitosamente");
        else
            System.out.println("No se pudo insertar el libro");
    }
}
