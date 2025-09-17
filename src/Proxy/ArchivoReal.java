package Proxy;

import java.util.ArrayList;

public class ArchivoReal implements Archivo {
    private String nombre;
    private String contenido;
    private ArrayList<String> usuariosPermitidos = new ArrayList<>();

    public ArchivoReal(String nombre, String contenido, ArrayList<String> usuariosPermitidos) {
        this.nombre = nombre;
        this.contenido = contenido;
        this.usuariosPermitidos = usuariosPermitidos;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<String> getUsuariosPermitidos() {
        return usuariosPermitidos;
    }

    public String getContenido() {
        return contenido;
    }

    public void leerArchivo() {
        System.out.println("Contenido del archivo: "+this.contenido);
    }
}
