package se.iths.madeleine.notes.model;

public class ChecklistItem {

    private String text;
    private Boolean done;

    public ChecklistItem(String text, Boolean done) {
        this.text = text;
        this.done = false;
    }

    public Boolean getDone() {
        return done;
    }

    public void setDone(Boolean done) {
        this.done = done;
    }
}
