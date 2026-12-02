import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class PaperDocument implements Document {

    private String title;
    private String owner;
    private LocalDate issueDate;
    private List<String> stamps;

    protected PaperDocument(String title, String owner, LocalDate issueDate) {
        this.title = title;
        this.owner = owner;
        this.issueDate = issueDate;
        this.stamps = new ArrayList<>();
    }

    protected PaperDocument(PaperDocument other) {
        this.title = other.title;
        this.owner = other.owner;
        this.issueDate = other.issueDate;
        this.stamps = new ArrayList<>(other.stamps);
    }

    public void addStamp(String stamp) {
        if (stamp != null && !stamp.isBlank()) {
            stamps.add(stamp);
        }
    }

    public int getStampCount() {
        return stamps.size();
    }

    public boolean isValid() {
        return issueDate != null && !issueDate.isAfter(LocalDate.now());
    }

    public abstract String getDocumentType();

    public abstract Document copy();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public List<String> getStamps() { return new ArrayList<>(stamps); }

    @Override
    public String toString() {
        return String.format("%s{title='%s', owner='%s', issueDate=%s, stamps=%s}", getDocumentType(), title, owner, issueDate, stamps);
    }
}