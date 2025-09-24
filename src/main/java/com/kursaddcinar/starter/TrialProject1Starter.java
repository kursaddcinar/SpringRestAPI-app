package com.kursaddcinar.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"com.kursaddcinar"})
@ComponentScan(basePackages = {"com.kursaddcinar"})
@EnableJpaRepositories(basePackages = {"com.kursaddcinar"})
//@EnableConfigurationProperties(value = GlobalProperties.class)
public class TrialProject1Starter {

	public static void main(String[] args) {
		SpringApplication.run(TrialProject1Starter.class, args);
	}

}
