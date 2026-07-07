package br.com.codecafe.factory;

import java.math.BigDecimal;

class Cappuccino implements Bebida {
    @Override
    public String getNome() {
        return "Cappuccino";
    }

    @Override
    public String getDescricao() {
        return "Café com leite vaporizado, espuma e um pouco de chocolate";
    }

    @Override
    public BigDecimal getPrecoBase() {
        return BigDecimal.valueOf(12.00);
    }
}
