package se.iths.madeleine.notes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "notes")
public class Note {

    @Id
    private String id;

    private String title;
    private String content;
    private Boolean archived;
    private Integer priority;

    private List<ChecklistItem> checklistItems = new ArrayList<>();

    public void addChecklistItem(ChecklistItem item) {
        checklistItems.add(item);
    }

    public List<ChecklistItem> getChecklistItems() {
        return checklistItems;
    }

    public Note(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Boolean getArchived() {
        return archived;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Note{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", archived=" + archived +
                ", priority=" + priority +
                '}';
    }
}
