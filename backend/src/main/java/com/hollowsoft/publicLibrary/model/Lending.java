package com.hollowsoft.publicLibrary.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "lendings")
@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a no-args constructor
@AllArgsConstructor // Generates an all-args constructor
public class Lending {
    @Id
    private String id;

    private String bookId; // Reference to the Book document
    private String userId; // Reference to the User document
    private LocalDateTime timestamp; // Timestamp for the action
    private String action; // "take out" or "return"
}