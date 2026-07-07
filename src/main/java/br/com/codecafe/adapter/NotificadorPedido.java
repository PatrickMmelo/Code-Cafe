package br.com.codecafe.adapter;

import br.com.codecafe.model.PedidoCafe;

public interface NotificadorPedido {
    void notificarCriacao(PedidoCafe pedido, String valorFormatado);
    void notificarFinalizacao(int numeroPedido, String resumo);
}
