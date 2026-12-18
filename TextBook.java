public class TextBook extends Book {

    private static final double DAILY_LATE_FEE = 1.5;

    private String subject;

    public TextBook() {
        super();
        this.subject = "General";
    }

    public TextBook(String id, String title, String author, String publisher, String subject) {
        super(id, title, author, publisher);
        setSubject(subject);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }
        this.subject = subject.trim();
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) return 0;
        return daysLate * DAILY_LATE_FEE;
    }

    @Override
    public String toString() {
        return super.toString() + " | Subject: " + subject;
    }
}
