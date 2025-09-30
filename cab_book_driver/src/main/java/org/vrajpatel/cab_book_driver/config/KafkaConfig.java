package org.vrajpatel.cab_book_driver.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.vrajpatel.cab_book_driver.AppConstant;

@Configuration
public class KafkaConfig {



    @Bean
    public NewTopic cabLocationTopic() {
        return TopicBuilder.name(AppConstant.CAB_LOCATION).build();
    }


}
