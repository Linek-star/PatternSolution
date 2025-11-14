package Decorator;

public class CorreoElectronico implements Notificacion {

    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando CORREO: " + mensaje);
    }
}