package Composite;

public class Plato implements ElementoMenu{
    String nombre;
    public Plato(String nombre) {
        this.nombre = nombre;
    }

    public void pedir(int cantidad){
        System.out.println("El pedido de: "+nombre + "[" + cantidad + "] fue realizado con exito");
    }
}
