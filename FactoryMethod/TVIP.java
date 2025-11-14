package FactoryMethod;
public class TVIP implements Tarjetas {

    private double costoAnual;
    private double limite;

    public TVIP(double costoAnual, double limite) {
        this.costoAnual = costoAnual;
        this.limite = limite;
    }

    @Override
    public double getCostoAnual() {
        return costoAnual;
    }

    @Override
    public double getLimite() {
        return limite;
    }
}