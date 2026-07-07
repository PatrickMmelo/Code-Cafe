package br.com.codecafe.decorator;

import br.com.codecafe.model.PedidoCafe;

import java.util.HashSet;
import java.util.Set;

public class ValidacaoDuplicidadeDecorator implements ServicoPedido {
    private final ServicoPedido servicoInterno;
    private final Set<Integer> pedidosRegistrados = new HashSet<>();

    public ValidacaoDuplicidadeDecorator(ServicoPedido servicoInterno) {
        this.servicoInterno = servicoInterno;
    }

    @Override
    public String registrar(PedidoCafe pedido) {
        if (pedidosRegistrados.contains(pedido.getNumeroPedido())) {
            throw new IllegalStateException("Pedido #" + pedido.getNumeroPedido() + " já existe no sistema");
        }
        pedidosRegistrados.add(pedido.getNumeroPedido());
        return servicoInterno.registrar(pedido);
    }
}
