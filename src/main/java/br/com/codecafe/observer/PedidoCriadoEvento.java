package br.com.codecafe.observer;

import br.com.codecafe.strategy.TipoPoliticaPreco;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class PedidoCriadoEvento {
    private final int numeroPedido;
    private final String emailCliente;
    private final String nomeCliente;
    private final String nomeBebida;
    private final TipoPoliticaPreco politicaPreco;
    private final BigDecimal valorFinal;
    private final LocalDateTime criadoEm;

    public PedidoCriadoEvento(int numeroPedido,
                              String emailCliente,
                              String nomeCliente,
                              String nomeBebida,
                              TipoPoliticaPreco politicaPreco,
                              BigDecimal valorFinal) {
        this.numeroPedido = numeroPedido;
        this.emailCliente = emailCliente;
        this.nomeCliente = nomeCliente;
        this.nomeBebida = nomeBebida;
        this.politicaPreco = politicaPreco;
        this.valorFinal = valorFinal;
        this.criadoEm = LocalDateTime.now();
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getNomeBebida() {
        return nomeBebida;
    }

    public TipoPoliticaPreco getPoliticaPreco() {
        return politicaPreco;
    }

    public BigDecimal getValorFinal() {
        return valorFinal;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}
