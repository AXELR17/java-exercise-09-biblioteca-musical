package com.devsenior.nluis.menu;

public enum OpcionMenu {
    AGREGAR_CANCION(1, "Agregar canción"),
    CREAR_USUARIO(2, "Crear usuario"),
    CREAR_PLAYLIST(3, "Crear playlist"),
    AGREGAR_CANCION_PLAYLIST(4, "Agregar canción a playlist"),
    REPRODUCIR_CANCION(5, "Reproducir canción"),
    BUSCAR_CANCION(6, "Buscar canción"),
    MOSTRAR_CANCIONES_ORDENADAS(7, "Mostrar canciones ordenadas"),
    SALIR(0, "Salir");

    private final int codigo;
    private final String descripcion;

    OpcionMenu(int codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public int getCodigo() {
        return codigo;
    }

    public static OpcionMenu fromCodigo(int codigo) {
        for (OpcionMenu opcion : values()) {
            if (opcion.codigo == codigo) {
                return opcion;
            }
        }
        return null;
    }

    public static void mostrarMenu() {
        System.out.println("\n🎵 ==== BIBLIOTECA MUSICAL ==== 🎵");
        for (OpcionMenu opcion : values()) {
            System.out.println(opcion.codigo + ". " + opcion.descripcion);
        }
    }
}
