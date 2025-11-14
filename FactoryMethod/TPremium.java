package FactoryMethod;
public class TPremium implements Tarjetas {

    private double costoAnual;
    private double limite;

    public TPremium(double costoAnual, double limite) {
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