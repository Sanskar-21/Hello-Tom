package com.HelloTom.chat.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class RabbitQueConfig {

    public static final String QUEUE = "chat_queue";
    public static final String EXCHANGE = "chat_exchange";
    public static final String ROUTING_KEY = "chat_key";

    // 1️⃣ Declare the Queue bean
    @Bean
    public Queue chatQueue() {
        return new Queue(QUEUE, false); // false = non-durable (optional)
    }

    // 2️⃣ Declare the Exchange bean
    @Bean
    public DirectExchange chatExchange() {
        return new DirectExchange(EXCHANGE);
    }

    // 3️⃣ Declare the Binding bean and refer to method names
    @Bean
    public Binding chatBinding(@Qualifier("chatQueue") Queue queue,
                               @Qualifier("chatExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }
}

