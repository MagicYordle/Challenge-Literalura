package com.Yordle.libreria.principal;

import com.Yordle.libreria.model.*;
import com.Yordle.libreria.repository.AutorRepository;
import com.Yordle.libreria.repository.LibroRepository;
import com.Yordle.libreria.services.ConsumoApi;
import com.Yordle.libreria.services.ConvertirDatos;

import java.util.List;
import java.util.Scanner;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConvertirDatos conversor = new ConvertirDatos();

    private final String URL_BASE = "https://gutendex.com/books?search=";

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository){
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void mostrarMenu(){

        int opcion = -1;

        while(opcion != 0){

            System.out.println("""
                    
                    ===== CATÁLOGO DE LIBROS =====
                    
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores
                    4 - Listar autores vivos en determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    
                    Seleccione una opción:
                    """);

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch(opcion){

                case 1:
                    buscarLibroPorTitulo();
                    break;

                case 2:
                    listarLibros();
                    break;

                case 3:
                    listarAutores();
                    break;

                case 4:
                    listarAutoresVivos();
                    break;

                case 5:
                    listarLibrosPorIdioma();
                    break;

                case 0:
                    System.out.println("Cerrando aplicación...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void buscarLibroPorTitulo(){

        System.out.println("Ingrese el título del libro:");
        String titulo = teclado.nextLine();

        String json = consumo.obtenerDatos(URL_BASE + titulo.replace(" ", "%20"));

        Respuesta datos = conversor.obtenerDatos(json, Respuesta.class);

        if(datos.results().isEmpty()){
            System.out.println("Libro no encontrado.");
            return;
        }

        DatosLibro datosLibro = datos.results().get(0);
        DatosAutor datosAutor = datosLibro.authors().get(0);

        Autor autor = new Autor(datosAutor);
        autorRepository.save(autor);

        Libro libro = new Libro(datosLibro, autor);
        libroRepository.save(libro);

        System.out.println("Libro guardado:");
        System.out.println(libro);
    }

    private void listarLibros(){

        List<Libro> libros = libroRepository.findAll();

        libros.forEach(System.out::println);
    }

    private void listarAutores(){

        List<Autor> autores = autorRepository.findAll();

        autores.forEach(System.out::println);
    }

    private void listarAutoresVivos(){

        System.out.println("Ingrese el año:");
        int anio = teclado.nextInt();
        teclado.nextLine();

        List<Autor> autores = autorRepository
                .findByNacimientoLessThanEqualAndFallecimientoGreaterThanEqual(anio, anio);

        autores.forEach(System.out::println);
    }

    private void listarLibrosPorIdioma(){

        System.out.println("""
                Idiomas disponibles:
                en - Inglés
                es - Español
                fr - Francés
                pt - Portugués
                """);

        System.out.println("Ingrese el idioma:");
        String idioma = teclado.nextLine();

        List<Libro> libros = libroRepository.findByIdioma(idioma);

        libros.forEach(System.out::println);
    }
}