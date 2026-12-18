public class Book extends Item {

    private static final double DAILY_LATE_FEE = 1.0;

    private String author;
    private String publisher;

    public Book() {
        super();
        this.author = "Unknown";
        this.publisher = "Unknown";
    }

    public Book(String id, String title, String author, String publisher) {
        super(id, title);
        setAuthor(author);
        setPublisher(publisher);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        if (publisher == null || publisher.trim().isEmpty()) {
            throw new IllegalArgumentException("Publisher cannot be empty.");
        }
        this.publisher = publisher.trim();
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) return 0;
        return daysLate * DAILY_LATE_FEE;
    }

    @Override
    public String toString() {
        return super.toString() + " | Author: " + author + ", Publisher: " + publisher;
    }
}
