package com.amzalgochamp.server.model;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "users")
@Data

public class User {

    @Id
    private String id;
    private String name;
    private String email;
    private String password;
    private String role; // USER / ADMIN
    private int streak;
    private LocalDate lastSolvedDate;
    private List<String> solvedQuestions;

    public User() {
    }

    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // getters & setters
}