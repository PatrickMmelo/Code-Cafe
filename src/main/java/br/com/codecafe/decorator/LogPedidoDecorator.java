package br.com.codecafe.decorator;

import br.com.codecafe.model.PedidoCafe;

import java.time.LocalDateTime;

public class LogPedidoDecorator implements ServicoPedido {
    private final ServicoPedido servicoInterno;

    public LogPedidoDecorator(ServicoPedido servicoInterno) {
        this.servicoInterno = servicoInterno;
    }

    @Override
    public String registrar(PedidoCafe pedido) {
        System.out.println("[LOG] " + LocalDateTime.now()
                + " - Registrando pedido #" + pedido.getNumeroPedido()
                + " - Cliente: " + pedido.getEmailCliente());
        String resultado = servicoInterno.registrar(pedido);
        System.out.println("[LOG] " + LocalDateTime.now()
                + " - Pedido #" + pedido.getNumeroPedido() + " processado");
        return resultado;
    }
}
