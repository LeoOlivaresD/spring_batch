package com.duoc.spring_batch.writer.cuentasAnuales;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.duoc.spring_batch.model.Cuentas_Anuales;

import jakarta.persistence.EntityManagerFactory;

@Configuration
public class WriterCuentasAnualesConfig {
    public WriterCuentasAnualesConfig() {
   }
   @Bean
public JpaItemWriter<Cuentas_Anuales> cuentasAnualesWriter(EntityManagerFactory emf) {
    JpaItemWriter<Cuentas_Anuales> writer = new JpaItemWriter<>();
    writer.setEntityManagerFactory(emf);
    return writer;
}
}
