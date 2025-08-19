package com.duoc.spring_batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.orm.jpa.JpaTransactionManager;

import com.duoc.spring_batch.job.JobConfigFactory;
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
@Import({ReaderCuentasAnualesConfig.class,WriterCuentasAnualesConfig.class,ReaderInteresConfig.class,
    WriterInteresConfig.class,
    ReaderTransaccionConfig.class,
    WriterTransaccionConfig.class
})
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

	@Bean
	public Job interesJob(JobRepository jobRepository,
						FlatFileItemReader<Interes> interesReader,
						JpaItemWriter<Interes> interesWriter,
						JpaTransactionManager transactionManager) {
		return JobConfigFactory.buildJob(
			"interesJob",
			jobRepository,
			interesReader,
			new InteresProcessor(),
			interesWriter,
			transactionManager
		);
	}

	@Bean
	public Job transaccionJob(JobRepository jobRepository,
							FlatFileItemReader<Transaccion> transaccionReader,
							JpaItemWriter<Transaccion> transaccionWriter,
							JpaTransactionManager transactionManager) {
		return JobConfigFactory.buildJob(
			"transaccionJob",
			jobRepository,
			transaccionReader,
			new TransaccionProcessor(),
			transaccionWriter,
			transactionManager
		);
	}



   public static void main(String[] args) {
		SpringApplication.run(SpringBatchApplication.class, args);
	}

}
