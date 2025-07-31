package com.example.flyway_experiments.greeting;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Greeting {

    @Id
    private long id;

    @Column(nullable = false, length = 127)
    private String message;

    @Column(nullable = false, length = 32)
    private String language;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "Greeting in " + this.language + ": " + this.message;
    }
}
