package com.accenture.exportmetadatabatch.config;


import com.accenture.exportmetadatabatch.entities.Famille;
import com.accenture.exportmetadatabatch.entities.Lcdvs;
import com.accenture.exportmetadatabatch.repositories.FamilleRepository;
import com.accenture.exportmetadatabatch.repositories.LcdvsRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Autowired
    public JobBuilderFactory jobBuilderFactory;

    @Autowired
    public StepBuilderFactory stepBuilderFactory;

    @Autowired
    private FamilleRepository familleRepository;

    @Autowired
    private LcdvsRepository lcdvsRepository;

    @Bean
    public Job importJob() {
        return jobBuilderFactory.get("importJob")
                .incrementer(new RunIdIncrementer())
                .flow(step1())
                .end()
                .build();
    }

    @Bean
    public Step step1() {
        return stepBuilderFactory.get("step1")
                .tasklet(new Tasklet() {
                    @Override
                    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
                        List<Famille> familles = familleRepository.findAllFamilles();
                        List<ItemsLevel1> itemsLevel1List = new ArrayList<>();

                        for (Famille famille : familles) {
                            List<Lcdvs> lcdvsDtos = lcdvsRepository.findLcdvsByFamilleCode(famille.getCode());
                            ItemsLevel1 itemsLevel1 = new ItemsLevel1(
                                    famille.getCode(),
                                    famille.getLevel(),
                                    famille.getDescription(),
                                    lcdvsDtos
                            );
                            itemsLevel1List.add(itemsLevel1);
                        }

                        // Process itemsLevel1List as needed
                        return RepeatStatus.FINISHED;
                    }
                })
                .build();
    }
}
