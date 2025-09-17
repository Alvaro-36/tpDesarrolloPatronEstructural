package Flyweight;

public class Arbol implements SpriteJuego{
    private final String tipo;
    private final String color;
    private final String textura;

    private final String nombre;
    public Arbol(String nombre) {
        String[] nombreSeparado = nombre.split("\\s*,\\s*", 3);
        this.nombre = nombre;
        this.tipo    = nombreSeparado[0];
        this.color   = nombreSeparado[1];
        this.textura = nombreSeparado[2];
    }

    @Override
    public void generarSprite() {
        System.out.println("Arbol generado con tipo " + tipo+" con color " + color+" textura " + textura);
    }
}
