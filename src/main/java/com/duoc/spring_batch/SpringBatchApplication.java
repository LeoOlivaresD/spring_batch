package com.duoc.spring_batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.support.JdbcTransactionManager;
import org.springframework.orm.jpa.JpaTransactionManager;

import com.duoc.spring_batch.model.Cuentas_Anuales;
import com.duoc.spring_batch.reader.ReaderCuentasAnualesConfig;
import com.duoc.spring_batch.writer.WriterCuentasAnualesConfig;

import jakarta.persistence.EntityManagerFactory;

import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.support.JdbcTransactionManager;



@SpringBootApplication
@Import({ReaderCuentasAnualesConfig.class,WriterCuentasAnualesConfig.class})
public class SpringBatchApplication {
	
	public SpringBatchApplication(){

	}

	@Bean
	public JpaTransactionManager jpaTransactionManager(EntityManagerFactory emf) {
		return new JpaTransactionManager(emf);
	}

	@Bean
	public Step step(JobRepository jobRepository,
					JpaTransactionManager transactionManager,
					ItemReader<Cuentas_Anuales> itemReader,
					ItemWriter<Cuentas_Anuales> itemWriter) {

		return new StepBuilder("step", jobRepository)
				.<Cuentas_Anuales, Cuentas_Anuales>chunk(10, transactionManager)
				.reader(itemReader)
				.writer(itemWriter)
				.build();
	}

	@Bean
	public Job cuentasAnualesJob(JobRepository jobRepository, Step step) {
    return new JobBuilder("cuentasAnualesJob", jobRepository)
            .incrementer(new RunIdIncrementer()) // Permite múltiples ejecuciones
            .start(step)
            .build();
	}


   public static void main(String[] args) {
		SpringApplication.run(SpringBatchApplication.class, args);
	}

}
