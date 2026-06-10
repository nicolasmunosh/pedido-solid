import descuento.DescuentoClienteVip;
import model.Pedido;
import notification.EmailNotificador;
import repository.PedidosRepositoryMemoria;
import service.ProcesarPedidoService;

public class Main {

    public static void main(String[] args) {

        Pedido pedido =
                new Pedido("Nicolas", 100000);

        ProcesarPedidoService servicio =
                new ProcesarPedidoService(
                        new PedidosRepositoryMemoria(),
                        new EmailNotificador(),
                        new DescuentoClienteVip()
                );

        servicio.procesar(pedido);
    }
}