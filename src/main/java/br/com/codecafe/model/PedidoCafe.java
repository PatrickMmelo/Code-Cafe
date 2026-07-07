package br.com.codecafe.model;

import br.com.codecafe.builder.PedidoCafeBuilder;

import java.util.List;

public final class PedidoCafe {
    private final int numeroPedido;
    private final String nomeCliente;
    private final String emailCliente;
    private final String bebida;
    private final String tamanho;
    private final String observacao;
    private final List<String> adicionais;
    private final boolean paraViagem;

    private PedidoCafe(PedidoCafeBuilder builder) {
        this.numeroPedido = builder.getNumeroPedido();
        this.nomeCliente = builder.getNomeCliente();
        this.emailCliente = builder.getEmailCliente();
        this.bebida = builder.getBebida();
        this.tamanho = builder.getTamanho();
        this.observacao = builder.getObservacao();
        this.adicionais = List.copyOf(builder.getAdicionais());
        this.paraViagem = builder.isParaViagem();
    }

    public static PedidoCafe criar(PedidoCafeBuilder builder) {
        return new PedidoCafe(builder);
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

    @Override
    public String toString() {
        return "PedidoCafe{" +
                "numeroPedido=" + numeroPedido +
                ", nomeCliente='" + nomeCliente + '\'' +
                ", emailCliente='" + emailCliente + '\'' +
                ", bebida='" + bebida + '\'' +
                ", tamanho='" + tamanho + '\'' +
                ", observacao='" + observacao + '\'' +
                ", adicionais=" + adicionais +
                ", paraViagem=" + paraViagem +
                '}';
    }
}
