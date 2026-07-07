package br.com.codecafe.strategy;

import br.com.codecafe.factory.Bebida;
import br.com.codecafe.model.PedidoCafe;

import java.math.BigDecimal;

class PrecoNormalStrategy implements PoliticaPreco {
    @Override
    public BigDecimal calcular(Bebida bebida, PedidoCafe pedido) {
        return calcularSubtotal(bebida, pedido);
    }

    @Override
    public String getDescricao() {
        return "Preço normal do balcão";
    }
}
