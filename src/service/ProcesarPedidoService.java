package service;

import descuento.PoliticaDescuento;
import model.Pedido;
import notification.NotificadorPedido;
import repository.PedidosRepository;
import usecase.ProcesarPedidoUseCase;

public class ProcesarPedidoService
        implements ProcesarPedidoUseCase {

    private final PedidosRepository repository;
    private final NotificadorPedido notificador;
    private final PoliticaDescuento politica;

    public ProcesarPedidoService(
            PedidosRepository repository,
            NotificadorPedido notificador,
            PoliticaDescuento politica) {

        this.repository = repository;
        this.notificador = notificador;
        this.politica = politica;
    }

    @Override
    public void procesar(Pedido pedido) {

        double valorFinal =
                politica.aplicarDescuento(
                        pedido.getValor());

        System.out.println(
                "Valor final: " + valorFinal);

        repository.guardar(pedido);

        notificador.notificar(pedido);
    }
}