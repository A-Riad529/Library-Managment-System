
import java.util.ArrayList;

public class Member {

    public static final int MAX_BORROW_LIMIT = 5;

    private String memberId;
    private String name;
    private String phone;
    private String email;
    private ArrayList<Loan> loanHistory;

    public Member() {
        this.loanHistory = new ArrayList<Loan>();
    }

    public Member(String memberId, String name, String phone, String email) {
        this();
        setMemberId(memberId);
        setName(name);
        setPhone(phone);
        setEmail(email);
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        this.memberId = memberId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.trim().matches("\\d{7,15}")) {
            throw new IllegalArgumentException("Phone must be 7 to 15 digits.");
        }
        this.phone = phone.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.email = email.trim();
    }

    public ArrayList<Loan> getLoanHistory() {
        return new ArrayList<Loan>(loanHistory);
    }

    public void addLoan(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null.");
        }

        if (!this.equals(loan.getMember())) {
            throw new IllegalArgumentException("This loan belongs to another member.");
        }

        if (!canBorrow()) {
            throw new IllegalStateException("Borrowing limit reached. Maximum is 5 items.");
        }

        loanHistory.add(loan);
    }

    public int getCurrentBorrowedCount() {
        int count = 0;

        for (Loan loan : loanHistory) {
            if (!loan.isReturned()) {
                count++;
            }
        }

        return count;
    }

    public boolean canBorrow() {
        return getCurrentBorrowedCount() < MAX_BORROW_LIMIT;
    }

    public void displayLoanHistory() {
        System.out.println("Loan history for " + name + " (" + memberId + "):");

        if (loanHistory.isEmpty()) {
            System.out.println("  No loans recorded.");
            return;
        }

        for (Loan loan : loanHistory) {
            System.out.println("  " + loan);
        }
    }

    @Override
    public String toString() {
        return "Member{id='" + memberId + "', name='" + name + "', phone='" + phone
                + "', email='" + email + "', holding=" + getCurrentBorrowedCount() + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Member other = (Member) obj;

        return memberId != null &&
               other.memberId != null &&
               memberId.equalsIgnoreCase(other.memberId);
    }

    @Override
    public int hashCode() {
        return memberId == null ? 0 :
               memberId.toLowerCase(java.util.Locale.ROOT).hashCode();
    }
}
