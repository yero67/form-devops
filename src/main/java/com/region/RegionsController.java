package com.region;

import com.ressources.Departement;
import kafka.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegionsController {

    @Value("${spring.application.name}")
    String name;

    @Autowired
    private MessageProducer messageProducer;

    @GetMapping(value = "/regions")
    public String name(){
        Departement departement = new Departement();
        departement.setType("Alsace");
        departement.setId("4");
        departement.setNumber("213456789");
        messageProducer.sendMessage("my-topic", departement);
        return name;
    }
}
