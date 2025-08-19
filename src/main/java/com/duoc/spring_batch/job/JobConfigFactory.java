package com.duoc.spring_batch.job;

import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.jdbc.support.JdbcTransactionManager;

public class JobConfigFactory {

    public static <T> Job buildJob(String jobName,
                                   JobRepository jobRepository,
                                   ItemReader<T> reader,
                                   ItemProcessor<T, T> processor,
                                   ItemWriter<T> writer,
                                   JdbcTransactionManager transactionManager) {

        Step step = new StepBuilder("step-" + jobName, jobRepository)
            .<T, T>chunk(10, transactionManager)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .build();

        return new JobBuilder(jobName, jobRepository)
            .incrementer(new RunIdIncrementer())
            .start(step)
            .build();
    }
}