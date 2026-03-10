package com.wipro.embedded.mongo.demo.controller;

import com.wipro.embedded.mongo.demo.entity.Mobile;
import com.wipro.embedded.mongo.demo.repository.MobileRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MobileController {

    @Autowired
    private MobileRepository repository;
    


    @GetMapping("/mobiles")
    public List<Mobile> getAllMobiles() {
        return repository.findAll();
    }

    @PostMapping("/mobile")
    public Mobile addMobile(@RequestBody Mobile mobile) {
        return repository.save(mobile);
    }

    @GetMapping("/{id}")
    public Mobile getMobile(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mobile not found"));
    }

    @DeleteMapping("/{id}")
    public String deleteMobile(@PathVariable String id) {
        repository.deleteById(id);
        return "Mobile deleted successfully";
    }
}
