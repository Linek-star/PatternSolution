package Decorator;

public class Signal extends Decorator {

    public Signal(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Enviando por SIGNAL: " + mensaje);
    }
}