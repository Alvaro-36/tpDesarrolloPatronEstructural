package Flyweight;

import Facade.Articulo;

import java.util.HashMap;
import java.util.Map;

public class SpriteFactory {
    private Map<String, SpriteJuego> sprites = new HashMap<>();

    public SpriteJuego getSprite(String nombre) {
        SpriteJuego sprite = sprites.get(nombre);
        if (sprite == null) {
            sprite = new Arbol(nombre);
            sprites.put(nombre, sprite);
            System.out.println("Se creó un sprite con el nombre " + nombre);
        }
        return sprite;
    }

}
