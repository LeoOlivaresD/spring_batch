package com.duoc.spring_batch.reader.transacciones;

import com.duoc.spring_batch.model.Transaccion;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.lang.NonNull;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TransaccionFieldSetMapper implements FieldSetMapper<Transaccion> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public @NonNull Transaccion mapFieldSet(@NonNull FieldSet fieldSet) {
        Transaccion tx = new Transaccion();
        tx.setId(fieldSet.readLong("id"));
        tx.setFecha(LocalDate.parse(fieldSet.readString("fecha"), FORMATTER));
        tx.setMonto(fieldSet.readDouble("monto"));
        tx.setTipo(fieldSet.readString("tipo"));
        return tx;
    }
}
