package br.com.codecafe.strategy;

import br.com.codecafe.factory.Bebida;
import br.com.codecafe.model.PedidoCafe;

import java.math.BigDecimal;
import java.math.RoundingMode;

class PromocaoManhaStrategy implements PoliticaPreco {
    @Override
    public BigDecimal calcular(Bebida bebida, PedidoCafe pedido) {
        return calcularSubtotal(bebida, pedido)
                .multiply(BigDecimal.valueOf(0.90))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getDescricao() {
        return "Promoção da manhã com 10% de desconto";
    }
}
