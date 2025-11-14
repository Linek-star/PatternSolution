package Decorator;

public class Telegram extends Decorator {

    public Telegram(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Enviando por TELEGRAM: " + mensaje);
    }
}