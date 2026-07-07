package br.com.codecafe.observer;

public class ConfirmacaoClienteObserver implements PedidoCriadoObserver {
    @Override
    public void aoCriarPedido(PedidoCriadoEvento evento) {
        System.out.println("[CONFIRMAÇÃO] E-mail enviado para " + evento.getEmailCliente()
                + " - Pedido #" + evento.getNumeroPedido()
                + " recebido. Valor: R$ " + evento.getValorFinal());
    }
}
