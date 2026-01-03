package com.devsenior.nluis.menu;

import com.devsenior.nluis.model.*;
import com.devsenior.nluis.service.bibliotecaMusical;

import java.util.*;

public class MenuBiblioteca {

    private final bibliotecaMusical biblioteca;
    private final Scanner sc;

    public MenuBiblioteca() {
        this.biblioteca = new bibliotecaMusical();
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        while (true) {
            OpcionMenu.mostrarMenu();
            int opcion = leerEntero("Seleccione una opción: ");

            OpcionMenu seleccion = OpcionMenu.fromCodigo(opcion);
            if (seleccion == null) {
                System.out.println("❌ Opción inválida");
                continue;
            }

            switch (seleccion) {
                case AGREGAR_CANCION -> agregarCancion();
                case CREAR_USUARIO -> crearUsuario();
                case CREAR_PLAYLIST -> crearPlaylist();
                case AGREGAR_CANCION_PLAYLIST -> agregarCancionAPlaylist();
                case REPRODUCIR_CANCION -> reproducirCancion();
                case BUSCAR_CANCION -> buscarCancion();
                case MOSTRAR_CANCIONES_ORDENADAS -> mostrarCancionesOrdenadas();
                case SALIR -> salir();
            }
        }
    }

    private void agregarCancion() {
        String id = leerTexto("ID: ");
        String nombre = leerTexto("Nombre: ");
        String artista = leerTexto("Artista: ");
        String genero = leerTexto("Género: ");
        double duracion = leerDouble("Duración: ");

        biblioteca.agregarCanciones(
                new Canciones(duracion, genero, nombre, artista, id)
        );
    }

    private void crearUsuario() {
        String username = leerTexto("Username: ");
        biblioteca.crearUsuario(new Usuarios(username, new HashMap<>()));
    }

    private void crearPlaylist() {
        String username = leerTexto("Username: ");
        String nombre = leerTexto("Nombre de playlist: ");
        biblioteca.crearPlaylistsParaUsuario(username, nombre);
    }

    private void agregarCancionAPlaylist() {
        String username = leerTexto("Username: ");
        String playlistId = leerTexto("ID Playlist: ");
        String idCancion = leerTexto("ID Canción: ");
        biblioteca.agregarCancionesAPlaylist(username, playlistId, idCancion);
    }

    private void reproducirCancion() {
        String id = leerTexto("ID Canción: ");
        biblioteca.reproducirCancion(id);
    }

    private void buscarCancion() {
        String id = leerTexto("ID Canción: ");
        biblioteca.buscarCancion(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Canción no encontrada")
                );
    }

    private void mostrarCancionesOrdenadas() {
        biblioteca.obtenerCancionesOrdenadasPorTitulo()
                .forEach((titulo, canciones) -> {
                    System.out.println("\n🎼 " + titulo);
                    canciones.forEach(System.out::println);
                });
    }

    private void salir() {
        System.out.println("👋 Cerrando aplicación...");
        sc.close();
        System.exit(0);
    }

    // ====== MÉTODOS DE APOYO ======

    private String leerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private int leerEntero(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido");
            }
        }
    }

    private double leerDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido");
            }
        }
    }
}

