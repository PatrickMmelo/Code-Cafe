package br.com.codecafe.strategy;

import br.com.codecafe.factory.Bebida;
import br.com.codecafe.model.PedidoCafe;

import java.math.BigDecimal;
import java.math.RoundingMode;

class ClienteFielStrategy implements PoliticaPreco {
    @Override
    public BigDecimal calcular(Bebida bebida, PedidoCafe pedido) {
        BigDecimal subtotal = calcularSubtotal(bebida, pedido);
        if (subtotal.compareTo(BigDecimal.valueOf(10.00)) > 0) {
            subtotal = subtotal.subtract(BigDecimal.valueOf(3.00));
        }
        return subtotal.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getDescricao() {
        return "Cliente fiel ganha R$ 3,00 de desconto em pedidos acima de R$ 10,00";
    }
}
