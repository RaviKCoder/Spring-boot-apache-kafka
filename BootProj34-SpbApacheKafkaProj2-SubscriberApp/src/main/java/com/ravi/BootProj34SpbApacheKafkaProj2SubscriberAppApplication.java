package com.ravi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class BootProj34SpbApacheKafkaProj2SubscriberAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootProj34SpbApacheKafkaProj2SubscriberAppApplication.class, args);
	}

}
