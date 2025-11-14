package FactoryMethod;

public class TCreatorVIP extends CreadorTarjeta {

    public TCreatorVIP(double costo_anual, double limite) {
        super(costo_anual, limite);
    }

    @Override
    public Tarjetas crearTarjeta() {
        return new TVIP(costo_anual, limite);
    }
}