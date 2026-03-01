package com.javaexpress.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import com.javaexpress.model.Product;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

	// Job Bean -> JobRepository and Step
	@Bean
	Job job(JobRepository jobRepository,Step step) {
		return new JobBuilder("job1", jobRepository)
				.incrementer(new RunIdIncrementer())
				.start(step) // sigle step - you may have multiple steps
				.build();
	}
	
	// Step Bean -> Reader,procesor,write and transactionManager
	@Bean
	Step step(JobRepository jobRepository,
			PlatformTransactionManager transactionManager,
			ItemReader<Product> itemReader,
			ItemProcessor<Product, Product> itemProcessor,
			ItemWriter<Product> itemWriter) {
		return new StepBuilder("step1", jobRepository)
				.<Product,Product>chunk(10, transactionManager)
				.reader(itemReader)
				.processor(itemProcessor)
				.writer(itemWriter)
				.build();
	}
	
	@Bean
	FlatFileItemReader<Product> itemReader(){
		return new FlatFileItemReaderBuilder<Product>()
				.name("reader")
				.resource(new ClassPathResource("products.csv")) // src/main/resources
				.delimited()
				.names("name","description","price","stock")
				.targetType(Product.class)
				.build();
	}

	
}
