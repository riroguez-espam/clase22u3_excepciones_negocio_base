import java.util.Locale;

public class ValidadorPedido {
    // TODO 2: Aplicar validaciones defensivas y lanzar las excepciones correspondientes:
    // - producto nulo o vacio -> DatosPedidoInvalidosException("producto", ...)
    // - cantidad <= 0 -> DatosPedidoInvalidosException("cantidad", ...)
    // - precioUnitario <= 0 -> DatosPedidoInvalidosException("precioUnitario", ...)
    // - cantidad > stockDisponible -> StockInsuficienteException(producto, stockDisponible, cantidad)
    // Si todo es valido, devolver el resumen con el total formateado (Locale.US).
    public String confirmar(String producto, int cantidad, double precioUnitario, int stockDisponible)
            throws NegocioException {
        double total = cantidad * precioUnitario;
        return String.format(Locale.US, "Pedido pendiente de validar: %s x%d (%.2f)", producto, cantidad, total);
    }
}
