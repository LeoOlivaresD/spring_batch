package com.duoc.spring_batch.processor.transaction;

import com.duoc.spring_batch.model.Transaccion;
import com.duoc.spring_batch.processor.BaseProcessor;

public class TransaccionProcessor extends BaseProcessor<Transaccion> {
    @Override
    protected void validate(Transaccion item) {
        if (item.getMonto() == null || item.getFecha() == null) {
            throw new IllegalArgumentException("Monto o fecha inválido");
        }
    }

    @Override
    protected void normalize(Transaccion item) {
        item.setTipo(item.getTipo().toLowerCase());
    }
}
