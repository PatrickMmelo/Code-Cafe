package br.com.codecafe.adapter;

import br.com.codecafe.model.PedidoCafe;

import java.util.HashMap;
import java.util.Map;

public class MensagemPedidoAdapter implements NotificadorPedido {
    private final SistemaMensagemFornecedor fornecedor;
    private final Map<Integer, String> destinoPorPedido = new HashMap<>();

    public MensagemPedidoAdapter() {
        this.fornecedor = new SistemaMensagemFornecedor();
    }

    @Override
    public void notificarCriacao(PedidoCafe pedido, String valorFormatado) {
        destinoPorPedido.put(pedido.getNumeroPedido(), pedido.getEmailCliente());
        fornecedor.enviarTexto(
                pedido.getEmailCliente(),
                "Pedido #" + pedido.getNumeroPedido() + " criado",
                "Olá " + pedido.getNomeCliente() + ", seu pedido de " + pedido.getBebida()
                        + " foi recebido. Valor: " + valorFormatado
        );
    }

    @Override
    public void notificarFinalizacao(int numeroPedido, String resumo) {
        String destinatario = destinoPorPedido.getOrDefault(numeroPedido, "caixa@codecafe.com");
        fornecedor.enviarAviso(
                destinatario,
                "PEDIDO_FINALIZADO",
                "Pedido #" + numeroPedido + " - " + resumo
        );
    }
}
