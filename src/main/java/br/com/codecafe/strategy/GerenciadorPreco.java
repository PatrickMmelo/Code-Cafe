package br.com.codecafe.strategy;

import br.com.codecafe.factory.Bebida;
import br.com.codecafe.model.PedidoCafe;

import java.math.BigDecimal;

public class GerenciadorPreco {
    public void exibirValor(PedidoCafe pedido, Bebida bebida, PoliticaPreco estrategia) {
        BigDecimal valor = estrategia.calcular(bebida, pedido);
        System.out.println("Pedido #" + pedido.getNumeroPedido()
                + " | " + bebida.getNome()
                + " | " + estrategia.getDescricao()
                + " | Valor final: R$ " + valor);
    }
}
