public abstract class Item implements Borrowable {

    private String id;
    private String title;
    private boolean available;

    // No-argument constructor
    public Item() {
        this.id = "0";
        this.title = "Untitled";
        this.available = true;
    }

    // Parameterized constructor (new items are available by default)
    public Item(String id, String title) {
        setId(id);
        setTitle(title);
        this.available = true;
    }

    // ---------- Getters & Setters (with validation) ----------
    public String getId() {
        return id;
    }

    public void setId(String id) {
        try {
        if (Integer.parseInt(id) <= 0) {
            throw new IllegalArgumentException("Item ID must be a positive number.");
        }
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Item ID must be a valid positive number.");
    }
    this.id = id;
}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Item title cannot be empty.");
        }
        this.title = title.trim();
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // ---------- Borrowable (shared behavior) ----------
    @Override
    public boolean borrowItem() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    @Override
    public boolean returnItem() {
        if (available) {
            return false;   // item was never borrowed, so nothing to return
        }
        available = true;
        return true;
    }

    // ---------- Each item type has its own daily late fee ----------
    public abstract double calculateLateFee(int daysLate);

    // ---------- Object methods ----------
    @Override
    public String toString() {
        return getClass().getSimpleName() + " [ID: " + id
                + ", Title: " + title
                + ", Status: " + (available ? "Available" : "Borrowed") + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Item other = (Item) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
