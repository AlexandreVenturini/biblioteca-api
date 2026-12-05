package com.example.biblioteca_api.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Moeda {

    public static final int CASAS_DECIMAIS = 2;
    public static final RoundingMode ARREDONDAMENTO = RoundingMode.HALF_UP;
    public static final BigDecimal ZERO = BigDecimal.ZERO.setScale(CASAS_DECIMAIS, ARREDONDAMENTO);

    private Moeda() {
    }
}
