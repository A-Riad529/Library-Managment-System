public class Magazine extends Item {

    private static final double DAILY_LATE_FEE = 0.5;

    private int issueNumber;

    public Magazine() {
        super();
        this.issueNumber = 1;
    }

    public Magazine(String id, String title, int issueNumber) {
        super(id, title);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be a positive number.");
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) return 0;
        return daysLate * DAILY_LATE_FEE;
    }

    @Override
    public String toString() {
        return super.toString() + " | Issue: " + issueNumber;
    }
}
