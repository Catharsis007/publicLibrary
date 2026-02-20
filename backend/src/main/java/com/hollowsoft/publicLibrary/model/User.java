package com.hollowsoft.publicLibrary.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.ArrayList;

@Document(collection = "users")
@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a no-args constructor
@AllArgsConstructor // Generates an all-args constructor
public class User {

    @Id
    private String id;
    private String name;
    private String email;
    // list of book ids currently checked out by the user
    private List<String> checkedOutBookIds = new ArrayList<>();
}