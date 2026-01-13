package com.ravi.subscriber;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Subscriber {
	@KafkaListener(topics = "${app.tpc.name}",groupId = "group1")
	public void readMessage(String msg) {
		System.out.println(msg);
	}

}
