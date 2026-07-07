package br.com.codecafe.decorator;

import br.com.codecafe.model.PedidoCafe;

import java.util.ArrayList;
import java.util.List;

public class PedidoServiceImpl implements ServicoPedido {
    private final List<PedidoCafe> pedidos = new ArrayList<>();

    @Override
    public String registrar(PedidoCafe pedido) {
        pedidos.add(pedido);
        return "Pedido #" + pedido.getNumeroPedido() + " registrado com sucesso";
    }

    public List<PedidoCafe> listarPedidos() {
        return List.copyOf(pedidos);
    }
}
