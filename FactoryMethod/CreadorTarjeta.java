package FactoryMethod;
public abstract class CreadorTarjeta {

    protected double costo_anual;
    protected double limite;

    public CreadorTarjeta(double costo_anual, double limite) {
        this.costo_anual = costo_anual;
        this.limite = limite;
    }

    public abstract Tarjetas crearTarjeta();
}