import java.time.LocalDate;

public class Contract extends PaperDocument {

    private String counterparty;
    private double amount;
    private int termMonths;

    public Contract(String title, String owner, LocalDate issueDate, String counterparty, double amount, int termMonths) {
        super(title, owner, issueDate);
        this.counterparty = counterparty;
        this.amount = amount;
        this.termMonths = termMonths;
    }

    protected Contract(Contract other) {
        super(other);
        this.counterparty = other.counterparty;
        this.amount = other.amount;
        this.termMonths = other.termMonths;
    }

    @Override
    public String getDocumentType() {
        return "Contract";
    }

    public double getMonthlyPayment() {
        return termMonths > 0 ? amount / termMonths : 0.0;
    }

    public boolean isExpired() {
        return getIssueDate() != null && getIssueDate().plusMonths(termMonths).isBefore(LocalDate.now());
    }

    public void extend(int extraMonths) {
        if (extraMonths > 0) {
            termMonths += extraMonths;
        }
    }

    @Override
    public Contract copy() {
        return new Contract(this);
    }

    public String getCounterparty() { return counterparty; }
    public void setCounterparty(String counterparty) { this.counterparty = counterparty; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public int getTermMonths() { return termMonths; }
    public void setTermMonths(int termMonths) { this.termMonths = termMonths; }
}