package com.ravi.runner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.ravi.model.Employee;

@Component
public class SenderAppRunner implements CommandLineRunner {
	
	@Autowired
	private KafkaTemplate<String, Employee> template;
	
	@Value("${app.tpc.name}")
	private String topicName;
	

	@Override
	public void run(String... args) throws Exception {
		Employee employee=new Employee(1002, "Amit", "Hyd");
		
		template.send(topicName, employee);
		System.out.println("Object sent successfully");
	}

}
