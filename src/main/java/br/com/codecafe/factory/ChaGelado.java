package br.com.codecafe.factory;

import java.math.BigDecimal;

class ChaGelado implements Bebida {
    @Override
    public String getNome() {
        return "Chá Gelado";
    }

    @Override
    public String getDescricao() {
        return "Bebida fria, leve, indicada para dias quentes";
    }

    @Override
    public BigDecimal getPrecoBase() {
        return BigDecimal.valueOf(8.00);
    }
}
