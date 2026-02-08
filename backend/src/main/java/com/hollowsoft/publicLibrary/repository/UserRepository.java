package com.hollowsoft.publicLibrary.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.hollowsoft.publicLibrary.model.User;

public interface UserRepository extends MongoRepository<User, String> {
}