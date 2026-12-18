import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    static Main app = new Main();
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args){
        app.mainScreen();
    }
    Item AddNewItem(int ItemType){
        switch(ItemType){
            case 1:

                return new Book();
            case 2:
                return new DVD();
            case 3:
                return new TextBook();
            case 4:
                return new Magazine();
            default:
                System.out.println("Please enter an existing Item Type!!");
                return null;
        }
    }
    void mainScreen(){
        System.out.println(
            "+-----------------------------------------------------+\n"+
            "|               Library Management System              |\n"+
            "+-----------------------------------------------------+\n"+
            "|             Welcome to The Library System           |\n"+
            "+-----------------------------------------------------+\n"+
            "| [1] Add New Item.                                   |\n"+
            "| [2] Register New Member.                            |\n"+
            "| [3] Borrow Item.                                    |\n"+
            "| [4] Return Item.                                    |\n"+
            "| [5] Display All Items.                              |\n"+
            "| [6] Display Borrowed Items.                         |\n"+
            "| [7] Search Item By ID.                              |\n"+
            "| [8] Display Member Borrowing History.               |\n"+
            "| [9] Display Total Fees Collected.                   |\n"+
            "| [10] Exit.                                          |\n"+
            "+-----------------------------------------------------+\n"
        );
        System.out.print("Choose The Operation Number: ");
        try{
            int operation = input.nextInt();
            switch(operation){
                case 1:
                    System.out.print("Item Type: \n"+
                    "[1]Book\n[2]DVD\n[3]TextBook\n[4]Magazine\nChoice: ");
                    int ItemType = input.nextInt();

                    AddNewItem(ItemType);
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                case 7:

                    break;
                case 8:

                    break;
                case 9:

                    break;
                case 10:
                    return;
                default:
                    System.out.println("Please Enter Choose Valid Operation");
            }
        }
        catch(InputMismatchException d){
            System.out.println("Wrong choice, Input must be integer!!");
        }
    }
}
