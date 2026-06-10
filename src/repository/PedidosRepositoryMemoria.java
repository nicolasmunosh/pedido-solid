package repository;

import model.Pedido;

public class PedidosRepositoryMemoria implements PedidosRepository {

    @Override
    public void guardar(Pedido pedido) {

        System.out.println(
                "Pedido guardado: "
                        + pedido.getCliente());

    }
}