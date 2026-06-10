package descuento;

public class DescuentoClienteVip implements PoliticaDescuento {

    @Override
    public double aplicarDescuento(double valor) {

        return valor * 0.80;

    }
}
