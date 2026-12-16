package se.iths.madeleine.notes;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.madeleine.notes.model.Category;
import se.iths.madeleine.notes.model.ChecklistItem;
import se.iths.madeleine.notes.model.Note;
import se.iths.madeleine.notes.repository.NoteRepository;
import se.iths.madeleine.notes.service.CategoryService;

import java.util.Optional;

@SpringBootApplication
public class NotesApplication implements CommandLineRunner {

    private final NoteRepository noteRepository;
    private final CategoryService categoryService;

    public NotesApplication(NoteRepository noteRepository, CategoryService categoryService) {
        this.noteRepository = noteRepository;
        this.categoryService = categoryService;
    }

    public static void main(String[] args) {
        SpringApplication.run(NotesApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {
//        Note note1 = noteRepository.insert(new Note("title1"));
//        Note note2 = noteRepository.insert(new Note("title2"));
//        note2.setContent("content2");
//        note2.setPriority(2);
//        Note note3 = noteRepository.insert(new Note("title3"));
//        note3.setPriority(3);
//        note3.setContent("content3");
//        note3.setArchived(true);
//        noteRepository.save(note1);
//        noteRepository.save(note2);
//        noteRepository.save(note3);
//        List<Note> notes = noteRepository.findAll();
//        for (Note note : notes) {
//            IO.println(note);
//        }

        Note note = new Note("title1");
        ChecklistItem checklistItem1 = new ChecklistItem("text1", true);
        ChecklistItem checklistItem2 = new ChecklistItem("text2", false);
        note.addChecklistItem(checklistItem1);
        note.addChecklistItem(checklistItem2);
        noteRepository.save(note);

        //nu finns det ett id satt i objektet som heter note

        Optional<Note> optionalNote = noteRepository.findById(note.getId());

        if (optionalNote.isPresent()) {
            Note auctualNote = optionalNote.get();


            if (!note.getChecklistItems().isEmpty()) {
                optionalNote.get().getChecklistItems().get(0).setDone(true);

                //noteRepository.save(optionalNote.get());

            }
        }
          Category category = categoryService.createCategory("studier");
            Note note1 = new Note("text1");
            Note note2 = new Note("text2");
            note1.setCategory(category);
            note2.setCategory(category);
            note1.addChecklistItem(new ChecklistItem("Gå igenom text1", true));
            note1.addChecklistItem(new ChecklistItem("Gå igenom text2", true));
            note1.addChecklistItem(new ChecklistItem("gör text3", true));
            Note note3 = new Note("text13");
            noteRepository.save(note3);
            noteRepository.save(note1);
            noteRepository.save(note2);






    }
}


