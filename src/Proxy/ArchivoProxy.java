package Proxy;

public class ArchivoProxy implements Archivo {
    private ArchivoReal archivo;
    private String nombreUsuario;
    public ArchivoProxy(String nombreUsuario,ArchivoReal archivo) {
        this.nombreUsuario=nombreUsuario;
        this.archivo=archivo;
    }
    public void leerArchivo(){
            if(archivo.getUsuariosPermitidos().contains(nombreUsuario)){
                archivo.leerArchivo();
            }else {
                System.out.println("No se tiene permisos para leer el archivo");
            }
    }
}
