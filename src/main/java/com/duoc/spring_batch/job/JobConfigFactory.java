package com.duoc.spring_batch.job;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.orm.jpa.JpaTransactionManager;

public class JobConfigFactory {

    public static <T> Job buildJob(String jobName,
                                   JobRepository jobRepository,
                                   ItemReader<T> reader,
                                   ItemProcessor<T, T> processor,
                                   ItemWriter<T> writer,
                                   JpaTransactionManager transactionManager) {

        Step step = new StepBuilder("step-" + jobName, jobRepository)
            .<T, T>chunk(10, transactionManager)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .build();

        return new JobBuilder(jobName, jobRepository)
            .incrementer(new RunIdIncrementer()) // Permite múltiples ejecuciones
            .start(step)
            .build();
    }
}