package com.duoc.spring_batch.writer.interes;

import com.duoc.spring_batch.model.Interes;
import com.duoc.spring_batch.writer.JpaWriterFactory;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WriterInteresConfig {
    @Bean
    public JpaItemWriter<Interes> interesWriter(EntityManagerFactory emf) {
        return JpaWriterFactory.buildWriter(emf);
    }
}
