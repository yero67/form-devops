package kafka;

import com.ressources.Departement;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @KafkaListener(topics = "my-topic", groupId = "my-group-id")
    public void listen(Departement message){
        System.out.print("je consomme "+message);
    }
}
