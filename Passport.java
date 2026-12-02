import java.time.LocalDate;

public class Passport extends PaperDocument {

    private String series;
    private String number;
    private String issuedBy;

    public Passport(String title, String owner, LocalDate issueDate, String series, String number, String issuedBy) {
        super(title, owner, issueDate);
        this.series = series;
        this.number = number;
        this.issuedBy = issuedBy;
    }

    protected Passport(Passport other) {
        super(other);
        this.series = other.series;
        this.number = other.number;
        this.issuedBy = other.issuedBy;
    }

    @Override
    public String getDocumentType() {
        return "Passport";
    }

    public String getFullNumber() {
        return series + " " + number;
    }

    public boolean isIssuedBy(String authority) {
        return authority != null && authority.equalsIgnoreCase(issuedBy);
    }

    public boolean isInternational() {
        return "MFA".equalsIgnoreCase(issuedBy);
    }

    @Override
    public Passport copy() {
        return new Passport(this);
    }

    public String getSeries() { return series; }
    public void setSeries(String series) { this.series = series; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getIssuedBy() { return issuedBy; }
    public void setIssuedBy(String issuedBy) { this.issuedBy = issuedBy; }
}