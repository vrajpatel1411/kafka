package org.vrajpatel.cab_book_driver.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.vrajpatel.cab_book_driver.service.CabLocationService;

import java.util.Map;

@RestController
@RequestMapping("/location")
public class CabLocationController {


    @Autowired
    private CabLocationService cabLocationService;

    @PutMapping
    public ResponseEntity<Map> updateLocation() throws InterruptedException {
        int range=5;
        while(range>0){
            cabLocationService.updateLocation(Math.random()+" , "+Math.random() , range);
            cabLocationService.updateLocation2(Math.random()+" , "+Math.random() , range);
            Thread.sleep(1000);
            range--;
        }
        return new ResponseEntity<>(Map.of("message","Location Update"), HttpStatus.OK);
    }

}
