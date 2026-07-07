package br.com.codecafe.observer;

import java.util.ArrayList;
import java.util.List;

public class PedidoEventPublisher {
    private final List<PedidoCriadoObserver> observers = new ArrayList<>();

    public void registrar(PedidoCriadoObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void publicarPedidoCriado(PedidoCriadoEvento evento) {
        for (PedidoCriadoObserver observer : observers) {
            try {
                observer.aoCriarPedido(evento);
            } catch (Exception erro) {
                System.out.println("[OBSERVER] Falha em um observer: " + erro.getMessage());
            }
        }
    }
}
