import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    static Library library = new Library("The Grand Library");
    static Main app = new Main();
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args){
        app.mainScreen();
    }
    //a method to clean the terminal screen with every \n
    void clearScreen() {
    try {
        new ProcessBuilder("clear").inheritIO().start().waitFor();
    } catch (Exception e) {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}
    Item AddNewItem(int ItemType, String title, String id){
        switch(ItemType){
            case 1:
                try{
                    System.out.print("Enter the Book's author: ");
                    String author = input.nextLine();
                    System.out.print("Enter the Book's publisher: ");
                    String publisher = input.nextLine();
                    return new Book(id, title, author, publisher);
                }
                catch(IllegalArgumentException d){System.out.println(d.getMessage());return null;}
            case 2:
                // do {
                    System.out.print("Enter the DVD's duration: ");
                    try{
                        int duration = input.nextInt();
                        return new DVD(id, title, duration);
                        }
                    catch(IllegalArgumentException d){System.out.println(d.getMessage());return null;}
                // } while (true);
            case 3:
                try {
                    System.out.print("Enter the TextBook's author: ");
                    String author = input.nextLine();
                    System.out.print("Enter the TextBook's publisher: ");
                    String publisher = input.nextLine();
                    System.out.print("Enter the TextBook's subject: ");
                    String subject = input.nextLine();
                    return new TextBook(id, title, author, publisher, subject);
                } catch (IllegalArgumentException d){System.out.println(d.getMessage());return null;}
            case 4:
                try{
                    System.out.print("Enten The Magazine's isse-number: ");
                    int issueNumber = input.nextInt();
                    return new Magazine(id, title, issueNumber);
                }
                catch(IllegalArgumentException d){System.out.println(d.getMessage());return null;}
            default:
                System.out.println("Please enter an existing Item Type!!");
                return null;
        }
    }
    Member RegisterANewMember(){
        try {
            System.out.print("Enter the member's name: ");
            String name = input.nextLine();
            System.out.print("Enter the member's ID: ");
            String memberId = input.nextLine();
            System.out.print("Enter the member's phone: ");
            String phone = input.nextLine();
            System.out.print("Enter the member's email: ");
            String email = input.nextLine();
            return new Member(memberId, name,phone, email);
        }
        catch(IllegalArgumentException d){System.out.println(d.getMessage());return null;}
    }
    void BorrowItem(){
        //عبدالعزيز لم يستخدم throw illegalArgumentException مما ادي الي عدم استعمال ال try-catch
        System.out.print("Enter the member's ID: ");
        String memberId = input.nextLine();
        System.out.print("Enter the item's ID: ");
        String itemId = input.nextLine();
        library.borrowItem(memberId, itemId);
    }
    void ReturnItem(){
        //عبدالعزيز لم يستخدم throw illegalArgumentException مما ادي الي عدم استعمال ال try-catch
        System.out.print("Enter the item's ID: ");
        String itemId = input.nextLine();
        System.out.print("Enter the return date in YYYY-MM-DD: ");
        String returnDate = input.nextLine();
        library.returnItem(itemId,returnDate);
    }
    String FindItem(){System.out.print("Enter the item's ID: ");return input.nextLine().trim();}
    String BorrowingMember(){System.out.print("Enter the member's ID: ");return input.nextLine().trim();}
    boolean redo(){
        while(true){
            System.out.print("Do you want to preform any other Operation(yes/no)?: ");
            String answer = input.nextLine();
            if(answer.toLowerCase().trim().equals("yes") || answer.toLowerCase().trim().equals("y")){return true;}
            else if(answer.toLowerCase().trim().equals("no")|| answer.toLowerCase().trim().equals("n")){
                System.out.println("Thanks for visting The Grand Library!!");
                break;
            }
            else
                System.out.println("Please choose a valid answer!!!");
        }
        return false;

    }
    int ItemType(){
        while(true){
            System.out.print("Item Type: \n"+
                             "[1]Book\n[2]DVD\n[3]TextBook\n[4]Magazine\nChoice: ");
            int item = input.nextInt();input.nextLine();
            if(item >= 1 && item <= 4){return item;}
            else
                System.out.println("Choose a valid Item type!!!");
        }
    }
    void mainScreen(){
        do {
            clearScreen();
            System.out.println(
                "+-----------------------------------------------------+\n"+
                "|               Library Management System             |\n"+
                "+-----------------------------------------------------+\n"+
                "|             Welcome to The Grand Library            |\n"+
                "+-----------------------------------------------------+\n"+
                "| [1] Add New Item.                                   |\n"+
                "| [2] Register New Member.                            |\n"+
                "| [3] Borrow Item.                                    |\n"+
                "| [4] Return Item.                                    |\n"+
                "| [5] Display All Items.                              |\n"+
                "| [6] Display Borrowed Items.                         |\n"+
                "| [7] Search for an Item By ID.                       |\n"+
                "| [8] Display Member Borrowing History.               |\n"+
                "| [9] Display Total Fees Collected.                   |\n"+
                "| [10] Exit.                                          |\n"+
                "+-----------------------------------------------------+\n"
            );
            System.out.print("Choose The Operation Number: ");
            try{
                int operation = input.nextInt();
                input.nextLine();
                switch(operation){
                    case 1:
                        int ItemType = ItemType();
                        System.out.print("Enter the Item Title: ");
                        String title = input.nextLine();
                        System.out.print("Enter the Item ID: ");
                        String id = input.nextLine();
                        library.addItem(AddNewItem(ItemType, title, id.trim()));
                        System.out.println("Item was Added Successfully.");
                        break;
                    case 2:
                        library.addMember(RegisterANewMember());
                        System.out.println("Member was Registered Successfully.");
                        break;
                    case 3:
                        BorrowItem();
                        System.out.println("Borrowing Completed.");
                        break;
                    case 4:
                        ReturnItem();
                        System.out.println("Item was Returned Successfully.");
                        break;
                    case 5:
                        library.displayAllItems();
                        break;
                    case 6:
                        library.displayBorrowedItems();
                        break;
                    case 7:
                        library.findItemById(FindItem());
                        break;
                    case 8:
                        library.displayMemberBorrowingHistory(BorrowingMember());
                        break;
                    case 9:
                        library.displayTotalFeesCollected();
                        break;
                    case 10:
                        return;
                    default:
                        System.out.println("Please Enter Choose Valid Operation");
                }
            }
            catch(IllegalArgumentException d){System.out.println(d.getMessage());}
            catch(InputMismatchException d){
                System.out.println("Wrong choice, Input must be integer!!");
                input.nextLine();
            }
            if(redo()){continue;}
            else{break;}
        } while (true);
    }
}
