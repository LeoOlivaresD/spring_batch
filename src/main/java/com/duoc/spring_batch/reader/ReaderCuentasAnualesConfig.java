package com.duoc.spring_batch.reader;
import com.duoc.spring_batch.model.Cuentas_Anuales;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;

@Configuration
public class ReaderCuentasAnualesConfig {
    @Bean
    public FlatFileItemReader<Cuentas_Anuales> cuentasAnualesReader() {
        return new FlatFileItemReaderBuilder<Cuentas_Anuales>()
            .name("cuentasAnualesReader")
            .resource(new ClassPathResource("data/cuentas_anuales.csv"))
            .delimited()
            .names("cuentaId", "fecha", "transaccion", "monto", "descripcion")
            .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
                setTargetType(Cuentas_Anuales.class);
            }})
            .linesToSkip(1) // Salta el encabezado
            .build();
    }
}
