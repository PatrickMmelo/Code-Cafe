package br.com.codecafe.builder;

import br.com.codecafe.model.PedidoCafe;

import java.util.ArrayList;
import java.util.List;

public class PedidoCafeBuilder {
    private int numeroPedido;
    private String nomeCliente;
    private String emailCliente;
    private String bebida;
    private String tamanho = "Médio";
    private String observacao = "Sem observação";
    private final List<String> adicionais = new ArrayList<>();
    private boolean paraViagem = false;

    public PedidoCafeBuilder numeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
        return this;
    }

    public PedidoCafeBuilder nomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
        return this;
    }

    public PedidoCafeBuilder emailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
        return this;
    }

    public PedidoCafeBuilder bebida(String bebida) {
        this.bebida = bebida;
        return this;
    }

    public PedidoCafeBuilder tamanho(String tamanho) {
        this.tamanho = tamanho;
        return this;
    }

    public PedidoCafeBuilder observacao(String observacao) {
        this.observacao = observacao;
        return this;
    }

    public PedidoCafeBuilder adicionarExtra(String adicional) {
        if (adicional != null && !adicional.isBlank()) {
            this.adicionais.add(adicional);
        }
        return this;
    }

    public PedidoCafeBuilder paraViagem(boolean paraViagem) {
        this.paraViagem = paraViagem;
        return this;
    }

    public PedidoCafe build() {
        if (numeroPedido <= 0) {
            throw new IllegalArgumentException("Número do pedido deve ser maior que zero");
        }
        if (nomeCliente == null || nomeCliente.isBlank()) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório");
        }
        if (emailCliente == null || !emailCliente.contains("@")) {
            throw new IllegalArgumentException("E-mail do cliente inválido");
        }
        if (bebida == null || bebida.isBlank()) {
            throw new IllegalArgumentException("Bebida é obrigatória");
        }
        return PedidoCafe.criar(this);
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public String getBebida() {
        return bebida;
    }

    public String getTamanho() {
        return tamanho;
    }

    public String getObservacao() {
        return observacao;
    }

    public List<String> getAdicionais() {
        return List.copyOf(adicionais);
    }

    public boolean isParaViagem() {
        return paraViagem;
    }
}
