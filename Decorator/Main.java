package Decorator;

public class Main {

    public static void main(String[] args) {

        // Obligatorios
        Notificacion base = new SMS();
        base = new CorreoElectronico();

        // Opcionales (ejemplo: WhatsApp + Telegram + Signal)
        base = new WhatsApp(base);
        base = new Telegram(base);
        base = new Signal(base);

        // Enviar notificación por TODOS los canales
        base.enviar("¡Tu clave ha sido actualizada!");
    }
}