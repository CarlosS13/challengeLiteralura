package com.aluracursos.literalura.principal;

import com.aluracursos.literalura.model.Autor;
import com.aluracursos.literalura.model.DatosLibro;
import com.aluracursos.literalura.model.DatosRespuesta;
import com.aluracursos.literalura.model.Libro;
import com.aluracursos.literalura.repository.AutorRepository;
import com.aluracursos.literalura.repository.LibroRepository;
import com.aluracursos.literalura.service.ConsumoAPI;
import com.aluracursos.literalura.service.ConvertirDatos;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books?search=";
    private Scanner teclado = new Scanner(System.in);
    private ConvertirDatos conversor = new ConvertirDatos();
    private LibroRepository repositorio;
    private AutorRepository repositorioAutor;
    private List<Libro> libros;
    private List<Autor> autores;

    public Principal(LibroRepository repository,  AutorRepository repositorioAutor) {
        this.repositorio = repository;
        this.repositorioAutor = repositorioAutor;
    }

    public void mostrarMenu() {
        var opcion = -1;

        while(opcion !=0){
            var menu = """
                    1- Buscar libro por titulo
                    2- Listar libros registrados
                    3- Listar autores registrados
                    4- Listar autores vivos en un rango de años
                    5- Listar libros por idioma
                    0- Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion){
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    mostrarLibrosBuscados();
                    break;
                case 3:
                    mostrarAutoresBuscados();
                    break;
                case 4:
                    mostrarAutoresEnRangoDeAños();
                    break;
                case 5:
                    mostrarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Gracias por usar nuestra aplicacion.");
                    break;
                    default:
                        System.out.println("Opcion invalida");
            }
        }
    }

    public void buscarLibroPorTitulo() {
        System.out.println("Ingrese el nombre del libro que desea buscar:");
        var nombreLibro = teclado.nextLine();

        var json = consumoApi.obtenerDatos(URL_BASE + nombreLibro.replace(" ", "+"));
        var datosBusqueda = conversor.obtenerDatos(json, DatosRespuesta.class);
        Optional<DatosLibro> libroBuscado = datosBusqueda.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(nombreLibro.toUpperCase()))
                .findFirst();

        if (libroBuscado.isPresent()) {
            DatosLibro datos = libroBuscado.get();
            boolean yaExiste = repositorio.existsByTitulo(datos.titulo());

            if (yaExiste) {
                System.out.println("No se puede registrar el mismo libro más de una vez.");
            } else {
                Libro libro = new Libro(datos);
                repositorio.save(libro);
                System.out.println("Libro Encontrado y Guardado: ");
                System.out.println(libro);
            }
        } else {
            System.out.println("Libro no encontrado");
        }
    }

    private void mostrarLibrosBuscados() {
        libros = repositorio.findAll();
        libros.forEach(System.out::println);
    }

    private void mostrarAutoresBuscados() {
        autores = repositorioAutor.findAll();
        autores.forEach(System.out::println);
    }

    private void mostrarAutoresEnRangoDeAños() {
        System.out.println("Ingresa el año en el cual queres buscar autores vivos en ese momento");
        var año = teclado.nextInt();
        teclado.nextLine();

        List<Autor> filtroAutores = repositorioAutor.autoresPorAño(año);
        System.out.println("Autores filtrados: ");
        filtroAutores.forEach(System.out::println);
    }

    private void mostrarLibrosPorIdioma() {
        String libroOLibros;
        System.out.println("""
                Lista de idiomas:
                 en = Ingles
                 es = Español
                """);
        System.out.println("Coloca la abreviacion del idioma que deseas buscar");
        var idioma = teclado.nextLine().toLowerCase();

        List<Libro> filtroLibros = repositorio.librosPorIdioma(idioma);
        if (filtroLibros.size() == 1){
            libroOLibros = "libro";
        } else {libroOLibros = "libros"; }
        System.out.println("Libros filtrados: ");
        filtroLibros.forEach(System.out::println);
        System.out.println("Hay " + filtroLibros.size() + " " + libroOLibros +" en este idioma");
    }
}
