package com.accenture.exportmetadatabatch.config;

import com.accenture.exportmetadatabatch.dtos.FamilleDto;
import com.accenture.exportmetadatabatch.repositories.MetFamilleRepository;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.util.List;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Autowired
    private MetFamilleRepository metFamilleRepository;

    @Autowired
    private S3Utils s3Utils;

    @Bean
    public Job exportMetadataJob() {
        return jobBuilderFactory.get("exportMetadataJob")
                .start(processFamilleStep())
                .next(processLcdvsStep())
                .build();
    }

    @Bean
    public Step processFamilleStep() {
        return stepBuilderFactory.get("processFamilleStep")
                .<Object[], FamilleDto>chunk(10)
                .reader(familleReader())
                .processor(familleProcessor(1))
                .writer(familleWriter())
                .build();
    }

    @Bean
    public Step processLcdvsStep() {
        return stepBuilderFactory.get("processLcdvsStep")
                .<Object[], FamilleDto>chunk(10)
                .reader(lcdvsReader())
                .processor(familleProcessor(2))
                .writer(familleWriter())
                .build();
    }

    @Bean
    @StepScope
    public ItemReader<Object[]> familleReader() {
        List<Object[]> data = metFamilleRepository.findFamilleCodeAndDescriptionByLanguageCode("en_GB");
        return new ListItemReader<>(data);
    }

    @Bean
    @StepScope
    public ItemReader<Object[]> lcdvsReader() {
        List<Object[]> data = metFamilleRepository.findFamilleAndLcdvsCodeAndDescriptionByLanguageCode("en_GB");
        return new ListItemReader<>(data);
    }

    @Bean
    @StepScope
    public ItemProcessor<Object[], FamilleDto> familleProcessor(int level) {
        return item -> {
            FamilleDto dto = new FamilleDto();
            dto.setFamilleCode((String) item[0]);
            dto.setDescription((String) item[1]);
            if (level == 2) {
                dto.setLcdvsCode((String) item[1]);
                dto.setDescription((String) item[2]);
            }
            dto.setLevel(level);
            return dto;
        };
    }

    @Bean
    @StepScope
    public ItemWriter<FamilleDto> familleWriter() {
        return items -> {
            File file = new File("output.txt"); // Placeholder for actual file logic
            for (FamilleDto item : items) {
                // Write data to file or prepare for S3 upload
            }
            s3Utils.uploadFile("your-bucket-name", "path/to/s3/file", file);
        };
    }
}
