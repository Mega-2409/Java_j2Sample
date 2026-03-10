package com.wipro.embedded.mongo.demo.repository;

import com.wipro.embedded.mongo.demo.entity.Mobile;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MobileRepository extends MongoRepository<Mobile, String> {
}
