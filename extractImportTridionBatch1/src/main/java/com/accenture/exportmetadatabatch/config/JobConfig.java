package com.accenture.exportmetadatabatch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JobConfig {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    //    public Job yourJob() {
//        return jobBuilderFactory.get("yourJob")
//                .incrementer(new RunIdIncrementer())
//                .start(yourStep())
//                .build();
//    }

    @Bean
    public Step yourStep() {
        return stepBuilderFactory.get("yourStep")
                .tasklet(yourTasklet())
                .build();
    }

    @Bean
    public Tasklet yourTasklet() {
        return (contribution, chunkContext) -> {
            System.out.println("Executing tasklet...");
            return RepeatStatus.FINISHED;
        };
    }
}
