package com.duoc.spring_batch.writer.transaction;

import com.duoc.spring_batch.model.Transaccion;
import com.duoc.spring_batch.writer.JpaWriterFactory;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WriterTransaccionConfig {
    @Bean
    public JpaItemWriter<Transaccion> transaccionWriter(EntityManagerFactory emf) {
        return JpaWriterFactory.buildWriter(emf);
    }
}

