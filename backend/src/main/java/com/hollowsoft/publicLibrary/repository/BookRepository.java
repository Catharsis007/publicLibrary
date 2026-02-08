package com.hollowsoft.publicLibrary.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.hollowsoft.publicLibrary.model.Book;

public interface BookRepository extends MongoRepository<Book, String> {
}