package com.example.demo.controller;

import com.example.demo.entity.Entity;
import com.example.demo.repository.CommonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CommonController {

    private final CommonRepository repository;

    @GetMapping("/hello")
    public String hello() {
        return "Hello!";
    }

    @PostMapping("/save")
    public String save(String value) {
        Entity entity = new Entity();
        entity.setName(value);

        return repository.save(entity).getId();
    }
}
