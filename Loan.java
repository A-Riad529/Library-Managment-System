
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Library Management System - one borrowing operation.
 * Owner: Kareem Ali
 *
 * A Loan links a Member to an Item and records when it was borrowed,
 * when it is due, and when it came back. The late fee itself is worked
 * out by the Item, so every item type keeps its own daily rate.
 */
public class Loan {

    public static final int DEFAULT_LOAN_DAYS = 14;

    private String loanId;
    private Member member;
    private Item item;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;

    public Loan() {
        this.returned = false;
    }

    public Loan(String loanId, Member member, Item item,
                LocalDate borrowDate, int loanDays) {
        this();

        if (loanDays <= 0) {
            throw new IllegalArgumentException(
                "Loan days must be greater than zero."
            );
        }

        setLoanId(loanId);
        setMember(member);
        setItem(item);
        setBorrowDate(borrowDate);
        setDueDate(borrowDate.plusDays(loanDays));
    }

    public Loan(String loanId, Member member, Item item,
                LocalDate borrowDate, LocalDate dueDate) {
        this();

        setLoanId(loanId);
        setMember(member);
        setItem(item);
        setBorrowDate(borrowDate);
        setDueDate(dueDate);
    }

    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        if (loanId == null || loanId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Loan ID cannot be empty."
            );
        }

        this.loanId = loanId.trim();
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException(
                "A loan must belong to a member."
            );
        }

        this.member = member;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "A loan must reference an item."
            );
        }

        this.item = item;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        if (borrowDate == null) {
            throw new IllegalArgumentException(
                "Borrow date cannot be null."
            );
        }

        if (dueDate != null && dueDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException(
                "Borrow date cannot be after the due date."
            );
        }

        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        if (dueDate == null) {
            throw new IllegalArgumentException(
                "Due date cannot be null."
            );
        }

        if (borrowDate != null && dueDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException(
                "Due date cannot be before the borrow date."
            );
        }

        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    /**
     * Closes the loan. The Library is responsible for
     * making the item available again.
     */
    public void markReturned(LocalDate returnDate) {
        if (returned) {
            throw new IllegalStateException(
                "This loan is already returned."
            );
        }

        if (returnDate == null) {
            throw new IllegalArgumentException(
                "Return date cannot be null."
            );
        }

        if (borrowDate != null && returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException(
                "Return date cannot be before the borrow date."
            );
        }

        this.returnDate = returnDate;
        this.returned = true;
    }

    /**
     * Calculates the number of days past the due date.
     */
    public long getDaysLate() {
        LocalDate reference = returned
            ? returnDate
            : LocalDate.now();

        if (reference == null || dueDate == null) {
            return 0;
        }

        long days = ChronoUnit.DAYS.between(dueDate, reference);

        return Math.max(days, 0);
    }

    public boolean isOverdue() {
        return !returned && getDaysLate() > 0;
    }

    /**
     * Delegates late fee calculation to the Item.
     */
    public double calculateLateFee() {
        int daysLate = (int) getDaysLate();

        if (daysLate <= 0 || item == null) {
            return 0.0;
        }

        return item.calculateLateFee(daysLate);
    }

    @Override
    public String toString() {
        return "Loan{id='" + loanId
                + "', member=" + (member == null ? "-" : member.getName())
                + ", item=" + (item == null ? "-" : item.getTitle())
                + ", borrowed=" + borrowDate
                + ", due=" + dueDate
                + ", returned=" + (returned ? returnDate.toString() : "no")
                + ", lateFee=" + calculateLateFee()
                + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Loan other = (Loan) obj;

        return loanId != null &&
               other.loanId != null &&
               loanId.equalsIgnoreCase(other.loanId);
    }

    @Override
    public int hashCode() {
        return loanId == null ? 0 :
               loanId.toLowerCase(java.util.Locale.ROOT).hashCode();
    }
}
