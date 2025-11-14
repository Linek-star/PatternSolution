package Adapter;

public class WebAdapter implements CanalesVInterface {

    private AtencionWeb web;

    public WebAdapter(AtencionWeb web) {
        this.web = web;
    }

    @Override
    public void transaccion(String datos) {
        String convertido = "WEB_" + datos;
        web.transWeb(convertido);
    }
}