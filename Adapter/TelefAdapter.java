package Adapter;

public class TelefAdapter implements CanalesVInterface {

    private AtencionTelef telef;

    public TelefAdapter(AtencionTelef telef) {
        this.telef = telef;
    }

    @Override
    public void transaccion(String datos) {
        // Esta clase no recibe datos, pero debemos adaptar el método
        System.out.println("Adaptando datos para TELEF: " + datos);
        telef.transTelef();
    }
}