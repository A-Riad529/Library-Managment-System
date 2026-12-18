public class ItemsTest {
    public static void main(String[] args) {
        // Polymorphism: one array, different item types
        Item[] items = {
            new Book("1", "Clean Code", "Robert Martin", "Prentice Hall"),
            new TextBook("2", "Discrete Mathematics", "Kenneth Rosen", "McGraw-Hill", "Math"),
            new Magazine("3", "National Geographic", 12),
            new DVD("4", "Inception", 148)
        };

        System.out.println("=== Items & late fees for 3 days ===");
        for (Item it : items) {
            System.out.println(it);
            System.out.println("   Late fee (3 days): " + it.calculateLateFee(3));
        }

        System.out.println("\n=== Borrow / Return ===");
        Item b = items[0];
        System.out.println("borrow #1: " + b.borrowItem() + " -> available? " + b.isAvailable());
        System.out.println("borrow #2: " + b.borrowItem() + "  (should be false)");
        System.out.println("return #1: " + b.returnItem() + " -> available? " + b.isAvailable());
        System.out.println("return #2: " + b.returnItem() + "  (should be false)");

        System.out.println("\n=== equals (same id) ===");
        System.out.println(new Book("1", "Other", "A", "B").equals(items[0]));
        System.out.println(new DVD("1", "Other", 90).equals(items[0]) + "  (different class -> false)");

        System.out.println("\n=== No-arg constructors ===");
        System.out.println(new Book());
        System.out.println(new TextBook());
        System.out.println(new Magazine());
        System.out.println(new DVD());

        System.out.println("\n=== Validation ===");
        try { new Book("-5", "X", "A", "B"); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        try { new Magazine("5", "  ", 1); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        try { new DVD("6", "Movie", 0); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        try { new Book("7", "T", "", "P"); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        System.out.println("Late fee with daysLate=-2: " + items[3].calculateLateFee(-2));
    }
}
