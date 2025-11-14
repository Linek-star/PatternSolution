package FactoryMethod;

public class TCreatorPremium extends CreadorTarjeta {

    public TCreatorPremium(double costo_anual, double limite) {
        super(costo_anual, limite);
    }

    @Override
    public Tarjetas crearTarjeta() {
        return new TPremium(costo_anual, limite);
    }
}