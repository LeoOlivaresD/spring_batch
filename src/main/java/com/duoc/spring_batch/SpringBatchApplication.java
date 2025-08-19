package com.duoc.spring_batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.orm.jpa.JpaTransactionManager;

import com.duoc.spring_batch.model.Cuentas_Anuales;
import com.duoc.spring_batch.model.Interes;
import com.duoc.spring_batch.model.Transaccion;
import com.duoc.spring_batch.processor.interes.InteresProcessor;
import com.duoc.spring_batch.processor.transaction.TransaccionProcessor;
import com.duoc.spring_batch.reader.cuentasAnuales.ReaderCuentasAnualesConfig;
import com.duoc.spring_batch.reader.intereses.ReaderInteresConfig;
import com.duoc.spring_batch.reader.transacciones.ReaderTransaccionConfig;
import com.duoc.spring_batch.writer.cuentasAnuales.WriterCuentasAnualesConfig;
import com.duoc.spring_batch.writer.interes.WriterInteresConfig;
import com.duoc.spring_batch.writer.transaction.WriterTransaccionConfig;

import jakarta.persistence.EntityManagerFactory;

@SpringBootApplication
@Import({
    ReaderCuentasAnualesConfig.class,
    WriterCuentasAnualesConfig.class,
    ReaderInteresConfig.class,
    WriterInteresConfig.class,
    ReaderTransaccionConfig.class,
    WriterTransaccionConfig.class
})
public class SpringBatchApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBatchApplication.class, args);
    }

    @Bean
    public JpaTransactionManager jpaTransactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }

    @Bean
    public Step stepCuentasAnuales(JobRepository jobRepository,
                                    JpaTransactionManager transactionManager,
                                    ItemReader<Cuentas_Anuales> itemReader,
                                    ItemWriter<Cuentas_Anuales> itemWriter) {
        return new StepBuilder("stepCuentasAnuales", jobRepository)
            .<Cuentas_Anuales, Cuentas_Anuales>chunk(10, transactionManager)
            .reader(itemReader)
            .writer(itemWriter)
            .build();
    }

    @Bean
    public Step stepInteres(JobRepository jobRepository,
                            JpaTransactionManager transactionManager,
                            FlatFileItemReader<Interes> reader,
                            JpaItemWriter<Interes> writer) {
        return new StepBuilder("stepInteres", jobRepository)
            .<Interes, Interes>chunk(10, transactionManager)
            .reader(reader)
            .processor(new InteresProcessor())
            .writer(writer)
            .build();
    }

    @Bean
    public Step stepTransaccion(JobRepository jobRepository,
                                JpaTransactionManager transactionManager,
                                FlatFileItemReader<Transaccion> reader,
                                JpaItemWriter<Transaccion> writer) {
        return new StepBuilder("stepTransaccion", jobRepository)
            .<Transaccion, Transaccion>chunk(10, transactionManager)
            .reader(reader)
            .processor(new TransaccionProcessor())
            .writer(writer)
            .build();
    }

    @Bean
    public Job jobUnificado(JobRepository jobRepository,
                            Step stepCuentasAnuales,
                            Step stepInteres,
                            Step stepTransaccion) {
        return new JobBuilder("jobUnificado", jobRepository)
            .incrementer(new RunIdIncrementer())
            .start(stepCuentasAnuales)
            .next(stepInteres)
            .next(stepTransaccion)
            .build();
    }

    @Bean
    public CommandLineRunner runJob(JobLauncher jobLauncher, Job jobUnificado) {
        return args -> {
            jobLauncher.run(jobUnificado, new org.springframework.batch.core.JobParametersBuilder()
                .addLong("startAt", System.currentTimeMillis())
                .toJobParameters());
        };
    }
}