package Decorator;

public abstract class Decorator implements Notificacion {

    protected Notificacion noti;

    public Decorator(Notificacion notificacion) {
        this.noti = notificacion;
    }

    @Override
    public void enviar(String mensaje) {
        noti.enviar(mensaje);
    }
}