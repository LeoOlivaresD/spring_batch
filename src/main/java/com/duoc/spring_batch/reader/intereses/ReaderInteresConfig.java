package com.duoc.spring_batch.reader.intereses;

import com.duoc.spring_batch.model.Interes;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class ReaderInteresConfig {
    @Bean
    public FlatFileItemReader<Interes> interesReader() {
        return new FlatFileItemReaderBuilder<Interes>()
            .name("interesReader")
            .resource(new ClassPathResource("data/intereses.csv"))
            .delimited()
            .names("cuenta_id", "nombre", "saldo", "edad", "tipo")
            .fieldSetMapper(new InteresFieldSetMapper())
            .linesToSkip(1)
            .build();
    }
}


