package com.hollowsoft.publicLibrary.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Document(collection = "books")
@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a no-args constructor
@AllArgsConstructor // Generates an all-args constructor
public class Book {

    @Id
    private String id;
    private String title;
    private String author;
    private int year;
    private boolean checkedOut = false;
    // user id who checked out the book (null when available)
    private String checkedOutBy;
}