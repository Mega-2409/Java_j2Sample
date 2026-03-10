package com.wipro.embedded.mongo.demo.startup;

import com.wipro.embedded.mongo.demo.entity.Mobile;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InitializeMobileData {

    @Autowired
    private MongoTemplate mongoTemplate;

    @PostConstruct
    public void init() {
        try {
            System.out.println("Loading mobile data...");

            ObjectMapper mapper = new ObjectMapper();

            List<Mobile> mobiles = mapper.readValue(
                    new ClassPathResource("data/mobiles.json").getInputStream(),
                    new TypeReference<List<Mobile>>() {}
            );

            mongoTemplate.insertAll(mobiles);

            System.out.println("Mobile data loaded successfully");

        } catch (Exception e) {
            System.out.println("Error loading mobiles: " + e.getMessage());
        }
    }
}
