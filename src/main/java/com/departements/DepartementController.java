package com.departements;

import com.crud.DepartementRepository;
import com.document.DepartementBean;
import com.ressources.Departement;
import kafka.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
public class DepartementController {

    @Autowired
    private DepartementRepository departementRepository;

    @Autowired
    private MessageProducer messageProducer;

    @GetMapping("/departements/{type}")
    public Departement listeDepartement(@PathVariable("type") String type){
        DepartementBean departementBean = departementRepository.findByType(type);

        Departement departement = new Departement();
        departement.setId(departementBean.getId());
        departement.setNumber(departementBean.getNumber());
        departement.setType(departementBean.getType());

        return departement;
    }

    @PostMapping("/departement")
    public void ajouterDepartement(@RequestBody Departement departement){
        if(Objects.nonNull(departement)){
            DepartementBean departementBean = new DepartementBean();
            departementBean.setType(departement.getType());
            departementBean.setNumber(departement.getNumber());

            departementRepository.insert(departementBean);
            messageProducer.sendMessage("my-topic",departement );
        }
    }
}
