package Adapter;

public class Main {
    public static void main(String[] args) {

        CanalesV sistema = new CanalesV();

        // Adaptador Web
        sistema.setCanal(new WebAdapter(new AtencionWeb()));
        sistema.enviarTransaccion("Pago123");

        // Adaptador Teléfono
        sistema.setCanal(new TelefAdapter(new AtencionTelef()));
        sistema.enviarTransaccion("Consulta456");

        // Adaptador Móvil
        sistema.setCanal(new MovilAdapter(new AtencionMovil()));
        sistema.enviarTransaccion("Transfer789");
    }
}