package com.accenture.exportmetadatabatch.config;

import com.accenture.exportmetadatabatch.dtos.FamilleDto;
import com.accenture.exportmetadatabatch.repositories.MetFamilleRepository;
import com.accenture.techpubs.aws.S3Utils;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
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

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    @Bean
    public Job exportMetadataJob() {
        return jobBuilderFactory.get("exportMetadataJob")
                .start(processFamilleStep())
                .next(processLcdvsStep())
                .build();
    }
    @Bean
    public Job yourJob() {
        return jobBuilderFactory.get("yourJob")
                .start(processFamilleStep())
                .next(processLcdvsStep())
                .build();
    }

    @Bean
    public Step processFamilleStep() {
        return stepBuilderFactory.get("processFamilleStep")
                .<Object[], FamilleDto>chunk(10)
                .reader(familleReader())
                .processor(familleProcessorLevel1())
                .writer(familleWriter())
                .build();
    }

    @Bean
    public Step processLcdvsStep() {
        return stepBuilderFactory.get("processLcdvsStep")
                .<Object[], FamilleDto>chunk(10)
                .reader(lcdvsReader())
                .processor(familleProcessorLevel2())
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
    public ItemProcessor<Object[], FamilleDto> familleProcessorLevel1() {
        return item -> {
            FamilleDto dto = new FamilleDto();
            dto.setFamilleCode((String) item[0]);
            dto.setDescription((String) item[1]);
            dto.setLevel(1);
            return dto;
        };
    }

    @Bean
    @StepScope
    public ItemProcessor<Object[], FamilleDto> familleProcessorLevel2() {
        return item -> {
            FamilleDto dto = new FamilleDto();
            dto.setFamilleCode((String) item[0]);
            dto.setLcdvsCode((String) item[1]);
            dto.setDescription((String) item[2]);
            dto.setLevel(2);
            return dto;
        };
    }

    @Bean
    @StepScope
    public ItemWriter<FamilleDto> familleWriter() {
        return items -> {
            File file = new File("output.xml");
            try {
                convertToXml((List<FamilleDto>) items, file);
                s3Utils.uploadFile(bucketName, "path/to/s3/file", file);
            } catch (Exception e) {
                // If S3 upload fails, store the file locally
                storeLocally(file, (List<FamilleDto>) items);
            }
        };
    }

    private void storeLocally(File file, List<FamilleDto> items) {
        try {
            // Write data to the local file
            convertToXml(items, file);
            System.out.println("Data stored locally: " + file.getAbsolutePath());
        } catch (Exception ex) {
            // Handle any exceptions during local storage
            System.err.println("Failed to store data locally: " + ex.getMessage());
        }
    }

    private void convertToXml(List<FamilleDto> items, File file) throws JAXBException {
        JAXBContext jaxbContext = JAXBContext.newInstance(FamilleDtoWrapper.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        FamilleDtoWrapper wrapper = new FamilleDtoWrapper();
        wrapper.setItems(items);

        marshaller.marshal(wrapper, file);
    }

    // Wrapper class for JAXB marshalling
    public static class FamilleDtoWrapper {
        private List<FamilleDto> items;

        public List<FamilleDto> getItems() {
            return items;
        }

        public void setItems(List<FamilleDto> items) {
            this.items = items;
        }
    }
}
