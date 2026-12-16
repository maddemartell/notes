package se.iths.madeleine.notes.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import se.iths.madeleine.notes.model.Category;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {



}
