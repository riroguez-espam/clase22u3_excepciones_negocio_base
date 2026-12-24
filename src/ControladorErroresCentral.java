public class ControladorErroresCentral {
    private final ValidadorPedido validador = new ValidadorPedido();

    // TODO 3
    public String procesarPedido(String producto, int cantidad, double precioUnitario, int stockDisponible) {
        try {
            // Ejecuta la validacion y confirmacion del pedido
            String resultado = validador.confirmar(producto, cantidad, precioUnitario, stockDisponible);
            // Devuelve respuesta exitosa con codigo 200 OK
            return "[200 OK] " + resultado;
        } catch (StockInsuficienteException e) {
            // Captura conflicto de regla de negocio antes que NegocioException (mayor especificidad)
            return "[409 " + e.getCodigoError() + "] " + e.getMessage();
        } catch (DatosPedidoInvalidosException e) {
            // Captura datos de entrada invalidos indicando el campo afectado
            return "[400 " + e.getCampo().toUpperCase() + "] " + e.getMessage();
        } catch (NegocioException e) {
            // Captura cualquier otra excepcion verificada del dominio de negocio
            return "[422 " + e.getCodigoError() + "] " + e.getMessage();
        }
    }
}
