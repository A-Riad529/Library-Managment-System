public interface Borrowable {

    // Marks the item as borrowed. Returns true if it succeeded, false if the item was not available.
    boolean borrowItem();

    // Marks the item as available again. Returns true if it succeeded, false if the item was not borrowed.
    boolean returnItem();
    boolean isAvailable();
}
