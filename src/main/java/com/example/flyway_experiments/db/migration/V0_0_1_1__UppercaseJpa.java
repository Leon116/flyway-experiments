package com.example.flyway_experiments.db.migration;

import com.example.flyway_experiments.greeting.Greeting;
import com.example.flyway_experiments.greeting.GreetingRepository;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class V0_0_1_1__UppercaseJpa extends BaseJavaMigration {

    private final GreetingRepository greetingRepository;

    public V0_0_1_1__UppercaseJpa(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @Override
    public void migrate(Context context) throws Exception {
        List<Greeting> greetings = greetingRepository.findAll();
        greetings.forEach(greeting -> {
            greeting.setMessage(greeting.getMessage().toUpperCase());
        });
        greetingRepository.saveAll(greetings);
    }
}
