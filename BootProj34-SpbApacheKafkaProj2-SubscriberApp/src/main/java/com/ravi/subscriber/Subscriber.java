package com.ravi.subscriber;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.ravi.model.Employee;

@Component
public class Subscriber {
	@KafkaListener(topics = "${app.tpc.name}",groupId = "group1")
	public void readMessage(Employee employee) {
		System.out.println(employee);
	}

}
