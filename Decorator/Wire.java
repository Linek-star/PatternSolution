package Decorator;

public class Wire extends Decorator {

    public Wire(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Enviando por WIRE: " + mensaje);
    }
}