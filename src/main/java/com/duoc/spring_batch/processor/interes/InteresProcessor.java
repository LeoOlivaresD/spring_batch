package com.duoc.spring_batch.processor.interes;

import com.duoc.spring_batch.model.Interes;
import com.duoc.spring_batch.processor.BaseProcessor;

public class InteresProcessor extends BaseProcessor<Interes> {
    @Override
    protected void validate(Interes item) {
        if (item.getSaldo() == null || item.getEdad() == null) {
            throw new IllegalArgumentException("Saldo o edad inválido");
        }
    }

    @Override
    protected void normalize(Interes item) {
        item.setNombre(item.getNombre().trim());
        item.setTipo(item.getTipo().toLowerCase());
    }
}

