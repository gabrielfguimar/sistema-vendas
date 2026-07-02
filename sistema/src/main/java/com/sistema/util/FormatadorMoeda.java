package com.sistema.util;

import org.springframework.stereotype.Component;
import java.text.NumberFormat;
import java.util.Locale;

// Usamos @Component porque é um utilitário genérico do sistema
@Component
public class FormatadorMoeda {

    public String formatarParaReal(double valor) {
        Locale ptBr = new Locale("pt", "BR");
        return NumberFormat.getCurrencyInstance(ptBr).format(valor);
    }
}