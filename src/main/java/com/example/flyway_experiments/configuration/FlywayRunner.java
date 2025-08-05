package com.example.flyway_experiments.configuration;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.util.List;

@Configuration
public class FlywayRunner implements InitializingBean {

    private final DataSource dataSource;
    private final List<BaseJavaMigration> javaMigrations;

    public FlywayRunner(DataSource dataSource, List<BaseJavaMigration> javaMigrations) {
        this.dataSource = dataSource;
        this.javaMigrations = javaMigrations;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        Flyway.configure()
                .dataSource(dataSource)
                .baselineVersion("0")
                .baselineDescription("initial_script")
                .baselineOnMigrate(true)
                .table("flyway_schema_history")
                .locations("classpath:db/migration/")
                .javaMigrations(javaMigrations.toArray(new BaseJavaMigration[0]))
                .load()
                .migrate();
    }
}
