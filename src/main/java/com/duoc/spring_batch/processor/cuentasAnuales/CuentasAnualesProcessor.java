package com.duoc.spring_batch.processor.cuentasAnuales;

import com.duoc.spring_batch.model.Cuentas_Anuales;
import com.duoc.spring_batch.processor.BaseProcessor;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CuentasAnualesProcessor extends BaseProcessor<Cuentas_Anuales> {

    @Override
    protected void validate(Cuentas_Anuales item) {
        if (item.getFecha() == null || item.getMonto() == null) {
            throw new IllegalArgumentException("Fecha o monto inválido");
        }
    }

    @Override
    protected void normalize(Cuentas_Anuales item) {
        item.setDescripcion(item.getDescripcion().trim());
        item.setMonto(item.getMonto().setScale(2, BigDecimal.ROUND_HALF_UP));
        if (item.getFecha().isAfter(LocalDate.now())) {
            item.setFecha(LocalDate.now());
        }
    }
}