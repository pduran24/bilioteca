import dataBase.ConexionBD;
import service.LibroService;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        LibroService libroService = new LibroService();
        ConexionBD conexionBD = new ConexionBD();
        Scanner sc = new Scanner(System.in);

        int opcion = 10;


        do {

            System.out.println("""
                    ---------BIBLIOTECA------------
                    
                    1. Insertar libro
                    2. Salir.
                    
                    """);

            System.out.println("\nIntroducir una opcion: ");
            opcion = Integer.parseInt(sc.nextLine());


            switch (opcion) {
                case 1 -> {
                    System.out.println("Determinar el titulo del libro: ");
                    String titulo = sc.nextLine();

                    System.out.println("Determinar el autor del libro: ");
                    String autor = sc.nextLine();

                    System.out.println("Determinar el año de publicacion del libro: ");
                    int anio = Integer.parseInt(sc.nextLine());

                    System.out.println("Determinar la editorial del libro: ");
                    String editorial = sc.nextLine();

                    System.out.println("Determinar la disponibilidad del libro");
                    boolean disponible = Boolean.parseBoolean(sc.nextLine());

                    libroService.insertarLibro(titulo,autor,anio,editorial,disponible);
                }
                case 2 -> {
                    System.out.println("Saliendo...");
                    conexionBD.cerrarConexion();
                }
            }

        } while (opcion!=2);
    }
}
