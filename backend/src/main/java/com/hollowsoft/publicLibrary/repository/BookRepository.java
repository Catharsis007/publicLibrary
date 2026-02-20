package com.hollowsoft.publicLibrary.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.hollowsoft.publicLibrary.model.Book;
import java.util.List;

public interface BookRepository extends MongoRepository<Book, String> {
    List<Book> findByCheckedOut(boolean checkedOut);
}