import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    public static final String LIBRARY_NAME = "central university library";
    private static int totalLoansCreated = 0;

    private String libraryName;
    private ArrayList<Item> items;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;
    private double totalFeesCollected;

    public Library() {
        this.libraryName = LIBRARY_NAME;
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
        this.totalFeesCollected = 0;
    }

    public Library(String libraryName) {
        setLibraryName(libraryName);
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
        this.totalFeesCollected = 0;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {
        if (libraryName == null || libraryName.trim().isEmpty()) {
            throw new IllegalArgumentException("The name of the library cant be empty");
        }
        this.libraryName = libraryName.trim();
    }

    public double getTotalFeesCollected() {
        return totalFeesCollected;
    }

    public static int getTotalLoansCreated() {
        return totalLoansCreated;
    }

    public boolean addItem(Item item) {
        if (item == null) {
            return false;
        }
        if (findItemById(item.getId()) != null) {
            System.out.println("Error: item with ID: " + item.getId() + " already exists.");
            return false;
        }
        items.add(item);
        return true;
    }

    public boolean addMember(Member member) {
        if (member == null) {
            return false;
        }
        if (findMemberById(member.getMemberId()) != null) {
            System.out.println("Error: Member with ID: " + member.getMemberId() + " already exists.");
            return false;
        }
        members.add(member);
        return true;
    }

    public Item findItemById(String itemId) {
        if (itemId == null) {
            return null;
        }
        for (Item item : items) {
            if (item.getId().equalsIgnoreCase(itemId.trim())) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<Item> searchItems(String titleKeyword) {
        ArrayList<Item> match = new ArrayList<>();
        if (titleKeyword == null) {
            return match;
        }
        String key = titleKeyword.trim().toLowerCase();
        for (Item item : items) {
            if (item.getTitle().toLowerCase().contains(key)) {
                match.add(item);
            }
        }
        return match;
    }

    public Member findMemberById(String memberId) {
        if (memberId == null) {
            return null;
        }
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId.trim())) {
                return member;
            }
        }
        return null;
    }

    private Loan findActiveLoanByItemId(String itemId) {
        if (itemId == null) {
            return null;
        }
        for (Loan loan : loans) {
            if (!loan.isReturned() && loan.getItem() != null
                    && loan.getItem().getId().equalsIgnoreCase(itemId.trim())) {
                return loan;
            }
        }
        return null;
    }

    public boolean borrowItem(String memberId, String itemId, LocalDate borrowDate, LocalDate dueDate) {
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("Error404: member NOT FOUND");
            return false;
        }

        Item item = findItemById(itemId);
        if (item == null) {
            System.out.println("Error404: Item NOT FOUND");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Item is not available.");
            return false;
        }

        if (!member.canBorrow()) {
            System.out.println("Member cant borrow more, max limit " + Member.MAX_BORROW_LIMIT + " is reached");
            return false;
        }

        if (!item.borrowItem()) {
            System.out.println("Item is not Available!");
            return false;
        }

        totalLoansCreated++;
        String loanId = "LN-" + totalLoansCreated;
        Loan loan = new Loan(loanId, member, item, borrowDate, dueDate);

        try {
            member.addLoan(loan);
        } catch (RuntimeException e) {
            item.returnItem();
            totalLoansCreated--;
            System.out.println("Error: " + e.getMessage());
            return false;
        }

        loans.add(loan);
        System.out.println("Borrowing completed! Loan ID: " + loanId);
        return true;
    }

    public boolean borrowItem(String memberId, String itemId) {
        LocalDate today = LocalDate.now();
        return borrowItem(memberId, itemId, today, today.plusDays(Loan.DEFAULT_LOAN_DAYS));
    }

    public double returnItem(String itemId, LocalDate returnDate) {
        Item item = findItemById(itemId);
        if (item == null) {
            System.out.println("ERROR: item not found!!");
            return -1;
        }

        Loan activeLoan = findActiveLoanByItemId(itemId);
        if (activeLoan == null || item.isAvailable()) {
            System.out.println("ERROR: this item currently is not borrowed");
            return -1;
        }

        activeLoan.markReturned(returnDate);
        item.returnItem();

        double fee = activeLoan.calculateLateFee();
        if (fee < 0) {
            fee = 0;
        }
        totalFeesCollected += fee;

        System.out.println("Item Returned Successfully! the late fee is: " + fee);
        return fee;
    }

    public double returnItem(String itemId, String returnDate, int daysLate) {
        LocalDate parsedDate = (returnDate == null || returnDate.trim().isEmpty())
                ? LocalDate.now()
                : LocalDate.parse(returnDate.trim());
        double fee = returnItem(itemId, parsedDate);
        if (fee < 0) {
            return -1;
        }
        return fee;
    }

    public Item[] getItemsAsArray() {
        return items.toArray(new Item[0]);
    }

    public void displayAllItems() {
        System.out.println("===All items in " + libraryName + "===");
        Item[] itemsArray = getItemsAsArray();
        if (itemsArray.length == 0) {
            System.out.println("No items in the library.");
            return;
        }
        for (Item item : itemsArray) {
            System.out.println(item.toString() + "|Daily late fee sample (1d):" + item.calculateLateFee(1));
        }
    }

    public void displayBorrowedItems() {
        System.out.println("===Currently borrowed items===");
        boolean foundAny = false;
        for (Item item : items) {
            if (!item.isAvailable()) {
                System.out.println(item);
                foundAny = true;
            }
        }
        if (!foundAny) {
            System.out.println("No items are currently borrowed.");
        }
    }

    public void displayAllMembers() {
        System.out.println("===Registered members===");
        if (members.isEmpty()) {
            System.out.println("NO registered members!");
            return;
        }
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public void displayMemberBorrowingHistory(String memberId) {
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("ERROR: member not found");
            return;
        }
        member.displayLoanHistory();
    }

    public void displayTotalFeesCollected() {
        System.out.println("Total fees collected: " + totalFeesCollected);
    }

    @Override
    public String toString() {
        return "Library[" + libraryName + "] items: " + items.size()
                + "|Members: " + members.size()
                + "|Loans: " + loans.size()
                + "|Total fees: " + totalFeesCollected;
    }
}

