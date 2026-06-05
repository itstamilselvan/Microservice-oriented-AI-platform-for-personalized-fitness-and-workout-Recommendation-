package com.fitness.activityservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;


@Configuration
public class RabbitMqConfig {

    @Bean
    public Queue activityQueue(){
        return new Queue("activity.queue", true);
    }


}
