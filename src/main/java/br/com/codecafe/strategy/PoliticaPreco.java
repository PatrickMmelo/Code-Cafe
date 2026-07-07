package br.com.codecafe.strategy;

import br.com.codecafe.factory.Bebida;
import br.com.codecafe.model.PedidoCafe;

import java.math.BigDecimal;
import java.math.RoundingMode;

public interface PoliticaPreco {
    BigDecimal calcular(Bebida bebida, PedidoCafe pedido);

    String getDescricao();

    default BigDecimal calcularSubtotal(Bebida bebida, PedidoCafe pedido) {
        BigDecimal total = bebida.getPrecoBase();
        total = total.add(BigDecimal.valueOf(pedido.getAdicionais().size() * 2.00));

        if ("Grande".equalsIgnoreCase(pedido.getTamanho())) {
            total = total.add(BigDecimal.valueOf(3.00));
        } else if ("Pequeno".equalsIgnoreCase(pedido.getTamanho())) {
            total = total.subtract(BigDecimal.valueOf(1.00));
        }

        if (pedido.isParaViagem()) {
            total = total.add(BigDecimal.valueOf(1.50));
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
