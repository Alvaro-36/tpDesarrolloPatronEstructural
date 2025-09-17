package Adapter;

public class clienteImpresora implements impresoraInterface{
    private impresoraInterface impresora;

    public clienteImpresora(){
    }

    @Override
    public void imprimir(String fileName) {
        String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
        switch (fileType) {
            case "pdf":
                this.impresora = new ImpresoraPDF();
                break;
            case "txt":
                this.impresora = new AdaptadorImpresoras();
                break;
        }
        impresora.imprimir(fileName);
    }
}
