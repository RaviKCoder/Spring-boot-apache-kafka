package com.ravi.runner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class SenderAppRunner implements CommandLineRunner {
	
	@Autowired
	private KafkaTemplate<String, String> template;
	
	@Value("${app.tpc.name}")
	private String topicName;
	
	Scanner sc=new Scanner(System.in);
	
	@Override
	public void run(String... args) throws Exception {
		try {
			String msg=null;
			
			
			do {
				
				System.out.print("Enter message: ");
				msg=sc.nextLine();
				template.send(topicName, msg);
				
			}while(!msg.equals("end"));
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
