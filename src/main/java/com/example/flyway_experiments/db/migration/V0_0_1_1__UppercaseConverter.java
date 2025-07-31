package com.example.flyway_experiments.db.migration;

import com.example.flyway_experiments.greeting.Greeting;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class V0_0_1_1__UppercaseConverter extends BaseJavaMigration {

    private final UppercaseConverter uppercaseConverter;

    public V0_0_1_1__UppercaseConverter(UppercaseConverter uppercaseConverter) {
        this.uppercaseConverter = uppercaseConverter;
    }

    @Override
    public void migrate(Context context) throws Exception {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(new SingleConnectionDataSource(context.getConnection(), true));
        List<Greeting> greetings = jdbcTemplate.query("SELECT * FROM greeting", new DataClassRowMapper<>(Greeting.class));
        List<Greeting> convertedGreetings = greetings.stream().map(uppercaseConverter::convert).toList();
        jdbcTemplate.batchUpdate("UPDATE greeting SET message = ?, language = ? WHERE id = ?",
                convertedGreetings,
                5,
                ((ps, greeting) -> {
                    ps.setString(1, greeting.getMessage());
                    ps.setString(2, greeting.getLanguage());
                    ps.setLong(3, greeting.getId());
                })
        );
    }
}
