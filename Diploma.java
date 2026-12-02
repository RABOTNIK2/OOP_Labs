import java.time.LocalDate;

public class Diploma extends PaperDocument {

    private String university;
    private String qualification;
    private boolean withHonors;

    public Diploma(String title, String owner, LocalDate issueDate, String university, String qualification, boolean withHonors) {
        super(title, owner, issueDate);
        this.university = university;
        this.qualification = qualification;
        this.withHonors = withHonors;
    }

    protected Diploma(Diploma other) {
        super(other);
        this.university = other.university;
        this.qualification = other.qualification;
        this.withHonors = other.withHonors;
    }

    @Override
    public String getDocumentType() {
        return "Diploma";
    }

    public String getFullQualification() {
        return withHonors ? qualification + " (с отличием)" : qualification;
    }

    public boolean isFromUniversity(String name) {
        return name != null && name.equalsIgnoreCase(university);
    }

    public void upgradeToHonors() {
        this.withHonors = true;
    }

    @Override
    public Diploma copy() {
        return new Diploma(this);
    }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public boolean isWithHonors() { return withHonors; }
    public void setWithHonors(boolean withHonors) { this.withHonors = withHonors; }
}