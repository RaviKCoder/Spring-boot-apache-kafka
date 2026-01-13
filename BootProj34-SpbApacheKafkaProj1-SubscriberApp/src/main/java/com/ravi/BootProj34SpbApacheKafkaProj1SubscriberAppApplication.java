package com.ravi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class BootProj34SpbApacheKafkaProj1SubscriberAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootProj34SpbApacheKafkaProj1SubscriberAppApplication.class, args);
	}

}
