
import Adapter.*;
import Bridge.*;
import Composite.*;
import Decorator.*;
import Facade.*;
import Flyweight.SpriteJuego;
import Flyweight.*;
import Proxy.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        //USO DE ADAPTER
        //======================
        clienteImpresora cliente = new clienteImpresora();
        cliente.imprimir("documento.pdf");
        cliente.imprimir("texto.txt");
        cliente.imprimir("imagen.jpg");
        //======================

        // Crear instancias con Sms
        Mensaje alertaSms = new Alerta(new Sms());
        Mensaje recordatorioSms = new Recordatorio(new Sms());
        Mensaje promocionSms = new Promocion(new Sms());

        // Crear instancias con Email
        Mensaje alertaEmail = new Alerta(new Email());
        Mensaje recordatorioEmail = new Recordatorio(new Email());
        Mensaje promocionEmail = new Promocion(new Email());

        // Enviar mensajes
        alertaSms.enviarMensaje();
        recordatorioSms.enviarMensaje();
        promocionSms.enviarMensaje();
        alertaEmail.enviarMensaje();
        recordatorioEmail.enviarMensaje();
        promocionEmail.enviarMensaje();

        //EJERCICIO 7 COMPOSITE
        //Se crean unos platos que se incluiran en promocions. Las promociones pueden incluir tambien a otras promociones.
        // Pedir una promocion desencadena pedir las promociones que estan incluidas en la promocion mas grande y tambien los platos que pueden estar incluidos
        // Platos
        Plato fideos = new Plato("Fideos");
        Plato pizza = new Plato("Pizza");
        Plato hamburguesa = new Plato("Hamburguesa");
        Plato empanadas = new Plato("Empanadas");
        Plato sushi = new Plato("Sushi");
        Plato ensalada = new Plato("Ensalada");
        Plato milanesa = new Plato("Milanesa");
        Plato sopa = new Plato("Sopa");
        Plato pollo = new Plato("Pollo al horno");
        Plato lasagna = new Plato("Lasagna");

        // Promos
        Promo promocionSabado = new Promo("PromocionSabado");
        promocionSabado.addPlato(fideos);
        promocionSabado.addPlato(pizza);
        promocionSabado.addPlato(hamburguesa);
        promocionSabado.addPlato(empanadas);
        promocionSabado.addPlato(sopa);

        Promo promocionDomingo = new Promo("PromocionDomingo");
        promocionDomingo.addPlato(sushi);
        promocionDomingo.addPlato(ensalada);
        promocionDomingo.addPlato(milanesa);
        promocionDomingo.addPlato(pollo);
        promocionDomingo.addPlato(lasagna);

        promocionDomingo.pedir(3);
        Promo promoDefinitiva = new Promo("PromoDefinitiva");
        promoDefinitiva.addPlato(promocionSabado);
        promoDefinitiva.addPlato(promocionDomingo);
        promoDefinitiva.pedir(1);


        // Básico + Descarga Offline
        Plan basicoConDescarga = new PlanDescargaOffline(new PlanBasico());

        // Básico + HD
        Plan basicoHD = new PlanHD(new PlanBasico());

        // Básico + UltraHD
        Plan basicoUltraHD = new PlanUltraHD(new PlanBasico());

        // Básico + HD + Descarga
        Plan basicoHDConDescarga = new PlanDescargaOffline(new PlanHD(new PlanBasico()));

        // Básico + UltraHD + Descarga
        Plan basicoUltraHDConDescarga = new PlanDescargaOffline(new PlanUltraHD(new PlanBasico()));
        //Se imprimen los planes con una funcion declarada mas abajo
        System.out.println("==============================");
        System.out.println("\n");
        System.out.println("=== Combinaciones decoradas desde PlanBasico ===");
        imprimir(basicoConDescarga);
        imprimir(basicoHD);
        imprimir(basicoUltraHD);
        imprimir(basicoHDConDescarga);
        imprimir(basicoUltraHDConDescarga);



        //======================
        //FACADE
        //======================


        Articulo a1  = new Articulo("Fideos Spaghetti 500g", 1200.0f);
        Articulo a2  = new Articulo("Arroz 1kg",               950.0f);
        Articulo a3  = new Articulo("Aceite de Oliva 500ml",  3500.0f);
        Articulo a4  = new Articulo("Leche 1L",                780.0f);
        Articulo a5  = new Articulo("Pan Integral",            850.0f);
        Articulo a6  = new Articulo("Queso Cremoso 300g",     2100.0f);
        Articulo a7  = new Articulo("Gaseosa 1.5L",           1300.0f);
        Articulo a8  = new Articulo("Yerba Mate 1kg",         4200.0f);
        Articulo a9  = new Articulo("Azúcar 1kg",              900.0f);
        Articulo a10 = new Articulo("Harina 000 1kg",          870.0f);


        System.out.println("==============================");
        System.out.println("\n");
        CompraFacade compra1 = new CompraFacade();
        compra1.comprar("Boulogne-sur-Mer", "Visa-Debito",a1,a2,a3,a4,a5,a6,a7,a8,a9);


        //FLYWEIGHT//
        System.out.println("==============================");
        System.out.println("\n");

        //SpriteJuego arbol1 = new Arbol("Sauce,Marron,Textura3");
      //  SpriteJuego arbol2 = new Arbol("Pino,MarronPino,Textura1");
       // SpriteJuego arbol3 = new Arbol("Abeto,Blanco,Textura6");
        SpriteFactory fabrica = new SpriteFactory();
        ArrayList<SpriteJuego> arboles = new ArrayList<>();
        for (int i = 0; i<1000000; i++) {
            arboles.add(fabrica.getSprite("Sauce,Marron,Textura3"));

        }
        System.out.println("Cantidad de arboles: " + arboles.size());

        //PROXY//

        //Creo unos array list con los usuarios permitidos para los archivos
        ArrayList<String> permisosFile1 = new ArrayList<>();
        ArrayList<String> permisosFile2 = new ArrayList<>();
        permisosFile1.add("Alvaro");
        permisosFile2.add("Alvaro");
        permisosFile2.add("Mati");
        permisosFile2.add("Igna");
        permisosFile2.add("Ale");
        permisosFile2.add("Luli");

        //Creo los archivos reales y les asigno los permisos
        ArchivoReal file1 = new ArchivoReal("contraseñasAlvaro", "contraseñaBinance123", permisosFile1);
        ArchivoReal file2 = new ArchivoReal("tpPatronesEstructurales", "*codigo de java*", permisosFile2);

        System.out.println(file1.getUsuariosPermitidos().contains("Alvaro"));
        //Creo los proxys y intento leerlos con distintos usuarios
        ArchivoProxy file1Proxy = new ArchivoProxy("Mati",file1);
        file1Proxy.leerArchivo();
        ArchivoProxy file1Proxy2 = new ArchivoProxy("Alvaro",file1);
        file1Proxy2.leerArchivo();
        ArchivoProxy file2Proxy2 = new ArchivoProxy("Alvaro",file2);
        file2Proxy2.leerArchivo();
    }
    private static void imprimir(Plan plan) {
        System.out.println(plan.nombrePlan() + " - $" + plan.precioPlan());
    }
}