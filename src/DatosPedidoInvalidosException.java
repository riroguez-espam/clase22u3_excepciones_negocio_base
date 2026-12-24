public class DatosPedidoInvalidosException extends RuntimeException {
    private final String campo;

    public DatosPedidoInvalidosException(String campo, String mensaje) {
        super(mensaje);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
