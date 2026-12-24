import java.util.Locale;

public class ValidadorPedido {
    // todo 2: aplica validaciones defensivas tempranas, verifica stock disponible y calcula el total
    public String confirmar(String producto, int cantidad, double precioUnitario, int stockDisponible)
            throws NegocioException {
        // Valida que el nombre del producto no sea nulo ni vacio
        if (producto == null || producto.trim().isEmpty()) {
            throw new DatosPedidoInvalidosException("producto", "El nombre del producto es obligatorio.");
        }
        // Valida que la cantidad solicitada sea positiva
        if (cantidad <= 0) {
            throw new DatosPedidoInvalidosException("cantidad", "La cantidad debe ser mayor que cero.");
        }
        // Valida que el precio unitario sea mayor que cero
        if (precioUnitario <= 0) {
            throw new DatosPedidoInvalidosException("precioUnitario", "El precio unitario debe ser mayor que cero.");
        }
        // Verifica la regla de negocio: no vender mas unidades que el stock disponible
        if (cantidad > stockDisponible) {
            throw new StockInsuficienteException(producto, stockDisponible, cantidad);
        }
        // Calcula el total del pedido y devuelve el resumen formateado con punto decimal
        double total = cantidad * precioUnitario;
        return String.format(Locale.US, "Pedido confirmado: %s x%d | Total=%.2f", producto.trim(), cantidad, total);
    }
}
