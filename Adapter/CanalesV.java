package Adapter;

public class CanalesV {

    private CanalesVInterface canal;

    public void setCanal(CanalesVInterface canal) {
        this.canal = canal;
    }

    public void enviarTransaccion(String datos) {
        canal.transaccion(datos);
    }
}