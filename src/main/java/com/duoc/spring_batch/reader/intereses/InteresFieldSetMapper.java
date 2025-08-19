package com.duoc.spring_batch.reader.intereses;

import com.duoc.spring_batch.model.Interes;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.lang.NonNull;

public class InteresFieldSetMapper implements FieldSetMapper<Interes> {
    @Override
    public @NonNull Interes mapFieldSet(@NonNull FieldSet fieldSet) {
        Interes interes = new Interes();
        interes.setCuentaId(fieldSet.readLong("cuenta_id"));
        interes.setNombre(fieldSet.readString("nombre"));
        interes.setSaldo(fieldSet.readDouble("saldo"));
        interes.setEdad(fieldSet.readInt("edad"));
        interes.setTipo(fieldSet.readString("tipo"));
        return interes;
    }
}

