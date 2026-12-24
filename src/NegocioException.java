public class NegocioException extends Exception {
    private final String codigoError;

    public NegocioException(String codigoError, String mensaje) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    public String getCodigoError() {
        return codigoError;
    }
}
