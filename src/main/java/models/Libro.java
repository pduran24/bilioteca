package models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Libro {

    private int id;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private String editorial;
    private boolean disponible;


    public Libro(String titulo, String autor, int anioPublicacion, String editorial, boolean disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.editorial = editorial;
        this.disponible = disponible;
    }


}
