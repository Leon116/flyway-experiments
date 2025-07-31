package com.example.flyway_experiments.db.migration;

import com.example.flyway_experiments.greeting.Greeting;
import org.springframework.stereotype.Component;

@Component
public class UppercaseConverter {

    Greeting convert(Greeting greeting) {
        greeting.setMessage(greeting.getMessage().toUpperCase());
        return greeting;
    }
}
