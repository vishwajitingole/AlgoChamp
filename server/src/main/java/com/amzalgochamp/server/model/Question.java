package com.amzalgochamp.server.model;

package com.amzalgochamp.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "questions")
public class Question {

    @Id
    private String id;

    private String title;
    private String description;
    private String difficulty; // EASY, MEDIUM, HARD
    private List<String> tags;

    private List<TestCase> testCases;

    private String createdBy; // admin userId

    // getters & setters
}
