package com.duoc.spring_batch.reader.transacciones;

import com.duoc.spring_batch.model.Transaccion;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class ReaderTransaccionConfig {
    @Bean
    public FlatFileItemReader<Transaccion> transaccionReader() {
        return new FlatFileItemReaderBuilder<Transaccion>()
            .name("transaccionReader")
            .resource(new ClassPathResource("data/transacciones.csv"))
            .delimited()
            .names("id", "fecha", "monto", "tipo")
            .fieldSetMapper(new TransaccionFieldSetMapper())
            .linesToSkip(1)
            .build();
    }
}

