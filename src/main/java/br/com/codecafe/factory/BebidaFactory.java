package br.com.codecafe.factory;

public class BebidaFactory {
    private BebidaFactory() {
    }

    public static Bebida criar(TipoBebida tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de bebida não pode ser nulo");
        }

        return switch (tipo) {
            case CAFE_EXPRESSO -> new CafeExpresso();
            case CAPPUCCINO -> new Cappuccino();
            case CHA_GELADO -> new ChaGelado();
        };
    }
}
