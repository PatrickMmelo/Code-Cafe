package br.com.codecafe.observer;

import br.com.codecafe.factory.Bebida;
import br.com.codecafe.model.PedidoCafe;
import br.com.codecafe.strategy.PoliticaPreco;
import br.com.codecafe.strategy.PoliticaPrecoFactory;
import br.com.codecafe.strategy.TipoPoliticaPreco;

import java.math.BigDecimal;

public class PedidoFacade {
    private final PedidoEventPublisher publisher;

    public PedidoFacade(PedidoEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void abrirPedido(PedidoCafe pedido, Bebida bebida, TipoPoliticaPreco tipoPolitica) {
        PoliticaPreco politicaPreco = PoliticaPrecoFactory.criar(tipoPolitica);
        BigDecimal valorFinal = politicaPreco.calcular(bebida, pedido);

        PedidoCriadoEvento evento = new PedidoCriadoEvento(
                pedido.getNumeroPedido(),
                pedido.getEmailCliente(),
                pedido.getNomeCliente(),
                bebida.getNome(),
                tipoPolitica,
                valorFinal
        );

        publisher.publicarPedidoCriado(evento);
    }
}
