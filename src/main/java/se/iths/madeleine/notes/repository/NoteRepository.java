package se.iths.madeleine.notes.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.madeleine.notes.model.Note;

public interface NoteRepository extends MongoRepository<Note, String> {


}
