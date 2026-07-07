package br.com.codecafe;

import br.com.codecafe.adapter.MensagemPedidoAdapter;
import br.com.codecafe.adapter.NotificadorPedido;
import br.com.codecafe.builder.PedidoCafeBuilder;
import br.com.codecafe.decorator.LogPedidoDecorator;
import br.com.codecafe.decorator.PedidoServiceImpl;
import br.com.codecafe.decorator.ServicoPedido;
import br.com.codecafe.decorator.ValidacaoDuplicidadeDecorator;
import br.com.codecafe.factory.Bebida;
import br.com.codecafe.factory.BebidaFactory;
import br.com.codecafe.factory.TipoBebida;
import br.com.codecafe.model.PedidoCafe;
import br.com.codecafe.observer.ConfirmacaoClienteObserver;
import br.com.codecafe.observer.FilaPreparoObserver;
import br.com.codecafe.observer.MetricasBebidaObserver;
import br.com.codecafe.observer.PedidoEventPublisher;
import br.com.codecafe.observer.PedidoFacade;
import br.com.codecafe.strategy.GerenciadorPreco;
import br.com.codecafe.strategy.PoliticaPreco;
import br.com.codecafe.strategy.PoliticaPrecoFactory;
import br.com.codecafe.strategy.TipoPoliticaPreco;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("======= CODE CAFÉ =======");

        System.out.println("\n1) Builder");
        PedidoCafe pedidoCompleto = new PedidoCafeBuilder()
                .numeroPedido(1)
                .nomeCliente("Patrick")
                .emailCliente("patrick@email.com")
                .bebida("Cappuccino")
                .tamanho("Grande")
                .observacao("Pouco açúcar")
                .adicionarExtra("Canela")
                .adicionarExtra("Chantilly")
                .paraViagem(true)
                .build();

        PedidoCafe pedidoBasico = new PedidoCafeBuilder()
                .numeroPedido(2)
                .nomeCliente("Sophia")
                .emailCliente("sophia@email.com")
                .bebida("Café Expresso")
                .build();

        System.out.println(pedidoCompleto);
        System.out.println(pedidoBasico);

        try {
            new PedidoCafeBuilder()
                    .numeroPedido(3)
                    .nomeCliente("Cliente sem e-mail")
                    .emailCliente("email-invalido")
                    .bebida("Cappuccino")
                    .build();
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro esperado no Builder: " + erro.getMessage());
        }

        System.out.println("\n2) Factory Method");
        List<Bebida> bebidas = List.of(
                BebidaFactory.criar(TipoBebida.CAFE_EXPRESSO),
                BebidaFactory.criar(TipoBebida.CAPPUCCINO),
                BebidaFactory.criar(TipoBebida.CHA_GELADO)
        );

        for (Bebida bebida : bebidas) {
            System.out.println(bebida.getNome() + " | "
                    + bebida.getDescricao() + " | Preço base: R$ "
                    + bebida.getPrecoBase());
        }

        System.out.println("\n3) Strategy");
        Bebida cappuccino = BebidaFactory.criar(TipoBebida.CAPPUCCINO);
        GerenciadorPreco gerenciadorPreco = new GerenciadorPreco();
        PoliticaPreco normal = PoliticaPrecoFactory.criar(TipoPoliticaPreco.NORMAL);
        PoliticaPreco promoManha = PoliticaPrecoFactory.criar(TipoPoliticaPreco.PROMO_MANHA);
        PoliticaPreco clienteFiel = PoliticaPrecoFactory.criar(TipoPoliticaPreco.CLIENTE_FIEL);

        gerenciadorPreco.exibirValor(pedidoCompleto, cappuccino, normal);
        gerenciadorPreco.exibirValor(pedidoCompleto, cappuccino, promoManha);
        gerenciadorPreco.exibirValor(pedidoCompleto, cappuccino, clienteFiel);

        BigDecimal valorNormal = normal.calcular(cappuccino, pedidoCompleto);

        System.out.println("\n4) Adapter");
        NotificadorPedido notificador = new MensagemPedidoAdapter();
        notificador.notificarCriacao(pedidoCompleto, "R$ " + valorNormal);
        notificador.notificarFinalizacao(pedidoCompleto.getNumeroPedido(), "Retirado no balcão");

        System.out.println("\n5) Decorator");
        ServicoPedido servicoPedido = new LogPedidoDecorator(
                new ValidacaoDuplicidadeDecorator(
                        new PedidoServiceImpl()
                )
        );

        System.out.println(servicoPedido.registrar(pedidoCompleto));
        System.out.println(servicoPedido.registrar(pedidoBasico));

        try {
            servicoPedido.registrar(pedidoCompleto);
        } catch (IllegalStateException erro) {
            System.out.println("Erro esperado no Decorator: " + erro.getMessage());
        }

        System.out.println("\n6) Observer");
        PedidoEventPublisher publisher = new PedidoEventPublisher();
        FilaPreparoObserver fila = new FilaPreparoObserver();
        MetricasBebidaObserver metricas = new MetricasBebidaObserver();

        publisher.registrar(new ConfirmacaoClienteObserver());
        publisher.registrar(fila);
        publisher.registrar(metricas);

        PedidoFacade facade = new PedidoFacade(publisher);
        facade.abrirPedido(pedidoCompleto, cappuccino, TipoPoliticaPreco.NORMAL);
        facade.abrirPedido(pedidoBasico, BebidaFactory.criar(TipoBebida.CAFE_EXPRESSO), TipoPoliticaPreco.PROMO_MANHA);

        fila.exibirFila();
        metricas.exibirMetricas();

        System.out.println("\nFim da demonstração do Code Café.");
    }
}
