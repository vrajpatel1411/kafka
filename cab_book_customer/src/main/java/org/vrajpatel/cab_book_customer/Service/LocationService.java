package org.vrajpatel.cab_book_customer.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.vrajpatel.cab_book_customer.dataDto;

@Service
public class LocationService {

    @Async
    @KafkaListener(topics = "cab-location" , groupId = "user-group")
    public void cabLocation(dataDto dto) {
        System.out.println("User-group1 "+dto);
    }

    @KafkaListener(topics = "cab-location1", groupId="user-group2")
    public void cabLocation1(dataDto dto) {
        System.out.println("User-group2 "+ dto);
    }
}
