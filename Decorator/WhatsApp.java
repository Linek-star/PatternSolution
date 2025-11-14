package Decorator;

public class WhatsApp extends Decorator {

    public WhatsApp(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Enviando por WHATSAPP: " + mensaje);
    }
}