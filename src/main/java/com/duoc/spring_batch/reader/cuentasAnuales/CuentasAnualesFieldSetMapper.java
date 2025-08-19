package com.duoc.spring_batch.reader.cuentasAnuales;

import com.duoc.spring_batch.model.Cuentas_Anuales;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.lang.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CuentasAnualesFieldSetMapper implements FieldSetMapper<Cuentas_Anuales> {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public @NonNull Cuentas_Anuales mapFieldSet(@NonNull FieldSet fieldSet) {
        Cuentas_Anuales cuenta = new Cuentas_Anuales();
        cuenta.setCuentaId(fieldSet.readLong("cuentaId"));
        cuenta.setFecha(LocalDate.parse(fieldSet.readString("fecha"), DATE_FORMATTER));
        cuenta.setTransaccion(fieldSet.readString("transaccion"));
        cuenta.setMonto(fieldSet.readBigDecimal("monto"));
        cuenta.setDescripcion(fieldSet.readString("descripcion"));
        return cuenta;
    }
}