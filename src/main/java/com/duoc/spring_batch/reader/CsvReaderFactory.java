package com.duoc.spring_batch.reader;

import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.core.io.ClassPathResource;

public class CsvReaderFactory {

    public static <T> FlatFileItemReader<T> buildReader(Class<T> targetType, String[] fieldNames, String filePath, FieldSetMapper<T> mapper) {
        return new FlatFileItemReaderBuilder<T>()
            .name("reader-" + targetType.getSimpleName())
            .resource(new ClassPathResource(filePath))
            .delimited()
            .names(fieldNames)
            .fieldSetMapper(mapper)
            .linesToSkip(1)
            .build();
    }
}