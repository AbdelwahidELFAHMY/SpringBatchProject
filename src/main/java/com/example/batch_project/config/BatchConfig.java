package com.example.batch_project.config;

import com.example.batch_project.dto.JsonSpectatorDTO;
import com.example.batch_project.dto.XmlSpectatorDTO;
import com.example.batch_project.items.ProcessedSpectatorData;
import com.example.batch_project.items.SpectatorItemWriter;
import com.example.batch_project.items.SpectatorProcessor;
import com.example.batch_project.items.XmlSpectatorProcessor;
import jakarta.xml.bind.ValidationException;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.json.JacksonJsonObjectReader;
import org.springframework.batch.item.json.JsonItemReader;
import org.springframework.batch.item.json.builder.JsonItemReaderBuilder;
import org.springframework.batch.item.xml.StaxEventItemReader;
import org.springframework.batch.item.xml.builder.StaxEventItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.transaction.PlatformTransactionManager;


@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public Jaxb2Marshaller spectatorMarshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setClassesToBeBound(XmlSpectatorDTO.class);
        return marshaller;
    }

    @Bean
    public StaxEventItemReader<XmlSpectatorDTO> xmlSpectatorReader(Jaxb2Marshaller spectatorMarshaller) {
        return new StaxEventItemReaderBuilder<XmlSpectatorDTO>()
                .name("xmlSpectatorReader")
                .resource(new ClassPathResource("input/spectators.xml"))
                .addFragmentRootElements("spectatorEntry")
                .unmarshaller(spectatorMarshaller)
                .build();
    }

    @Bean
    public JsonItemReader<JsonSpectatorDTO> jsonSpectatorReader() {
        return new JsonItemReaderBuilder<JsonSpectatorDTO>()
                .name("jsonSpectatorReader")
                .resource(new ClassPathResource("input/spectators.json"))
                .jsonObjectReader(new JacksonJsonObjectReader<>(JsonSpectatorDTO.class))
                .build();
    }

    @Bean
    public Step jsonSpectatorStep(JobRepository jobRepository,
                                  PlatformTransactionManager transactionManager,
                                  JsonItemReader<JsonSpectatorDTO> reader,
                                  SpectatorProcessor processor,
                                  SpectatorItemWriter writer) {

        return new StepBuilder("jsonSpectatorStep", jobRepository)
                .<JsonSpectatorDTO, ProcessedSpectatorData>chunk(2, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .skip(ValidationException.class)
                .skipLimit(4)
                .build();
    }

    @Bean
    public Step xmlSpectatorStep(JobRepository jobRepository,
                                 PlatformTransactionManager transactionManager,
                                 StaxEventItemReader<XmlSpectatorDTO> reader,
                                 XmlSpectatorProcessor processor,
                                 SpectatorItemWriter writer) {

        return new StepBuilder("xmlSpectatorStep", jobRepository)
                .<XmlSpectatorDTO, ProcessedSpectatorData>chunk(2, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .skip(ValidationException.class)
                .skipLimit(4)
                .build();
    }

    @Bean
    public Job spectatorJob(JobRepository jobRepository,
                            Step jsonSpectatorStep,
                            Step xmlSpectatorStep) {

        return new JobBuilder("spectatorJob", jobRepository)
                .start(jsonSpectatorStep)
                .next(xmlSpectatorStep)
                .build();
    }


}
