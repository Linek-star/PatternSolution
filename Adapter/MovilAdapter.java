package Adapter;

public class MovilAdapter implements CanalesVInterface {

    private AtencionMovil movil;

    public MovilAdapter(AtencionMovil movil) {
        this.movil = movil;
    }

    @Override
    public void transaccion(String datos) {
        String convertido = "MOVIL_" + datos;
        movil.transMovil(convertido);
    }
}