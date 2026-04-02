package com.fidzulu.review;

import com.fidzulu.common.utils.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;

@Generated
@SpringBootApplication
public class ReviewServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReviewServiceApplication.class, args);
    }

    @Bean
    @Scope("prototype")
    public Logger logger(org.springframework.beans.factory.InjectionPoint ip) {
        return LoggerFactory.getLogger(
                ip.getMember() != null ? ip.getMember().getDeclaringClass() : ReviewServiceApplication.class);
    }
}
