public class Main {
    public static void main(String[] args) {
        ControladorErroresCentral controlador = new ControladorErroresCentral();
        System.out.println(controlador.procesarPedido("TECLADO-MEC", 2, 45.50, 10));
        System.out.println(controlador.procesarPedido("", 1, 20.00, 5));
        System.out.println(controlador.procesarPedido("MOUSE-PRO", 0, 25.00, 8));
        System.out.println(controlador.procesarPedido("MONITOR-24", 5, 180.00, 3));
    }
}
