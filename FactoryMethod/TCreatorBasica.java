package FactoryMethod;
public class TCreatorBasica extends CreadorTarjeta {

    public TCreatorBasica(double costo_anual, double limite) {
        super(costo_anual, limite);
    }

    @Override
    public Tarjetas crearTarjeta() {
        return new TBasica(costo_anual, limite);
    }
}