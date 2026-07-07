package br.com.codecafe.observer;

import java.util.HashMap;
import java.util.Map;

public class MetricasBebidaObserver implements PedidoCriadoObserver {
    private final Map<String, Integer> totalPorBebida = new HashMap<>();

    @Override
    public void aoCriarPedido(PedidoCriadoEvento evento) {
        int total = totalPorBebida.getOrDefault(evento.getNomeBebida(), 0) + 1;
        totalPorBebida.put(evento.getNomeBebida(), total);
        System.out.println("[MÉTRICAS] Bebida '" + evento.getNomeBebida()
                + "': " + total + " pedido(s) no total");
    }

    public void exibirMetricas() {
        System.out.println("Métricas por bebida: " + totalPorBebida);
    }
}
