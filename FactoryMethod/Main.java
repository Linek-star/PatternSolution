package FactoryMethod;

public class Main {
    public static void main(String[] args) {

        CreadorTarjeta creadorBasica = new TCreatorBasica(50, 1000);
        Tarjetas basica = creadorBasica.crearTarjeta();

        CreadorTarjeta creadorVIP = new TCreatorVIP(120, 5000);
        Tarjetas vip = creadorVIP.crearTarjeta();

        CreadorTarjeta creadorPremium = new TCreatorPremium(200, 10000);
        Tarjetas premium = creadorPremium.crearTarjeta();

        System.out.println("Basica: " + basica.getLimite());
        System.out.println("VIP: " + vip.getLimite());
        System.out.println("Premium: " + premium.getLimite());
    }
}