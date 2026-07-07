package br.com.codecafe.factory;

import java.math.BigDecimal;

class CafeExpresso implements Bebida {
    @Override
    public String getNome() {
        return "Café Expresso";
    }

    @Override
    public String getDescricao() {
        return "Café curto, forte e simples para pedidos rápidos";
    }

    @Override
    public BigDecimal getPrecoBase() {
        return BigDecimal.valueOf(6.50);
    }
}
