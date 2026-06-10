package descuento;

public class DescuentoClienteRegular implements PoliticaDescuento {

    @Override
    public double aplicarDescuento(double valor) {

        return valor * 0.95;

    }
}
