package notification;

import model.Pedido;

public class EmailNotificador implements NotificadorPedido {

    @Override
    public void notificar(Pedido pedido) {

        System.out.println(
                "Correo enviado a "
                        + pedido.getCliente());

    }
}