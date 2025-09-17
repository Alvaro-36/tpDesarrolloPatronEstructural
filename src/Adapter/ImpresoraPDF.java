package Adapter;



public class ImpresoraPDF implements impresoraInterface{
    @Override
    public void imprimir(String fileName){
        System.out.println("Imprimiendo el documento: "+ fileName);
    }
}
