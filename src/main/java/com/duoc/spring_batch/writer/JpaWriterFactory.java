package com.duoc.spring_batch.writer;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaItemWriter;

public class JpaWriterFactory {

    public static <T> JpaItemWriter<T> buildWriter(EntityManagerFactory emf) {
        JpaItemWriter<T> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(emf);
        return writer;
    }
}

