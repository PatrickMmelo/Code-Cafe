package br.com.codecafe.strategy;

public class PoliticaPrecoFactory {
    private PoliticaPrecoFactory() {
    }

    public static PoliticaPreco criar(TipoPoliticaPreco tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo da política de preço não pode ser nula");
        }

        return switch (tipo) {
            case NORMAL -> new PrecoNormalStrategy();
            case PROMO_MANHA -> new PromocaoManhaStrategy();
            case CLIENTE_FIEL -> new ClienteFielStrategy();
        };
    }
}
