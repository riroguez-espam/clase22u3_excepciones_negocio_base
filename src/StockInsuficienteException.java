import java.util.Locale;

public class StockInsuficienteException extends NegocioException {
    private final String producto;
    private final int disponible;
    private final int solicitado;

    // todo 1: inicializa codigoError="STOCK_INSUFICIENTE", el mensaje descriptivo y los datos de stock
    public StockInsuficienteException(String producto, int disponible, int solicitado) {
        // Inicializa el codigo de error y el mensaje descriptivo en la clase base
        super("STOCK_INSUFICIENTE", String.format(Locale.US,
                "Stock insuficiente para %s: disponible=%d, solicitado=%d.",
                producto, disponible, solicitado));
        // Almacena los datos de contexto del fallo de stock
        this.producto = producto;
        this.disponible = disponible;
        this.solicitado = solicitado;
    }

    public String getProducto() {
        return producto;
    }

    public int getDisponible() {
        return disponible;
    }

    public int getSolicitado() {
        return solicitado;
    }
}
