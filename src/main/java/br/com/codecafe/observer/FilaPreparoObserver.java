package br.com.codecafe.observer;

import java.util.ArrayList;
import java.util.List;

public class FilaPreparoObserver implements PedidoCriadoObserver {
    private final List<String> fila = new ArrayList<>();

    @Override
    public void aoCriarPedido(PedidoCriadoEvento evento) {
        fila.add("#" + evento.getNumeroPedido()
                + " | " + evento.getNomeBebida()
                + " | " + evento.getPoliticaPreco()
                + " | R$ " + evento.getValorFinal());
        System.out.println("[FILA] Pedido #" + evento.getNumeroPedido()
                + " adicionado. Total na fila: " + fila.size() + " pedido(s)");
    }

    public void exibirFila() {
        System.out.println("Fila de preparo:");
        for (String item : fila) {
            System.out.println(item);
        }
    }
}
