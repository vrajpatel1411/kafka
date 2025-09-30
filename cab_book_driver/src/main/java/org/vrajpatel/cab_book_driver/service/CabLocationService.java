package org.vrajpatel.cab_book_driver.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.vrajpatel.cab_book_driver.AppConstant;
import org.vrajpatel.cab_book_driver.model.dataDto;

@Service
public class CabLocationService {

    @Autowired
    private KafkaTemplate<String, dataDto> kafkaTemplate;


    public boolean updateLocation(String location, int range) {
        kafkaTemplate.send(AppConstant.CAB_LOCATION,new dataDto(location,range));
        return true;
    }

    public boolean updateLocation2(String location, int range) {
        kafkaTemplate.send(AppConstant.CAB_LOCATION2,new dataDto(location,range));
        return true;
    }
}

