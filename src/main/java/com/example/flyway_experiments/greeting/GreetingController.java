package com.example.flyway_experiments.greeting;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    private final GreetingRepository greetingRepository;

    public GreetingController(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @RequestMapping(value = "/{id}", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> byId(@PathVariable("id") long id) {
        Optional<Greeting> greeting = greetingRepository.findById(id);
        return greeting
                .map(g -> ResponseEntity.ok(g.toString()))
                .orElse(ResponseEntity.notFound().build());
    }
}
