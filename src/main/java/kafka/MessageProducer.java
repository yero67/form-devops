package kafka;

import com.ressources.Departement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class MessageProducer {

    @Autowired
    private KafkaTemplate<String, Departement> kafkaTemplate;

    public MessageProducer(){

    }

    public void sendMessage(String topic, Departement message){
        kafkaTemplate.send(topic, message);
    }
}
