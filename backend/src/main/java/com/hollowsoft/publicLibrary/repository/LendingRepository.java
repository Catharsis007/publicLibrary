package com.hollowsoft.publicLibrary.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.hollowsoft.publicLibrary.model.Lending;
//import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//@RepositoryRestResource(collectionResourceRel = "lendings", path = "lendings")
public interface LendingRepository extends MongoRepository<Lending, String> {
}